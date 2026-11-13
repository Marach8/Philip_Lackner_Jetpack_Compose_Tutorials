package com.example.philliplacknertutorial.ui.features.retrofit_practice.data.repository

import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.ApiResponse
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.models.ProductsResponse

interface ProductsRepo {
    suspend fun getProducts(): ApiResponse<ProductsResponse>
}