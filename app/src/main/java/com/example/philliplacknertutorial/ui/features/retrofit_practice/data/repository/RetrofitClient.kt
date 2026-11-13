package com.example.philliplacknertutorial.ui.features.retrofit_practice.data.repository

import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.models.ProductsResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


interface RetrofitClient{
    @GET("products")
    suspend fun getProducts(): ProductsResponse

    companion object{
        val BASE_URL: String = "https://dummyjson.com/";
    }
}


object RetrofitInstance{
    private val interceptor: HttpLoggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val client = OkHttpClient.Builder()
        .addInterceptor(interceptor)
        .build()

    val retrofitClient: RetrofitClient = Retrofit.Builder()
        .baseUrl(RetrofitClient.BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(RetrofitClient::class.java)
}