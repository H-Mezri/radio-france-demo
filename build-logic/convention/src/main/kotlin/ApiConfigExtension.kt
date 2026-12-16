import org.gradle.api.provider.Property

abstract class ApiConfigExtension {
    abstract val apiKey: Property<String>
}