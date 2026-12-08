package com.example.mvvmdaggerbasemodel.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mvvmdaggerbasemodel.db.dao.CommentDao
import com.example.mvvmdaggerbasemodel.db.entity.CommentEntity

@Database(entities = [CommentEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun commentDao(): CommentDao
}
