package com.example.philliplacknertutorial.ui.features.custom_ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.philliplacknertutorial.ui.theme.ButtonBlue
import kotlin.math.abs

@Composable
fun FeaturesGrid(
    features: List<Feature>,
    modifier: Modifier = Modifier
){
    Column (modifier = modifier.fillMaxWidth()){
        Text(
            text = "Features",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(15.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 7.5.dp, end = 7.5.dp, bottom = 100.dp),
            modifier = Modifier.fillMaxHeight()
        ) {
            items(count = features.size){
                FeatureItem(feature = features[it])
            }
        }
    }
}


@Composable
fun FeatureItem(feature: Feature){
    BoxWithConstraints (
        modifier = Modifier
            .padding(7.5.dp)
            .aspectRatio(1f)
            .clip(RoundedCornerShape(10.dp))
            .background(color = feature.darkColor)
    ){
        val width = this.maxWidth
        val height = this.maxHeight

        val mediumColorPoint1 = Offset(0f, height.value * 0.3f)
        val mediumColorPoint2 = Offset(width.value * 0.1f, height.value * 0.35f)
        val mediumColorPoint3 = Offset(width.value * 0.4f, height.value * 0.05f)
        val mediumColorPoint4 = Offset(width.value * 0.75f, height.value * 0.7f)
        val mediumColorPoint5 = Offset(width.value * 1.4f, -height.value.toFloat())

        val mediumColorPath = Path().apply {
            moveTo(mediumColorPoint1.x, mediumColorPoint1.y)
            quadBezierHelper(mediumColorPoint1, mediumColorPoint2)
            quadBezierHelper(mediumColorPoint2, mediumColorPoint3)
            quadBezierHelper(mediumColorPoint2, mediumColorPoint3)
            quadBezierHelper(mediumColorPoint3, mediumColorPoint4)
            quadBezierHelper(mediumColorPoint4, mediumColorPoint5)
            lineTo(width.value.toFloat() + 100f, height.value.toFloat() + 100f)
            lineTo(-100f, height.value.toFloat() + 100f)
            close()
        }

        val lightColorPoint1 = Offset(0f, height.value * 0.3f)
        val lightColorPoint2 = Offset(width.value * 0.1f, height.value * 0.4f)
        val lightColorPoint3 = Offset(width.value * 0.3f, height.value * 0.35f)
        val lightColorPoint4 = Offset(width.value * 0.65f, height.value.toFloat())
        val lightColorPoint5 = Offset(width.value * 1.4f, -height.value.toFloat()/3f)

        val lightColorPath = Path().apply {
            moveTo(lightColorPoint1.x, lightColorPoint1.y)
            quadBezierHelper(lightColorPoint1, lightColorPoint2)
            quadBezierHelper(lightColorPoint2, lightColorPoint3)
            quadBezierHelper(lightColorPoint2, lightColorPoint3)
            quadBezierHelper(lightColorPoint3, lightColorPoint4)
            quadBezierHelper(lightColorPoint4, lightColorPoint5)
            lineTo(width.value.toFloat() + 100f, height.value.toFloat() + 100f)
            lineTo(-100f, height.value.toFloat() + 100f)
            close()
        }

        Canvas(Modifier.fillMaxSize()) {
            drawPath(
                path = mediumColorPath,
                color = feature.mediumColor
            )
            drawPath(
                path = lightColorPath,
                color = feature.lightColor
            )
        }
        Box(
            modifier = Modifier.padding(15.dp).fillMaxSize(),
            contentAlignment = Alignment.Center,
        ){
            Text(
                text = feature.title,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.align(Alignment.TopStart)
            )
            Icon(
                painter = painterResource(id = feature.iconId),
                contentDescription = feature.title,
                tint = Color.White,
                modifier = Modifier.align(Alignment.BottomStart)
            )
            Text(
                text = "Start",
                fontSize = 14.sp,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .clickable{}
                    .clip(RoundedCornerShape(10.dp))
                    .background(color = ButtonBlue)
                    .padding(vertical = 8.dp, horizontal = 10.dp)
            )
        }
    }
}



fun Path.quadBezierHelper(from: Offset, to: Offset){
    quadraticTo(
        from.x,
        from.y,
        abs(from.x + to.x)/2f,
        abs(from.y + to.y)/2f
    )
}


data class Feature(
    val title: String,
    @DrawableRes val iconId: Int,
    val lightColor: Color,
    val mediumColor: Color,
    val darkColor: Color,
)