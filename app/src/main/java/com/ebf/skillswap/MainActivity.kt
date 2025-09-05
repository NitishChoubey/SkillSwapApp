package com.ebf.skillswap

import android.graphics.Paint.Join
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.ebf.skillswap.CreateAccountScreen.CreateAccountScreen
import com.ebf.skillswap.DOBScreen.DOBScreen
import com.ebf.skillswap.HomeScreen.BottomBar

import com.ebf.skillswap.JoinScreen.JoinScreen
import com.ebf.skillswap.LoginScreen.LoginScreen
import com.ebf.skillswap.PersonalDetails.PersonalDetailsPage1
import com.ebf.skillswap.PersonalDetails.PersonalDetailsPage2
import com.ebf.skillswap.PersonalDetails.ProfilePictureScreen
import com.ebf.skillswap.SplashScreen.SplashScreen

import com.ebf.skillswap.navigation.Routes
import com.ebf.skillswap.navigation.SkillSwapNavigationSystem
import com.ebf.skillswap.ui.theme.SkillSwapTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SkillSwapTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SkillSwapNavigationSystem(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

