package com.mezri.radiofrance.core.logging

internal class NoOpLogger : Logger {
    override fun debug(tag: String, message: String) = Unit
    override fun error(tag: String, message: String, throwable: Throwable?) = Unit
}