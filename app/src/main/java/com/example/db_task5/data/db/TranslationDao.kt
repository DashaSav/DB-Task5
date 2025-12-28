package com.example.db_task5.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TranslationDao {
    @Insert
    suspend fun insert(translation: TranslationEntity)

    @Query("SELECT * FROM translations WHERE original = :text")
    suspend fun getTranslation(text: String): TranslationEntity?
}
