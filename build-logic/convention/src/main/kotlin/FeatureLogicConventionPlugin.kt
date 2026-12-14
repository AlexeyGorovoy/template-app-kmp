import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * A feature's `logic` module: everything except rendering, shared by Android and iOS.
 * The module adds any core modules beyond the ones listed here.
 */
class FeatureLogicConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("templateapp.kmp.library")
        pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")

        extensions.configure<KotlinMultiplatformExtension> {
            sourceSets.commonMain.dependencies {
                implementation(project(":core:common"))
                implementation(libs.lib("koin-core-viewmodel"))
                // api: ViewModel is a supertype of the classes this module exposes.
                api(libs.lib("androidx-lifecycle-viewmodel"))
            }
            sourceSets.commonTest.dependencies {
                implementation(project(":core:testing"))
            }
        }
    }
}
