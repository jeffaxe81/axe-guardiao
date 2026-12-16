package com.axe.guardiao.storage
import androidx.room.Database
import androidx.room.RoomDatabase
@Database(entities = [EventEntity::class], version = 1, exportSchema = true)
abstract class GuardiaoDatabase : RoomDatabase() { abstract fun eventDao(): EventDao }
