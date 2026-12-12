package com.example.movie.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(entities = [MovieEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun movieDAO(): MovieDAO
}