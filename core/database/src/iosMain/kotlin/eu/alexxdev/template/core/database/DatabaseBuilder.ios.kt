package eu.alexxdev.template.core.database

import androidx.room3.Room
import androidx.room3.RoomDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.scope.Scope
import platform.Foundation.NSApplicationSupportDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

internal actual fun Scope.databaseBuilder(): RoomDatabase.Builder<TemplateDatabase> =
    Room.databaseBuilder<TemplateDatabase>(name = "${applicationSupportDirectory()}/$DATABASE_NAME")

@OptIn(ExperimentalForeignApi::class)
private fun applicationSupportDirectory(): String {
    val directory = NSFileManager.defaultManager.URLForDirectory(
        directory = NSApplicationSupportDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = true,
        error = null,
    )
    return requireNotNull(directory?.path) { "No application support directory" }
}
