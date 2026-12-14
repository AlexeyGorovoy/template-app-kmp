plugins {
    alias(libs.plugins.templateapp.feature.ui)
}

android {
    namespace = "eu.alexxdev.template.feature.repodetail.ui"
}

dependencies {
    implementation(project(":feature:repodetail:api"))
    implementation(project(":feature:repodetail:logic"))
}
