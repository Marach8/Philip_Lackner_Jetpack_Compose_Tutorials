package com.example.philliplacknertutorial.ui.features.retrofit_practice.presentation

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.*
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.models.ProductsResponse
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.repository.ProductsRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val productsRepo: ProductsRepo
): ViewModel() {
    val productsState = MutableStateFlow<AppState<ProductsResponse>>(InitialState())

    fun getProducts(){
        productsState.value = LoadingState()
        viewModelScope.launch {
            try {
                when (val productsResponse = productsRepo.getProducts()) {
                    is Successful<ProductsResponse> -> {
                        val products:ProductsResponse? = productsResponse.data
                        productsState.value = SuccessState(products)
                    }
                    is Unsuccessful<ProductsResponse> -> {
                        val error = productsResponse.error
                        productsState.value = FailureState(error.message)
                    }
                }
            }
            catch(_: Exception){
                productsState.value = FailureState(
                    "Ooops something went wrong while fetching products")
            }
        }
    }
}

val LocalProductsViewModel = staticCompositionLocalOf<ProductsViewModel>{
    error("ProductsViewModel not provided")
}