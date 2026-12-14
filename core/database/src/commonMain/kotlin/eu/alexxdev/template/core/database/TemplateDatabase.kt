package eu.alexxdev.template.core.database

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor

@Database(entities = [RepoEntity::class], version = 1, exportSchema = true)
@ConstructedBy(TemplateDatabaseConstructor::class)
abstract class TemplateDatabase : RoomDatabase() {
    abstract fun repoDao(): RepoDao
}


@Suppress("KotlinNoActualForExpect")
expect object TemplateDatabaseConstructor : RoomDatabaseConstructor<TemplateDatabase> {
    override fun initialize(): TemplateDatabase
}
