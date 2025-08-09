@file:Suppress("UnstableApiUsage")

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven { url = uri("https://redirector.kotlinlang.org/maven/dev/") }
        mavenLocal()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        google()
        maven { url = uri("https://redirector.kotlinlang.org/maven/dev/") }
        mavenLocal()
    }
}

rootProject.name = "project"
include(":subproject")
