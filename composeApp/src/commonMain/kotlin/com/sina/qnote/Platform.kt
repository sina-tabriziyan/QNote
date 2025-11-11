package com.sina.qnote

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform