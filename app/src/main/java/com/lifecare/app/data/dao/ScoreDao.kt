package com.lifecare.app.data.dao

import androidx.room.*
import com.lifecare.app.data.entity.ScoreEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScoreDao {
    @Query("SELECT * FROM scores ORDER BY date DESC LIMIT 7")
    fun getRecentScores(): Flow<List<ScoreEntity>>

    @Query("SELECT AVG(totalScore) FROM scores")
    fun getAverageScore(): Flow<Double?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScore(score: ScoreEntity)

    @Query("SELECT MAX(totalScore) FROM scores")
    suspend fun getBestScore(): Int?
}

