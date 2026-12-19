import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

class KmpFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("radiofrance.kmp.compose")

            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

            dependencies {
                add("commonMainImplementation", libs.findLibrary("koin-core").get())
                add("commonMainImplementation", libs.findLibrary("koin-compose-viewmodel").get())
                add("commonMainImplementation", libs.findLibrary("androidx-lifecycle-viewmodelCompose").get())
                add("commonMainImplementation", libs.findLibrary("androidx-lifecycle-runtimeCompose").get())
                add("commonMainImplementation", libs.findLibrary("navigationevent-compose").get())
            }
        }
    }
}