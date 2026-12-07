package com.dip.keihisnap

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
