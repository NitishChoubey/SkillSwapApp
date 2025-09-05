package com.ebf.skillswap.SkillMatchScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.navigation.NavHostController
import com.ebf.skillswap.HomeScreen.BottomBar
import com.ebf.skillswap.R
import com.ebf.skillswap.navigation.Routes

@Composable
fun SkillMatchScreen(modifier : Modifier , navController : NavHostController){

    Scaffold(bottomBar = {BottomBar(navController = navController as NavHostController)}
    ){
            paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorResource(id=  R.color.backgroundcolorMainScreen))
                .padding(bottom = paddingValues.calculateBottomPadding())
        ){
            item {
                Column {
                    Text(text = "Skill Match Screen")
                }
            }
        }
    }
}