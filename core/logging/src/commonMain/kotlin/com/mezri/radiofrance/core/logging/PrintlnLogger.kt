package com.mezri.radiofrance.core.logging

internal class PrintlnLogger : Logger {
    override fun debug(tag: String, message: String) {
        println("D/$tag: $message")
    }

    override fun error(tag: String, message: String, throwable: Throwable?) {
        println("E/$tag: $message")
        throwable?.let { println(it.stackTraceToString()) }
    }
}