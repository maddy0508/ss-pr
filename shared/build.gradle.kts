plugins {
    kotlin("multiplatform") version "2.0.0"
}

kotlin {
    jvm()

    js(IR) {
        browser {
            testTask {
                // Headless: no browser binary required to prove math parity.
                useKarma {
                    useChromeHeadless()
                }
            }
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                // No external dependencies: the engine uses only the Kotlin standard library.
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}
