pluginManagement {
    val agpVersion = "7.1.1"
    val RNGH_kotlinVersion: String by settings

    plugins {
        id("com.android.library") version agpVersion
        id("org.jetbrains.kotlin.android") version RNGH_kotlinVersion
    }
    repositories {
        gradlePluginPortal()
        google()
    }
}

include("lib")
