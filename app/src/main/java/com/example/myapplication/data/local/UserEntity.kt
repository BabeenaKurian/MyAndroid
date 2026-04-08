package com.example.myapplication.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "User")
data class UserEntity(@PrimaryKey val id:Int,
   val firstName:String,
    val lastName:String,
    val avatar:String,
    val email:String)