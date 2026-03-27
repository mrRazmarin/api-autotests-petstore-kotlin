package com.example.framework.api.tests

import com.example.framework.BaseTest
import com.example.framework.api.steps.PetSteps
import io.qameta.allure.Description
import io.restassured.response.Response
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals


@DisplayName("Набор тестов для /pet")
class PetTests() : BaseTest() {

    private val petSteps = PetSteps()

    private val logger: Logger = LogManager.getLogger(PetTests::class)

    @Test
    @DisplayName("Получение ранее созданного питомца")
    @Description("Проверяем, что API возвращает данные питомца по ID, созданному в Suite")
    fun testGetPetById(petId: Long): Unit {
        logger.info("Получен ID из фикстуры: $petId")

        val expectedStatusCode = 200

        val response: Response = petSteps.getPet(petId = petId, path = "/pet")
        val actualStatusCode = response.statusCode

        assertEquals(expectedStatusCode, actualStatusCode)
    }
}
