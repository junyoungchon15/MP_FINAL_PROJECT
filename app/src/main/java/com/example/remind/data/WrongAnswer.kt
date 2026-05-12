package com.example.remind.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wrong_answers")
data class WrongAnswer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val importance: Int,
    val difficulty: Int,
    val question: String,
    val answer: String,
    val createdAt: Long = System.currentTimeMillis()
)