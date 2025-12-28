package com.example.db_task5.data

import com.example.db_task5.data.db.TranslationEntity

class TranslationRepository(
    private val localDataSource: LocalDataSource = LocalDataSource(),
    private val remoteDataSource: RemoteDataSource = RemoteDataSource()
) {
    suspend fun getTranslation(
        text: String,
        source: String,
        target: String
    ): String {
        val dbTranslation = localDataSource.getTranslation(text)

        if (dbTranslation != null) {
            return dbTranslation.translated
        }

        val remoteTranslation = remoteDataSource.getTranslation(text, source, target)

        val translated = remoteTranslation.joinToString(separator = " ")
        localDataSource.insertTranslation(
            TranslationEntity(
                original = text,
                translated = translated
            )
        )

        return translated
    }
}
