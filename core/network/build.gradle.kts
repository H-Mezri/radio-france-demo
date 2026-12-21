plugins {
    id("radiofrance.kmp.library")
    id("radiofrance.api.config")
    alias(libs.plugins.apollo)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.apollo.runtime)
            implementation(libs.apollo.normalizedCache.sqlite)
            implementation(libs.koin.core)
            implementation(project(":core:domain"))
            implementation(project(":core:logging"))
        }
    }
}

apollo {
    service("radiofrance") {
        packageName.set("com.mezri.radiofrance.core.network.graphql")
        generateApolloMetadata.set(true)
        plugin("com.apollographql.cache:normalized-cache-apollo-compiler-plugin:${libs.versions.apolloCache.get()}")
        pluginArgument("com.apollographql.cache.packageName", packageName.get())
        introspection {
            endpointUrl.set("https://openapi.radiofrance.fr/v1/graphql")
            schemaFile.set(file("src/commonMain/graphql/schema.graphqls"))
            headers.put("X-Token", apiConfig.apiKey)
        }
        isADependencyOf(project(":feature:home"))
    }
}