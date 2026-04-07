package com.lifecare.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "goals")
data class GoalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val deadline: Date?,
    val reminderEnabled: Boolean,
    val isCompleted: Boolean = false,
    val createdAt: Date = Date()
)

