package com.butlerchoudhary.flavorpair

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform