import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction

abstract class GenerateApiConfigTask : DefaultTask() {

    @get:Input
    @get:Optional
    abstract val apiKey: Property<String>

    @get:Input
    abstract val packageName: Property<String>

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val key = apiKey.orNull?.takeIf { it.isNotBlank() }
            ?: throw GradleException(
                "RF_API_KEY manquante : ajoutez RF_API_KEY=<votre clé> dans local.properties " +
                        "ou définissez la variable d'environnement RF_API_KEY."
            )

        val packageDir = outputDir.get().asFile.resolve(packageName.get().replace('.', '/'))
        packageDir.mkdirs()
        packageDir.resolve("ApiConfig.kt").writeText(
            """
            |package ${packageName.get()}
            |
            |internal object ApiConfig {
            |    const val RF_API_KEY = "$key"
            |}
            |""".trimMargin()
        )
    }
}