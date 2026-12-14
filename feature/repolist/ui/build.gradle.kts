plugins {
    alias(libs.plugins.templateapp.feature.ui)
}

android {
    namespace = "eu.alexxdev.template.feature.repolist.ui"
}

dependencies {
    implementation(project(":feature:repolist:api"))
    implementation(project(":feature:repolist:logic"))
}
