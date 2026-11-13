package com.example.philliplacknertutorial.ui.features.retrofit_practice.core

sealed interface AppState<out T>

data class InitialState<T>(
    val initialData: T? = null
) : AppState<T>

data class LoadingState<T>(
    val currentData: T? = null
) : AppState<T>

data class FailureState<T>(
    val message: String,
    val oldData: T? = null,
    val type: FailureType = FailureType.API_CALL_FAILURE
) : AppState<T>

data class SuccessState<T>(
    val newData: T? = null,
    val message: String? = null
) : AppState<T>


enum class FailureType {
    API_CALL_FAILURE,
    SEARCH_FAILURE,
    UNKNOWN_FAILURE
}