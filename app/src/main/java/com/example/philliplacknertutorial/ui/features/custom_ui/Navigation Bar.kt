package com.example.philliplacknertutorial.ui.features.custom_ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.philliplacknertutorial.R
import com.example.philliplacknertutorial.ui.theme.AquaBlue
import com.example.philliplacknertutorial.ui.theme.ButtonBlue


val navList = listOf(
    NavItem(
        title = "Home",
        iconId = R.drawable.ic_home,
    ),
    NavItem(
        title = "Meditate",
        iconId = R.drawable.ic_bubble,
    ),
    NavItem(
        title = "Sleep",
        iconId = R.drawable.ic_moon,
    ),
    NavItem(
        title = "Music",
        iconId = R.drawable.ic_music,
    ),
    NavItem(
        title = "Profile",
        iconId = R.drawable.ic_profile
    ),
)

@Composable
fun CustomBottomNav(){
    var selectedIndex by remember { mutableIntStateOf(0) }
    Row (
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ){
        navList.forEachIndexed { index, navItem ->
            RenderNavItem(
                isSelected = selectedIndex == index,
                navItem = navItem,
                onClick = {selectedIndex = index}
            )
        }
    }
}

@Composable
fun RenderNavItem(
    isSelected: Boolean = false,
    navItem: NavItem,
    onClick: () -> Unit
){
    Column(
        modifier = Modifier.clickable{onClick()},
        verticalArrangement = Arrangement.spacedBy(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(color = if(isSelected) ButtonBlue else Color.Transparent)
                .padding(10.dp),
            contentAlignment = Alignment.Center
        ){
            Icon(
                painter = painterResource(id = navItem.iconId),
                contentDescription = navItem.title,
                tint = if(isSelected) Color.White else AquaBlue,
                modifier = Modifier.size(20.dp)
            )
        }

        Text(
            text = navItem.title,
            style = MaterialTheme.typography.bodyLarge,
            color = if(isSelected) Color.White else AquaBlue,
        )
    }
}

data class NavItem(
    @DrawableRes val iconId: Int,
    val title: String,
)