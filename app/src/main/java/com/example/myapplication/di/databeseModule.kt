package com.example.myapplication.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myapplication.data.local.DataBase
import com.example.myapplication.data.local.MIGRATION_1_2
import com.example.myapplication.data.local.PostDao
import com.example.myapplication.data.local.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class databeseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context):DataBase{
        return Room.databaseBuilder(context,DataBase::class.java,"app_db")
            .addMigrations(MIGRATION_1_2)
            .build()
    }



    @Provides
    @Singleton
    fun providesPostDao(db:DataBase):PostDao{
       return db.postDao()
    }

    @Provides
    @Singleton
    fun providesUserDao(db:DataBase):UserDao{
       return db.UserDao()
    }
}