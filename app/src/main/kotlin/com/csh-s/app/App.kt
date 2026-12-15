package com.csh_s.app

import com.csh_s.utils.Id
import com.csh_s.api.UICoreBridge
import com.csh_s.core.Controller
import com.csh_s.ui.Composer
import com.csh_s.ui.MainWindow
import com.csh_s.systems.SystemsBridge

import java.io.File
import java.util.UUID
import kotlinx.coroutines.*

suspend fun main() {
    println("Main Thread: ${Thread.currentThread().name}")

    UICoreBridge.init()
    Controller.init()
    Composer.init()
    Composer.compose()
}
