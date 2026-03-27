package com.example.framework.utils.extension

import org.junit.jupiter.api.extension.BeforeAllCallback
import org.junit.jupiter.api.extension.ExtensionContext

interface SuiteExtension : BeforeAllCallback {
    fun beforeSuite(extensionContext: ExtensionContext)
    fun afterSuite(extensionContext: ExtensionContext)

    override fun beforeAll(context: ExtensionContext) {
        val store = context.root.getStore(ExtensionContext.Namespace.GLOBAL)
        store.getOrComputeIfAbsent(SuiteExtension::class.java) {
            beforeSuite(context)
            AutoCloseable { afterSuite(context) }
        }
    }
}