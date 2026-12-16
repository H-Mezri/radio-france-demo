plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.composeCompiler.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("kmpLibrary") {
            id = "radiofrance.kmp.library"
            implementationClass = "KmpLibraryConventionPlugin"
        }

        register("kmpCompose") {
            id = "radiofrance.kmp.compose"
            implementationClass = "KmpComposeConventionPlugin"
        }

        register("kmpFeature") {
            id = "radiofrance.kmp.feature"
            implementationClass = "KmpFeatureConventionPlugin"
        }

        register("apiConfig") {
            id = "radiofrance.api.config"
            implementationClass = "ApiConfigConventionPlugin"
        }
    }
}