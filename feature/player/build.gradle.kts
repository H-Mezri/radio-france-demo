plugins {
    id("radiofrance.kmp.feature")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:player"))
            implementation(project(":core:designsystem"))
            implementation(project(":core:domain"))
        }
    }
}