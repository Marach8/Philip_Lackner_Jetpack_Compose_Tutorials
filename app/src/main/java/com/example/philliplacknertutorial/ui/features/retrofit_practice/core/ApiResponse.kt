package com.example.philliplacknertutorial.ui.features.retrofit_practice.core

sealed interface ApiResponse<out T>

data class Successful<T>(
    val data: T? = null
) : ApiResponse<T>

data class Unsuccessful<T>(
    val error: ECException
) : ApiResponse<T>