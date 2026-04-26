plugins {
    id("dev.slne.surf.api.gradle.paper-raw")
}

dependencies {
    api(projects.surfWorldApiCommon)
    implementation(projects.surfWorldApiClient)
}