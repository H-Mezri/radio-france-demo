plugins {
    id("radiofrance.kmp.compose")
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    listOf(iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.koin.core)
            implementation(project(":core:logging"))
            implementation(project(":core:network"))
            implementation(project(":feature:home"))
            implementation(project(":core:player"))
            implementation(project(":feature:player"))
            implementation(project(":core:designsystem"))
            implementation(libs.navigation3.ui)
            implementation(libs.lifecycle.viewmodel.navigation3)
            implementation(libs.koin.compose.navigation3)
        }
    }
}