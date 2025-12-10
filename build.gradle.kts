plugins {
    kotlin("jvm") version "2.2.21"
}

group = "com.apska"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(15)
}

tasks.test {
    useJUnitPlatform()
}