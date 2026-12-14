import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Multiplatform library module: Android plus the two iOS targets, and `commonTest`
 * running on the JVM. Each module still sets its own Android `namespace`.
 */
class KmpLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("com.android.kotlin.multiplatform.library")

        extensions.configure<KotlinMultiplatformExtension> {
            targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
                compileSdk {
                    version = release(libs.intVersion("compileSdk")) {
                        minorApiLevel = libs.intVersion("compileSdkMinor")
                    }
                }
                minSdk = libs.intVersion("minSdk")
                compilerOptions {
                    jvmTarget.set(JvmTarget.fromTarget(javaVersion.toString()))
                }
                // Off by default in this plugin. Without it commonTest has no JVM to run on.
                withHostTest {}
            }

            // Devices, and the simulator on Apple silicon. iosX64 (the simulator on Intel
            // Macs) is left out: AndroidX no longer publishes it.
            iosArm64()
            iosSimulatorArm64()

            sourceSets.commonTest.dependencies {
                implementation(libs.lib("kotlin-test"))
            }
        }
    }
}
