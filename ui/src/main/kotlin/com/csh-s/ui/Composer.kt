package com.csh_s.ui

import com.csh_s.utils.Constants
import com.csh_s.utils.Id
import java.util.UUID

import com.csh_s.core.ProcessWorker
import java.util.concurrent.LinkedBlockingDeque
import com.csh_s.core.iostream.task.Task
import me.friwi.jcefmaven.CefAppBuilder
import org.cef.CefApp
import org.cef.CefClient
import org.cef.browser.CefBrowser
import org.cef.browser.CefMessageRouter
import org.cef.handler.CefMessageRouterHandlerAdapter
import org.cef.callback.CefQueryCallback
import org.cef.browser.CefFrame
import kotlin.system.exitProcess
import com.csh_s.ui.MessageRouter
import org.cef.handler.CefLoadHandler
import org.cef.handler.CefLoadHandlerAdapter
import com.csh_s.core.iostream.message.Message
import kotlinx.coroutines.*
import com.csh_s.core.bridge.BridgeRepository
import com.csh_s.systems.NetworkBridge
import java.io.File
import javax.swing.SwingUtilities
import com.csh_s.core.Controller

object Composer {
    val id: UUID = Id.genId(this)
    init { Id.objectIds.putIfAbsent("Composer", id) }

    private val UIProcessWorker = ProcessWorker(
        name = "UIProcessWorker",
        host = id,
    )
    private val UIMessageWorker = ProcessWorker(
        name = "UIMessageWorker",
        host = id,
    )
    private val UIMessageCache = LinkedBlockingDeque<Message>()
    private val UINetworkServer = NetworkBridge.newServer("[::1]")
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val debugPort = 9222
    internal var assetServer = AssetServer()
    val url = "https://localhost:${assetServer.port}"
    internal lateinit var cefApp: CefApp
    internal lateinit var cefClient: CefClient
    internal lateinit var browser: CefBrowser
    internal lateinit var messageRouter: MessageRouter
    internal lateinit var window: MainWindow

    suspend fun processMessages() {
        val bridge = BridgeRepository.bridges["UICoreBridge"]
        require(bridge != null)
        while(true) {
            val message = UIMessageCache.pollFirst()
            if(message != null) {
                message.task?.action()
                println("Processed message: ${message.name}")
            }
            delay(10)
        }
    }
    
    suspend fun receiveMessages() {
        val bridge = BridgeRepository.bridges["UICoreBridge"]
        require(bridge != null)
        while(true) {
            val message = bridge.receive(id)
            if(message != null) {
                UIMessageCache.putLast(message)
                println("Received message: ${message.name}")
            }
            delay(10)
        }
    }

    suspend fun init() {
        serviceScope.launch {
            UIProcessWorker.run()
        }

        serviceScope.launch {
            receiveMessages()
        }

        serviceScope.launch {
            processMessages()
        }

        initUI()
    }

    private fun initUI() {
        assetServer.start()

        val builder = CefAppBuilder()
        builder.setInstallDir(File("jcef-bundle"))
        builder.cefSettings.windowless_rendering_enabled = false
        builder.cefSettings.locale = "en-US"
        builder.cefSettings.let { }
        builder.cefSettings.remote_debugging_port = debugPort
        builder.cefSettings.root_cache_path = File("cef-settings").absolutePath
        builder.addJcefArgs("--ignore-certificate-errors")
        builder.addJcefArgs("--remote-allow-origins=http://localhost:${debugPort}")
        builder.addJcefArgs("--disable-gpu-compositing")

        cefApp = builder.build()
        cefClient = cefApp.createClient()
        messageRouter = MessageRouter(Constants.APP_ID)

        println("AssetServer listening on port ${assetServer.port}")
        println("Loading browser URL: $url")
        browser = cefClient.createBrowser(
            url,
            false,
            false,
        )

        cefClient.addMessageRouter(messageRouter.instance)
        SwingUtilities.invokeLater {
            val window = MainWindow()
            window.isVisible = true
        }
    }

    fun shutdown() {
        cefClient.dispose()
        cefApp.dispose()

        Controller.shutdown()
    }
}
