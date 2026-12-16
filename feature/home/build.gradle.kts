plugins {
    id("radiofrance.kmp.feature")
    alias(libs.plugins.apollo)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:domain"))
            implementation(project(":core:network"))
            implementation(libs.compose.components.resources)
        }
    }
}

apollo {
    service("radiofrance") {
        packageName.set("com.mezri.radiofrance.feature.home.graphql")
        dependsOn(project(":core:network"))
    }
}