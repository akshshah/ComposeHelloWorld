package org.example.composehelloworld.networking

import kotlinx.serialization.Serializable

@Serializable
data class CensoredText(
    val result: String
)