package com.smir.multipurpose

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform