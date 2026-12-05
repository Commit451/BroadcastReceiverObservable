plugins {
    id("com.android.application") version "9.5.3" apply false
    id("com.android.library") version "9.5.3" apply false
    // Select the current compiler for AGP's built-in Kotlin support.
    kotlin("jvm") version "2.5.0" apply false
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
    id("org.jetbrains.dokka") version "2.3.0" apply false
    id("io.github.ben-manes.versions") version "0.67.0"
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
