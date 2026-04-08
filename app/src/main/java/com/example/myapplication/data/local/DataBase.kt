package com.example.myapplication.data.local

import androidx.room.Database
import androidx.room.Entity
import androidx.room.RoomDatabase

@Database(entities = [PostEntity::class , UserEntity::class],
    version = 2)
abstract class DataBase: RoomDatabase() {
    abstract fun postDao():PostDao
    abstract fun UserDao():UserDao
}