plugins {
    kotlin("jvm") version "2.4.21"
    application
}

application {
    mainClass = "MainKt"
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
