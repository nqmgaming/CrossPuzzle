package com.nqmgaming.crosspuzzle

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform