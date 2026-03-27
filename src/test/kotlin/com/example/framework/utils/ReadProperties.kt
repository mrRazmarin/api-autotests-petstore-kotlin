package com.example.framework.utils

import java.io.InputStream
import java.util.Properties

object ReadProperties {
    private fun getValueProperty(propertyName: String, defaultValue: String): String {
        // Приоритет за переменными окружения
        System.getenv(propertyName)?.let { return it }

        val properties = Properties()
        try {
            val inputStream: InputStream? = ReadProperties::class.java.classLoader.getResourceAsStream("application.properties")
            inputStream?.use {
                properties.load(it)
                return properties.getProperty(propertyName) ?: defaultValue
            }
        } catch (e: Exception) {
            System.err.println("Не удалось прочитать файл конфигурации: ${e.message}")
        }
        return defaultValue
    }

    val PETSTORE_URL: String = getValueProperty("PETSTORE_URL", "http://localhost")
    val PETSTORE_PORT: String = getValueProperty("PETSTORE_PORT", "8080")
    val PETSTORE_PATH: String = getValueProperty("PETSTORE_PATH", "/v2")
}