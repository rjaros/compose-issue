package com.example.project

import com.example.subproject.Test
import dev.kilua.Application
import dev.kilua.CoreModule
import dev.kilua.Hot
import dev.kilua.compose.root
import dev.kilua.startApplication

class App : Application() {
    override fun start() {
        root("root") {
            Test().test {
            }
        }
    }
}

fun main() {
    startApplication(
        ::App,
        webpackHot(),
        CoreModule
    )
}

expect fun webpackHot(): Hot?
