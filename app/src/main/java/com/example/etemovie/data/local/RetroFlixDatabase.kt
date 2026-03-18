package com.example.etemovie.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Rental::class], version = 1, exportSchema = false)
abstract class RetroFlixDatabase : RoomDatabase() {

    abstract fun rentalDao(): RentalDao

    companion object {
        @Volatile
        private var INSTANCE: RetroFlixDatabase? = null

        fun getDatabase(context: Context): RetroFlixDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RetroFlixDatabase::class.java,
                    "retroflix_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
