pluginManagement {
    val agpVersion = "7.1.1"
    val kotlinVersion = "1.5.20"

    plugins {
        id("com.android.library") version agpVersion
        id("org.jetbrains.kotlin.android") version kotlinVersion
    }
    repositories {
        gradlePluginPortal()
        google()
    }
}

include("lib")
