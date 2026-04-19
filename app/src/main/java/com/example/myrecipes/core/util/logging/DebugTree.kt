package com.example.myrecipes.core.util.logging

import timber.log.Timber

class DebugTree: Timber.DebugTree() {

    override fun createStackElementTag(element: StackTraceElement): String? {
        super.createStackElementTag(element)
        return "Debug: ${element.fileName}:${element.lineNumber}#${element.methodName}"
    }
}