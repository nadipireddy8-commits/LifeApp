package com.lifecare.app.data.dao

import androidx.room.*
import com.lifecare.app.data.entity.LogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LogDao {
    @Query("SELECT * FROM logs ORDER BY timestamp DESC LIMIT 50")
    fun getRecentLogs(): Flow<List<LogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: LogEntity)

    @Query("DELETE FROM logs WHERE timestamp < :cutoffDate")
    suspend fun deleteOldLogs(cutoffDate: Date)
}

