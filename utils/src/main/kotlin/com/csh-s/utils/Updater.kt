package com.csh_s.utils

import java.util.UUID

object Updater {
    val id: UUID = Id.genId(this)

    var version: Double = 0.1
        private set

    fun getUpdate() {
        ;
    }
}
