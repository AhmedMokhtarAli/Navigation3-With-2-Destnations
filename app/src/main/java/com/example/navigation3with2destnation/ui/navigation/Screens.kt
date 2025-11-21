package com.example.navigation3.ui.navigation

import kotlinx.serialization.Serializable

sealed class Screens {
    @Serializable
    object ScreenA : Screens()

    @Serializable
    data class ScreenB(val resultFromC: String? = null) : Screens()

    @Serializable
    data class ScreenC(val result: String? = null) : Screens()
}
