package com.lifecare.app.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.lifecare.app.data.entity.LogEntity
import com.lifecare.app.data.entity.GoalEntity
import com.lifecare.app.data.entity.ScoreEntity

@Database(
    entities = [LogEntity::class, GoalEntity::class, ScoreEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LifecareDatabase : RoomDatabase() {

    abstract fun logDao(): LogDao
    abstract fun goalDao(): GoalDao
    abstract fun scoreDao(): ScoreDao

    companion object {
        @Volatile
        private var INSTANCE: LifecareDatabase? = null

        fun getDatabase(context: Context): LifecareDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LifecareDatabase::class.java,
                    "lifecare_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

