package com.example.dosismed

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform