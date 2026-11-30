plugins {
    kotlin("jvm") version "2.2.20"
    application
}

repositories { mavenCentral() }

kotlin { jvmToolchain(21) }

application {
    val day = (findProperty("day") as String? ?: "1").padStart(2, '0')
    mainClass.set("Day${day}Kt")
}

tasks.named<JavaExec>("run") {
    workingDir = rootDir
    standardInput = System.`in`
}
