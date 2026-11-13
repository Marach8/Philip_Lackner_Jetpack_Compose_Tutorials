package com.example.philliplacknertutorial.ui.features.custom_ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.AppState
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.FailureState
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.InitialState
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.LoadingState
import com.example.philliplacknertutorial.ui.features.retrofit_practice.core.SuccessState
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.models.Product
import com.example.philliplacknertutorial.ui.features.retrofit_practice.data.models.ProductsResponse
import com.example.philliplacknertutorial.ui.features.retrofit_practice.presentation.LocalProductsViewModel
import com.example.philliplacknertutorial.ui.features.retrofit_practice.presentation.ProductsViewModel
import com.example.philliplacknertutorial.ui.theme.ButtonBlue
import com.example.philliplacknertutorial.ui.theme.DarkerButtonBlue
import com.example.philliplacknertutorial.ui.theme.TextWhite

@Composable
fun RowOfChips(chips: List<String>){
    var selectedChipIndex by remember { mutableIntStateOf(0) }
    LazyRow {
        items(chips.size){
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(start = 15.dp, top = 15.dp, bottom = 15.dp)
                    .clickable { selectedChipIndex = it }
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        color = if (selectedChipIndex == it) ButtonBlue else DarkerButtonBlue
                    )
                    .padding(15.dp)
            ){
                Text(text = chips[it], color = TextWhite)
            }
        }
    }
}


@Composable
fun RenderProducts(){
    val productsViewModel: ProductsViewModel = LocalProductsViewModel.current

    val state: AppState<ProductsResponse> by
        productsViewModel.productsState.collectAsState()

    when(val st = state){
        is FailureState<ProductsResponse> -> {
            val errorMsg: String = st.message
        }
        is InitialState<ProductsResponse>,
        is LoadingState<ProductsResponse> -> {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                CircularProgressIndicator()
            }
        }
        is SuccessState<ProductsResponse> -> {
            val products: List<Product> = st.newData?.products ?: emptyList()
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ){
                items(
                    count = products.size
                ){
                    val product = products[it]
                    Text(
                        "($it)${product.title}",
                        modifier = Modifier.padding(end = 16.dp)
                    )
                }
            }
        }
    }
}