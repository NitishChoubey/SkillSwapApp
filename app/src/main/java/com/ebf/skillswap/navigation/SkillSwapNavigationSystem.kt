package com.ebf.skillswap.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ebf.skillswap.ChatScreen.ChatScreen
import com.ebf.skillswap.CreateAccountScreen.CreateAccountScreen
import com.ebf.skillswap.DOBScreen.DOBScreen

import com.ebf.skillswap.JoinScreen.JoinScreen
import com.ebf.skillswap.LoginScreen.LoginScreen
import com.ebf.skillswap.PersonalDetails.PersonalDetailsPage1
import com.ebf.skillswap.PersonalDetails.PersonalDetailsPage2
import com.ebf.skillswap.PersonalDetails.ProfilePictureScreen
import com.ebf.skillswap.SearchScreen.SearchScreen
import com.ebf.skillswap.SkillMatchScreen.SkillMatchScreen
import com.ebf.skillswap.SplashScreen.SplashScreen
import com.ebf.skillswap.UserProfileScreen.UserProfileScreen
import com.ebf.skillswap.HomeScreen.MainScreen


import kotlinx.coroutines.MainScope

@Composable
fun SkillSwapNavigationSystem(modifier: Modifier){

    val navController = rememberNavController()

    NavHost(startDestination = Routes.SplashScreen , navController = navController){

        composable<Routes.SplashScreen>{
            SplashScreen(modifier = Modifier ,  navController)
        }
        composable<Routes.JoinScreen> {
            JoinScreen(modifier = Modifier , navController)
        }
        composable<Routes.CreateAccountScreen>{
            CreateAccountScreen(modifier = Modifier , navController)
        }
        composable<Routes.LoginScreen> {
            LoginScreen(modifier = Modifier , navController)
        }
        composable<Routes.MainScreen> {
            MainScreen(modifier = Modifier, navController)
        }
        composable<Routes.DOBScreen> {
            DOBScreen(modifier = Modifier , navController)
        }
        composable<Routes.PersonalDetailsPage1> {
            PersonalDetailsPage1(modifier = Modifier , navController)
        }
        composable<Routes.PersonalDetailsPage2> {
            PersonalDetailsPage2(modifier = Modifier , navController)
        }
        composable<Routes.ProfilePictureScreen> {
            ProfilePictureScreen(modifier  =  Modifier , navController)
        }
        composable<Routes.SearchScreen> {
            SearchScreen(modifier  =  Modifier , navController)
        }
        composable<Routes.SkillMatchScreen>{
            SkillMatchScreen(modifier  =  Modifier , navController)
        }
        composable<Routes.ChatScreen>{
            ChatScreen(modifier  =  Modifier , navController)
        }
        composable<Routes.UserProfileScreen>{
            UserProfileScreen(modifier  =  Modifier , navController)
        }

    }
}