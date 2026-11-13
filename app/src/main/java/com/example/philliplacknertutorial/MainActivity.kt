package com.example.philliplacknertutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.philliplacknertutorial.ui.features.custom_ui.SimpleUIScreen
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.repository.ProductsRepoImpl
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.repository.RetrofitInstance
import com.example.philliplacknertutorial.ui.features.retrofit_practice.presentation.LocalProductsViewModel
import com.example.philliplacknertutorial.ui.features.retrofit_practice.presentation.ProductsViewModel
import com.example.philliplacknertutorial.ui.theme.PhillipLacknerTutorialTheme


class MainActivity : ComponentActivity() {
    val viewModel by viewModels<ProductsViewModel> {
        viewModelFactory {
            initializer {
                ProductsViewModel(
                    ProductsRepoImpl(RetrofitInstance.retrofitClient)
                )
            }
        }
    }
//    val viewModel by viewModels<ProductsViewModel>(
//        factoryProducer = {
//            object : ViewModelProvider.Factory {
//                override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                    return ProductsViewModel(
//                        ProductsRepoImpl(RetrofitInstance.retrofitClient)
//                    ) as T
//                }
//            }
//        }
//    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PhillipLacknerTutorialTheme {
                CompositionLocalProvider(
                    LocalProductsViewModel provides viewModel
                ) {
                    SimpleUIScreen()
                }
            }
        }
    }
}

