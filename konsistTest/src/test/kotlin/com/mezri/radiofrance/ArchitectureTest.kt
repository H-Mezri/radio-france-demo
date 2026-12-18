package com.mezri.radiofrance

import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.api.ext.list.withPackage
import com.lemonappdev.konsist.api.verify.assertFalse
import com.lemonappdev.konsist.api.verify.assertTrue
import kotlin.test.Test

class ArchitectureTest {

    @Test
    fun clean_domain_layer() {
        Konsist.scopeFromProject()
            .files
            .withPackage("..domain..")
            .assertFalse { file ->
                file.imports.any { import ->
                    import.name.contains(".data.") ||
                            import.name.contains(".ui.") ||
                            import.name.startsWith("androidx.") ||
                            import.name.startsWith("android.") ||
                            import.name.startsWith("com.apollographql.")
                }
            }
    }

    @Test
    fun clean_data_layer() {
        Konsist.scopeFromProject()
            .files
            .withPackage("..data..")
            .assertFalse { file ->
                file.imports.any { import ->
                    import.name.contains(".ui.")
                }
            }
    }

    @Test
    fun clean_ui_layer() {
        Konsist.scopeFromProject()
            .files
            .withPackage("..ui..")
            .assertFalse { file ->
                file.imports.any { import ->
                    import.name.contains(".data.")
                }
            }
    }

    @Test
    fun clean_design_system_layer() {
        Konsist.scopeFromProject()
            .files
            .withPackage("..designsystem..")
            .assertFalse { file ->
                file.imports.any { import ->
                    import.name.contains(".feature.") ||
                            import.name.contains(".domain.") ||
                            import.name.contains(".player.")
                }
            }
    }

    @Test
    fun clean_core_layers() {
        Konsist.scopeFromProject()
            .files
            .withPackage("..core..")
            .assertFalse { file ->
                file.imports.any { import ->
                    import.name.contains(".feature.")
                }
            }
    }

    @Test
    fun feature_declarations_are_internal() {
        Konsist.scopeFromProduction()
            .classesAndInterfacesAndObjects(includeNested = false)
            .withPackage("com.mezri.radiofrance.feature..")
            .assertTrue { declaration -> declaration.hasInternalModifier }
    }
}
