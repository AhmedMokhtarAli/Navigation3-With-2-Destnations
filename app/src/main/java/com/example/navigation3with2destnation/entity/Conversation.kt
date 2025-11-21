package com.example.navigation3with2destnation.entity

import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable

@Serializable
data class Conversation(
    val id: String,
    val number: Int,
    val color: ULong // store as Long for serialization-safe color
) {
    fun toColor(): Color = Color(color)
}
