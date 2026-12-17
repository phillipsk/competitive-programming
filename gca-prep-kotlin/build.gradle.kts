plugins {
    kotlin("jvm") version "2.1.10"
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform {
        excludeTags("practice")
    }
    testLogging {
        events("passed", "failed", "skipped")
    }
}

tasks.register<Test>("practiceTest") {
    description = "Run practice problem tests (tagged @Tag(\"practice\"); expect failures until Problem.kt is implemented)."
    group = "verification"
    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath
    useJUnitPlatform {
        includeTags("practice")
    }
    testLogging {
        events("passed", "failed", "skipped")
    }
}
