plugins {
    id("radiofrance.kmp.feature")
    alias(libs.plugins.apollo)
    alias(libs.plugins.mokkery)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:domain"))
            implementation(project(":core:network"))
            implementation(project(":core:player"))
            implementation(project(":core:designsystem"))
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}

apollo {
    service("radiofrance") {
        packageName.set("com.mezri.radiofrance.feature.home.graphql")
        dependsOn(project(":core:network"))
    }
}