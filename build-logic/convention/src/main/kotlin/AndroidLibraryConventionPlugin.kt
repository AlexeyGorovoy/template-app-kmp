import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** Android library module: SDK levels, Java level and test runner. */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.library")

        extensions.configure<LibraryExtension> {
            compileSdk {
                version = release(libs.intVersion("compileSdk")) {
                    minorApiLevel = libs.intVersion("compileSdkMinor")
                }
            }
            defaultConfig {
                minSdk = libs.intVersion("minSdk")
                testInstrumentationRunner = TEST_RUNNER
            }
            compileOptions {
                sourceCompatibility = javaVersion
                targetCompatibility = javaVersion
            }
        }
    }
}
