import org.gradle.api.Project

internal val Project.moduleNamespace: String
    get() = "com.mezri.radiofrance" + path.replace(':', '.').replace('-', '_')