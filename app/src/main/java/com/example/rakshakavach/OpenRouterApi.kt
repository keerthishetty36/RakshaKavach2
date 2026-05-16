package com.example.rakshakavach

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface OpenRouterApi {

    @POST("v1/chat/completions")
    fun getAnswer(
        @Header("Authorization") auth: String,
        @Body request: OpenRouterRequest
    ): Call<OpenRouterResponse>
}