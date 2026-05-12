package com.example.remind.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WrongAnswerDao {
    @Insert
    suspend fun insert(item: WrongAnswer)

    @Update
    suspend fun update(item: WrongAnswer)

    @Delete
    suspend fun delete(item: WrongAnswer)

    @Query("SELECT * FROM wrong_answers ORDER BY createdAt DESC")
    fun getAll(): Flow<List<WrongAnswer>>

    @Query("SELECT * FROM wrong_answers WHERE subject = :subject")
    fun getBySubject(subject: String): Flow<List<WrongAnswer>>

    @Query("SELECT * FROM wrong_answers WHERE difficulty = :difficulty")
    fun getByDifficulty(difficulty: Int): Flow<List<WrongAnswer>>

    @Query("SELECT * FROM wrong_answers WHERE importance = :importance")
    fun getByImportance(importance: Int): Flow<List<WrongAnswer>>
}