package org.example.composehelloworld

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform