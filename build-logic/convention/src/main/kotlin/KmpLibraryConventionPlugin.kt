import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.multiplatform")
            pluginManager.apply("com.android.kotlin.multiplatform.library")

            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
            fun intVersion(alias: String) = libs.findVersion(alias).get().requiredVersion.toInt()

            val moduleNamespace = moduleNamespace
            val compileSdkVersion = intVersion("android-compileSdk")
            val compileSdkMinor = intVersion("android-compileSdkMinor")
            val minSdkVersion = intVersion("android-minSdk")

            extensions.configure<KotlinMultiplatformExtension> {
                iosArm64()
                iosSimulatorArm64()

                targets.withType(KotlinMultiplatformAndroidLibraryTarget::class.java).configureEach {
                    namespace = moduleNamespace
                    compileSdk {
                        version = release(compileSdkVersion) {
                            minorApiLevel = compileSdkMinor
                        }
                    }
                    minSdk = minSdkVersion
                    compilerOptions {
                        jvmTarget.set(JvmTarget.JVM_11)
                    }
                    // Exécute commonTest aussi sur la JVM (tests Android en local)
                    withHostTest { }
                }
            }
        }
    }
}