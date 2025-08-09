package com.example.project

import dev.kilua.Hot

actual fun webpackHot(): Hot? {
    return js("import.meta.webpackHot").unsafeCast<Hot?>()
}
