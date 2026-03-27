package com.example.framework.utils.extension

import com.example.framework.api.model.Category
import com.example.framework.api.model.PetRoot
import com.example.framework.api.model.TagsItem
import com.example.framework.utils.CheckDockerContainer
import com.example.framework.utils.GlobalConfig
import io.qameta.allure.Step
import io.restassured.RestAssured.given
import io.restassured.http.ContentType
import io.restassured.response.Response
import org.junit.jupiter.api.extension.ExtensionContext
import org.junit.jupiter.api.extension.ParameterContext
import org.junit.jupiter.api.extension.ParameterResolver
import java.nio.charset.StandardCharsets

class TestSuiteExtension : SuiteExtension, ParameterResolver {
    private val checkDockerContainer = CheckDockerContainer
    private val globalConfig = GlobalConfig

    companion object {
        private const val PET_ID_KEY = "sharedPetId"
    }

    @Step("Глобальная инициализация: Создание тестового питомца для набора и проверка работы докер-контейнера")
    override fun beforeSuite(extensionContext: ExtensionContext) {
        globalConfig.globalSettingsRestAssured()
        checkDockerContainer.checkDockerContainer()

        val listTags = listOf(TagsItem(name = "cat"))
        val category = Category(name = "Cats")

        val petRequest = PetRoot(
            tags = listTags,
            category = category,
            name = "Missa",
            photoUrls = listOf("http://example.com/photo")
        )

        val responseCreatePet: Response = given()
            .contentType(ContentType.JSON.withCharset(StandardCharsets.UTF_8))
            .body(petRequest)
            .post("/pet")
            .then()
            .extract()
            .response()

        val petId = responseCreatePet.`as`(PetRoot::class.java).id
            ?: throw IllegalStateException("Не удалось получить ID созданного питомца")

        // Сохраняем в ROOT хранилище
        extensionContext
            .root
            .getStore(ExtensionContext.Namespace.GLOBAL)
            .put(PET_ID_KEY, petId)
    }

    @Step("Удаление тестового питомца")
    override fun afterSuite(extensionContext: ExtensionContext) {
        val store = extensionContext
            .root
            .getStore(ExtensionContext.Namespace.GLOBAL)
        val petId = store
            .get(PET_ID_KEY) as? Long

        if (petId != null) {
            given()
                .delete("/pet/$petId")
        }
    }

    override fun supportsParameter(parameterContext: ParameterContext, extensionContext: ExtensionContext): Boolean {
        return parameterContext.parameter.type == Long::class.java
    }

    override fun resolveParameter(parameterContext: ParameterContext, extensionContext: ExtensionContext): Any {
        return extensionContext.root.getStore(ExtensionContext.Namespace.GLOBAL).get(PET_ID_KEY) as Long
    }
}