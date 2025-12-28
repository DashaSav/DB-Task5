package com.example.db_task5.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "translations")
data class TranslationEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val translated: String,
    val original: String,
)
