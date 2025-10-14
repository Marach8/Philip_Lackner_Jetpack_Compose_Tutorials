package com.example.philliplacknertutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import com.example.philliplacknertutorial.ui.features.custom_ui.SimpleUIScreen
import com.example.philliplacknertutorial.ui.theme.PhillipLacknerTutorialTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            AnimatedCircularProgressBar(
//                maxNumber = 200,
//                maxPercentage = 0.9f
//            )
//            AnimatingBox()
            PhillipLacknerTutorialTheme{
                SimpleUIScreen()
            }
//            SnackBarAndTextField()
//            RenderScreen()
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

