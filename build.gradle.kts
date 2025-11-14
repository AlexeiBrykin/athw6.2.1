plugins {
    java
    id("io.qameta.allure") version "2.11.2"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Зависимости для тестирования JUnit 4
    testImplementation("io.qameta.allure:allure-junit4:2.30.0")

    // Зависимости для тестирования JUnit 5
    testImplementation("io.qameta.allure:allure-junit5:2.30.0")

    // Зависимости Selenium
    implementation("org.seleniumhq.selenium:selenium-java:4.38.0")

    // Logback для логирования
    implementation("ch.qos.logback:logback-classic:1.5.21")

    // JUnit 4
    testImplementation("junit:junit:4.13.2")

    // TestNG
    testImplementation("org.testng:testng:7.7.0")

    // SLF4J API
    implementation("org.slf4j:slf4j-api:2.0.17")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")

    // Awaitility
    testImplementation("org.awaitility:awaitility:4.3.0")

    // Selenide
    implementation("com.codeborne:selenide:7.12.0")

    // JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter:5.8.1")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.withType<Test> {
    useJUnitPlatform()
    systemProperty("allure.results.directory", "${buildDir}/allure-results")
}

tasks.test {
    testLogging {
        events("passed", "skipped", "failed")
    }
}