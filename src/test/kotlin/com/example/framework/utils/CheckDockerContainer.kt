package com.example.framework.utils

import io.restassured.RestAssured // Импортируем класс
import io.restassured.response.Response
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import org.junit.platform.commons.PreconditionViolationException
import java.util.concurrent.TimeUnit

object CheckDockerContainer {
    private val logger: Logger = LogManager.getLogger(CheckDockerContainer)
    private const val TIMEOUT_MS = 30000L
    private const val POLL_INTERVAL_MS = 1000L

    fun checkDockerContainer() {
        val startTime = System.currentTimeMillis()
        logger.info("Начинаем проверку доступности сервиса /store/inventory...")
        while (System.currentTimeMillis() - startTime < TIMEOUT_MS) {
            try {
                val response: Response = RestAssured.get("/store/inventory")

                if (response.statusCode == 200) {
                    logger.info("Сервис успешно поднялся! Статус: {}", response.statusCode)
                    return
                }
                println("WARN: Сервис отвечает, но статус код: ${response.statusCode}. Ждем...")

            } catch (e: Exception) {
                println("INFO: Сервис пока недоступен (${e.javaClass.simpleName}: ${e.message}). Ждем...")
                logger.info("Сервис пока недоступен ({}). Ждем...", e.javaClass.simpleName)
            }

            try {
                TimeUnit.MILLISECONDS.sleep(POLL_INTERVAL_MS)
            } catch (ie: InterruptedException) {
                Thread.currentThread().interrupt()
                throw PreconditionViolationException("Проверка прервана")
            }
        }
        throw PreconditionViolationException("Сервис НЕ поднялся за $TIMEOUT_MS мс. Тесты остановлены.")
    }
}