plugins {
    alias(libs.plugins.templateapp.kmp.library)
    alias(libs.plugins.ksp)
    alias(libs.plugins.room)
}

kotlin {
    android {
        namespace = "eu.alexxdev.template.core.database"
    }

    // expect/actual objects, which Room needs, are still Beta in Kotlin. This only hides the warning.
    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.androidx.room.runtime)
            implementation(project(":core:common"))
            implementation(libs.androidx.sqlite.bundled)
            implementation(libs.koin.core)
        }
        androidMain.dependencies {
            implementation(libs.koin.android)
        }
    }
}

room3 {
    schemaDirectory("$projectDir/schemas")
}

// KSP runs once per target, so the Room compiler is added to each of them. A target missing
// here fails with "no actual for expect object TemplateDatabaseConstructor".
dependencies {
    add("kspAndroid", libs.androidx.room.compiler)
    add("kspIosArm64", libs.androidx.room.compiler)
    add("kspIosSimulatorArm64", libs.androidx.room.compiler)
}
