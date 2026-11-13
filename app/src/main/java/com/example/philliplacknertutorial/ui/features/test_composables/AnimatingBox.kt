package com.example.philliplacknertutorial.ui.features.test_composables

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AnimatingBox(){
    val infiniteAnimation = rememberInfiniteTransition()
    val color by infiniteAnimation.animateColor(
        initialValue = Color.Blue,
        targetValue = Color.Magenta,
        animationSpec = infiniteRepeatable(
            tween (durationMillis = 1000,),
            repeatMode = RepeatMode.Reverse
        )
    )

    val size by infiniteAnimation.animateFloat(
        initialValue = 200f,
        targetValue = 300f,
        animationSpec = infiniteRepeatable(
            tween (durationMillis = 1000,),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Box(
            modifier = Modifier
                .size(size.dp)
                .background(color = color, shape = RoundedCornerShape(10.dec())),
            contentAlignment = Alignment.Center
        ){}
    }
}