package com.example.db_task5.data

import com.example.db_task5.TranslationApp
import com.example.db_task5.data.db.AppDatabase
import com.example.db_task5.data.db.TranslationEntity

class LocalDataSource() {

    private val dao = AppDatabase.getDatabase(TranslationApp.appContext).translationDao()

    suspend fun getTranslation(text: String) =
        dao.getTranslation(text)

    suspend fun insertTranslation(translationEntity: TranslationEntity) =
        dao.insert(translationEntity)
}
