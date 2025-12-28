package com.example.db_task5.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface TranslationApi {
    @GET("translate_a/t")
    suspend fun translate(
        @Query("client") client: String = "dict-chrome-ex",
        @Query("sl") sourceLanguage: String,
        @Query("tl") targetLanguage: String,
        @Query("q") text: String
    ): List<String>

    companion object {
        private const val BASE_URL = "https://clients5.google.com/"

        fun create(): TranslationApi{
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()


            return retrofit.create(TranslationApi::class.java)
        }
    }
}
