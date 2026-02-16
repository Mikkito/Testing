plugins {
    id("java")
    id("eclipse")
}

group = "org.example"
version = "1.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.seleniumhq.selenium:selenium-java:4.17.0")
    testImplementation("io.github.bonigarcia:webdrivermanager:5.6.3")
    testImplementation("org.testng:testng:7.9.0")
    testImplementation("io.appium:java-client:9.0.0")
}

tasks.test {
    useTestNG() {
        suites("testng.xml")
    }
}
