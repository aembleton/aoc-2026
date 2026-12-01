plugins {
    kotlin("jvm") version "2.4.21"
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(26)
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_26)
    }
}