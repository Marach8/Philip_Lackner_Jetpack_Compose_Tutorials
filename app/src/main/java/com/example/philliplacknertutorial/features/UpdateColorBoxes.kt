package com.example.philliplacknertutorial.features

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.random.Random


@Composable
fun RenderScreen(){
    Column (
        modifier = Modifier.fillMaxSize()
    ){
        val color = remember { mutableStateOf(Color.Blue) }
        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxSize()
                .background(color = color.value)
        )
        Spacer(modifier = Modifier.height(20.dp))
        ColorBox1(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            onClick = {
                color.value = it
            }
        )
    }
}

@Composable
fun ColorBox1(
    onClick: (Color) -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
            .background(color = Color.Red)
            .clickable{
                val newColor = Color(
                    red = Random.nextFloat(),
                    blue = Random.nextFloat(),
                    green = Random.nextFloat()
                )
                onClick(newColor)
            }
    )
}