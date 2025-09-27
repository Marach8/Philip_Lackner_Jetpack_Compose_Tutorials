package com.example.philliplacknertutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.philliplacknertutorial.features.AnimationDemo
import com.example.philliplacknertutorial.features.ImageCard
import com.example.philliplacknertutorial.features.RenderScreen
import com.example.philliplacknertutorial.features.SnackBarAndTextField


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimationDemo()
            //SnackBarAndTextField()
            //RenderScreen()
//            Box(
//                modifier = Modifier.padding(30.dp).fillMaxWidth(0.5f)
//            ){
//                ImageCard(
//                    painter = painterResource(id = R.drawable.image),
//                    desc = "This is the image",
//                    title = "A very cool image"
//                )
//            }
        }
    }
}

