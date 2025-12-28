package com.example.db_task5.data

class RemoteDataSource {
    private val api = TranslationApi.create()

    suspend fun getTranslation(
        text: String,
        sourceLanguage: String = "en",
        targetLanguage: String = "ru"
    ): List<String> {
        val response = api.translate(
            sourceLanguage = sourceLanguage,
            targetLanguage = targetLanguage,
            text = text
        )

        return response
    }
}
