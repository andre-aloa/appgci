package com.corregedoria.processos.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ProcessEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun dao(): ProcessDao

    companion object {
        fun get(context: Context): AppDatabase =
            Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "corregedoria_secure.db"
            ).build()
    }
}