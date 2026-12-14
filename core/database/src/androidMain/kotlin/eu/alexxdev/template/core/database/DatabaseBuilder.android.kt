package eu.alexxdev.template.core.database

import androidx.room3.Room
import androidx.room3.RoomDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.scope.Scope

internal actual fun Scope.databaseBuilder(): RoomDatabase.Builder<TemplateDatabase> =
    Room.databaseBuilder<TemplateDatabase>(androidContext(), DATABASE_NAME)
