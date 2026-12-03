package com.devnotebook.milspec.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [Note::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}

object AppDatabaseProvider {
    @Volatile private var INSTANCE: AppDatabase? = null

    fun init(context: Context) {
        if (INSTANCE == null) {
            synchronized(this) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "milspec.db"
                ).fallbackToDestructiveMigration().build()
            }
        }
    }

    fun db(): AppDatabase = INSTANCE ?: error("AppDatabase not initialized")
    fun noteDao(): NoteDao = db().noteDao()
}
