package com.example.philliplacknertutorial.ui.features.test_composables

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AnimatedCircularProgressBar(
    maxNumber: Int,
    maxPercentage: Float,
    progressBarColor: Color = Color.Green,
    sizeOfBar: Dp = 100.dp,
    animationDuration: Int = 3000,
    animationDelay: Int = 3,
){
    var animationPlayed by remember { mutableStateOf(false) }
    val currentAnimValue = animateFloatAsState(
        targetValue = if(animationPlayed) maxPercentage else 0f,
        animationSpec = tween(
            delayMillis = animationDelay,
            durationMillis = animationDuration
        )
    )

    LaunchedEffect(Unit) { animationPlayed = true}

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Box(
            modifier = Modifier.size(sizeOfBar),
            contentAlignment = Alignment.Center
        ){
            Canvas(
                modifier = Modifier.size(sizeOfBar)
            ) {
                drawArc(
                    color = progressBarColor,
                    startAngle = -90f,
                    sweepAngle = 360 * currentAnimValue.value,
                    useCenter = false,
                    style = Stroke(10f, cap = StrokeCap.Round)
                )
            }
            Text(
                text = (currentAnimValue.value * maxNumber).toInt().toString(),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color.Black
            )
        }
    }
}