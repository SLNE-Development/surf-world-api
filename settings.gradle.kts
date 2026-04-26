pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://reposilite.slne.dev/releases")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("dev.slne.surf.api.gradle.settings") version "+"
}
include("surf-world-api-common")
include("surf-world-api-microservice")
include("surf-world-api-paper")
include("surf-world-api-client")
include("surf-world-api-example-plugin")