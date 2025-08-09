package com.example.subproject

import androidx.compose.runtime.Composable

interface ITest {
    @Composable
    fun test(lambda: () -> Unit)
}

class Test : ITest {
    @Composable
    override fun test(lambda: () -> Unit) {
        println("in test")
    }
}
