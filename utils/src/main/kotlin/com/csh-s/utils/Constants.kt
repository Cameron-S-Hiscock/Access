package com.csh_s.utils

import java.util.UUID

object Constants {
    const val APP_NAME: String = "Access"
    var APP_VERSION: Double = 0.1
        internal set
    val APP_ID: UUID = Id.genId(this)
    const val APP_OWNERS: String = "Cameron Hiscock"
    val APP_DEVELOPERS: Array<String> = arrayOf(
        "Cameron Hiscock",
    )
    const val COMPANY: String = "Simultaneity"
    const val WEBSITE_URL: String = "csh-s.com"

    const val DEFAULT_WINDOW_WIDTH: Int = 1280
    const val DEFAULT_WINDOW_HEIGHT: Int = 800
}
