package com.mezri.radiofrance

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
