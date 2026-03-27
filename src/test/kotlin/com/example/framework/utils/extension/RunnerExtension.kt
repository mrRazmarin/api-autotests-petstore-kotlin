package com.example.framework.utils.extension

import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import org.junit.jupiter.api.extension.AfterTestExecutionCallback
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback
import org.junit.jupiter.api.extension.ExtensionContext
import java.util.concurrent.atomic.AtomicInteger

class RunnerExtension : BeforeTestExecutionCallback, AfterTestExecutionCallback {
    private val testCaseCount = AtomicInteger(1)
    private val logger: Logger = LogManager.getLogger(RunnerExtension::class.java)

    override fun beforeTestExecution(context: ExtensionContext) {
        val currentId = testCaseCount.get()
        logger.info("Start test id: $currentId | Name: '${context.requiredTestMethod.name}' - '${context.displayName}'")
    }

    override fun afterTestExecution(context: ExtensionContext) {
        val currentId = testCaseCount.getAndIncrement()
        val status = if (context.executionException.isPresent) "Failed" else "Success"

        logger.info("Finish test id: $currentId | Name: '${context.requiredTestMethod.name}' - '${context.displayName}' | Status: '$status'")
        logger.info("==================")
    }
}