import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.create
import org.gradle.kotlin.dsl.register
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import java.util.Properties

class ApiConfigConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            val localPropertiesKey = providers
                .fileContents(rootProject.layout.projectDirectory.file("local.properties"))
                .asText
                .map { text ->
                    Properties().apply { load(text.reader()) }.getProperty("RF_API_KEY")
                }

            val apiKey = providers.environmentVariable("RF_API_KEY").orElse(localPropertiesKey)
            extensions.create<ApiConfigExtension>("apiConfig").apiKey.set(apiKey)

            val generateApiConfig = tasks.register<GenerateApiConfigTask>("generateApiConfig") {
                this.apiKey.set(apiKey)
                packageName.set(moduleNamespace)
                outputDir.set(layout.buildDirectory.dir("generated/apiconfig/commonMain/kotlin"))
            }

            pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
                extensions.configure<KotlinMultiplatformExtension> {
                    sourceSets.getByName("commonMain").kotlin.srcDir(
                        generateApiConfig.map { it.outputDir }
                    )
                }
            }
        }
    }
}