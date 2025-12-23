package com.example.lab4.api

import com.example.lab4.data.QuotesResponse
import retrofit2.Call
import retrofit2.http.GET

interface QuoteApi {

    @GET("quotes")
    fun getQuotes(): Call<QuotesResponse>
}
