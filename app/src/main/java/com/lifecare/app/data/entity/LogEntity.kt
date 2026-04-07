package com.lifecare.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "logs")
data class LogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val activity: String,
    val emotion: String,
    val scoreImpact: Int,
    val timestamp: Date = Date(),
    val source: String = "manual" // manual, notification, sensor
)

