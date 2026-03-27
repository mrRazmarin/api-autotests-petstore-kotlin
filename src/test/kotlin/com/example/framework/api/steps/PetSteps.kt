package com.example.framework.api.steps

import io.restassured.RestAssured.given
import io.restassured.response.Response

class PetSteps {
    fun getPet(petId: Long, path: String): Response {
        return given()
            .pathParam("id", petId)
            .get("$path/{id}")
            .then()
            .extract()
            .response()
    }
}