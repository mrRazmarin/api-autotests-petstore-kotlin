plugins {
    kotlin("jvm") version "2.3.10"
    id("java")
    id("io.qameta.allure") version "3.0.2"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(11)
    }
}

configurations {
    create("agent") {
        isCanBeResolved = true
        isCanBeConsumed = true
    }
}

val aspectJVersion = "1.9.21"
val restAssuredVersion = "6.0.0"
val allureVersion = "2.33.0"
val jacksonVersion = "3.1.0"
val log4jVersion = "2.25.3"

dependencies {
    testImplementation(kotlin("test"))
    // Kotlin
    implementation(kotlin("stdlib"))
    implementation("org.jetbrains.kotlin:kotlin-reflect:2.1.0")

    // Jackson (JSON)
    implementation("tools.jackson.core:jackson-databind:$jacksonVersion")
    implementation("tools.jackson.module:jackson-module-kotlin:$jacksonVersion")

    // Логгер
    implementation("org.apache.logging.log4j:log4j-core:$log4jVersion")
    implementation("org.apache.logging.log4j:log4j-api:$log4jVersion")

    // JUnit 5
    testImplementation(platform("org.junit:junit-bom:5.11.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // RestAssured
    testImplementation("io.rest-assured:rest-assured:$restAssuredVersion")
    testImplementation("io.rest-assured:kotlin-extensions:$restAssuredVersion")
    testImplementation("io.rest-assured:json-path:$restAssuredVersion")
    testImplementation("io.rest-assured:xml-path:$restAssuredVersion") // Иногда полезно иметь

    // Allure
    testImplementation("io.qameta.allure:allure-junit5:$allureVersion")
    testImplementation("io.qameta.allure:allure-rest-assured:$allureVersion")

    // AspectJ Weaver для Allure
    "agent"("org.aspectj:aspectjweaver:$aspectJVersion")
}

kotlin {
    jvmToolchain(17)
}

tasks.withType<Test> {
    useJUnitPlatform()
    systemProperty("file.encoding", "UTF-8")
    systemProperty("junit.jupiter.execution.parallel.enabled", "false")

    // Подключаем агент для Allure
    jvmArgs = listOf("-javaagent:${configurations["agent"].singleFile}")
}

kotlin.compilerOptions.freeCompilerArgs.add("-Xannotation-default-target=param-property")

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}