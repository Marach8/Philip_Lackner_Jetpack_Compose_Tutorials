package com.example.philliplacknertutorial.ui.features.custom_ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.philliplacknertutorial.ui.theme.BlueViolet1
import com.example.philliplacknertutorial.ui.theme.DeepBlue
import com.example.philliplacknertutorial.R
import com.example.philliplacknertutorial.ui.theme.Beige1
import com.example.philliplacknertutorial.ui.theme.Beige2
import com.example.philliplacknertutorial.ui.theme.Beige3
import com.example.philliplacknertutorial.ui.theme.BlueViolet2
import com.example.philliplacknertutorial.ui.theme.BlueViolet3
import com.example.philliplacknertutorial.ui.theme.LightGreen1
import com.example.philliplacknertutorial.ui.theme.LightGreen2
import com.example.philliplacknertutorial.ui.theme.LightGreen3
import com.example.philliplacknertutorial.ui.theme.OrangeYellow1
import com.example.philliplacknertutorial.ui.theme.OrangeYellow2
import com.example.philliplacknertutorial.ui.theme.OrangeYellow3

@Composable
fun SimpleUIScreen(){
    Scaffold {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DeepBlue)
                .padding(it)
        ){
            Column {
                RowHeading()
                RowOfChips(
                    chips = listOf("Morning", "Afternoon", "Evening", "Night", "Tomorrow")
                )
                DailyThoughtsSection()
                FeaturesGrid(
                    modifier = Modifier.weight(1f),
                    features = listOf(
                        Feature(
                            title = "Meditate daily",
                            darkColor = BlueViolet1,
                            iconId = R.drawable.ic_headphone,
                            lightColor = BlueViolet2,
                            mediumColor = BlueViolet3
                        ),
                        Feature(
                            title = "Drink Enough water",
                            darkColor = LightGreen1,
                            iconId = R.drawable.ic_videocam,
                            lightColor = LightGreen2,
                            mediumColor = LightGreen3
                        ),
                        Feature(
                            title = "Sleep 4 Hours",
                            darkColor = Beige1,
                            iconId = R.drawable.ic_headphone,
                            lightColor = Beige2,
                            mediumColor = Beige3
                        ),
                        Feature(
                            title = "Go to work",
                            darkColor = OrangeYellow1,
                            iconId = R.drawable.ic_videocam,
                            lightColor = OrangeYellow2,
                            mediumColor = OrangeYellow3
                        ),
                    )
                )
                CustomBottomNav()
            }
        }
    }
}

