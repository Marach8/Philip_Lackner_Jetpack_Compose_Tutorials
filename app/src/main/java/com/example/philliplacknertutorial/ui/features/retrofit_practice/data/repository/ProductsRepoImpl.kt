package com.example.philliplacknertutorial.ui.features.retrofit_practice.data.repository

import android.util.Log
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.ApiResponse
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.ECException
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.Successful
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.Unsuccessful
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.models.ProductsResponse

class ProductsRepoImpl(
    val retrofitClient: RetrofitClient
) : ProductsRepo {
    override suspend fun getProducts(): ApiResponse<ProductsResponse> {
        return try{
            val productsResponse = retrofitClient.getProducts()
            Log.d("Products repo", "This is the Products response: $productsResponse")
            Successful(productsResponse)
        }
        catch(e: Exception){
            Unsuccessful(ECException.resolveException(e))
        }
    }
}