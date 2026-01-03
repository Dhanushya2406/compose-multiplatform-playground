package com.dhanu.composemultiplatformplayground

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform