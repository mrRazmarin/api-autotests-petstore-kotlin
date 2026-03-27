package com.example.framework.utils

import io.qameta.allure.restassured.AllureRestAssured
import io.restassured.RestAssured
import io.restassured.builder.RequestSpecBuilder
import io.restassured.filter.Filter
import io.restassured.filter.log.RequestLoggingFilter
import io.restassured.filter.log.ResponseLoggingFilter

object GlobalConfig {
    fun globalSettingsRestAssured() {
        val requestSpecBuilder = RequestSpecBuilder()
            .setBaseUri(ReadProperties.PETSTORE_URL)
            .setBasePath(ReadProperties.PETSTORE_PATH)
            .setPort(ReadProperties.PETSTORE_PORT.toInt())

        RestAssured.requestSpecification = requestSpecBuilder.build()

        RestAssured.filters(
            listOf(
                AllureRestAssured()
                    .setRequestTemplate("http-request.ftl")
                    .setResponseTemplate("http-response.ftl"),
                RequestLoggingFilter(),
                ResponseLoggingFilter()
            )
        )
    }
}