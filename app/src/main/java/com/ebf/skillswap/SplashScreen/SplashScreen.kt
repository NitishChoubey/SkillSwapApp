package com.ebf.skillswap.SplashScreen

import android.graphics.fonts.Font
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ebf.skillswap.R

import androidx.compose.foundation.background
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ebf.skillswap.navigation.Routes
import kotlinx.coroutines.delay

@Composable

fun SplashScreen( modifier: Modifier ,  navController: NavHostController) {

    //taking the instance of viewModel
    val splashViewModel : SplashViewModel = viewModel()

    //Listening the state of startDestination from viewModel
    val startDestination by splashViewModel.startDestination.collectAsState()

    LaunchedEffect(startDestination){
        delay(1000)
        startDestination?.let{route ->
            //Jaise hi viewModel bataye ki kahan jaana hai , navigate karein
            navController.navigate(route){
                popUpTo(navController.graph.startDestinationId){inclusive = true}
            }

        }


    }

    val jomhuriaRegularFontFamily = FontFamily(
        androidx.compose.ui.text.font.Font(R.font.jomhuriaregular)
    )
    val latoFontFamily = FontFamily(
        androidx.compose.ui.text.font.Font(R.font.latoregular)
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        colorResource(id = R.color.color1splashscreen),
                        colorResource(id = R.color.color2splashscreen),
                        colorResource(id = R.color.color3splashscreen),

                        ),
                    start = Offset(0f, 0f),
                    end = Offset(1000f, 1000f)
                )
            )
    ) {

        val skillColor = Color.Black;
        val swapColor = colorResource(id = R.color.textcolor)

        val shadow = Shadow(
            color = Color.Black,
            offset = Offset(3f, 3f),
            blurRadius = 2f
        )

        val styledText = buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    color = skillColor,
                    fontWeight = FontWeight.Normal,
                    shadow = shadow,
                    letterSpacing = 1.sp
                )
            ) {
                append("Skill")
            }
            withStyle(
                style = SpanStyle(
                    color = swapColor,
                    fontWeight = FontWeight.Normal,
                    shadow = shadow,
                    letterSpacing = 1.sp
                )
            ) {
                append("swap")
            }
        }
        Column(modifier = Modifier.align(Alignment.Center)) {
            Text(
                text = styledText,
                fontWeight = FontWeight.Bold,
                fontSize = 110.sp,
                fontFamily = jomhuriaRegularFontFamily,

                // below the code is for setting the gradient

//                style = TextStyle(
//                    brush = Brush.linearGradient(
//                        colorStops = arrayOf(
//                            0.0f to Color.Black,
//                            0.40f to Color.Black,
//                            0.65f to colorResource(id = R.color.textcolor),
//                            1.0f to colorResource(id = R.color.textcolor)
//                        )
//                    )
//                )
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 40.dp, vertical = 70.dp)
        ) {
            Text(
                "Unlock your full potential and discover endless possibilities with",
                fontSize = 10.sp,
                fontFamily = latoFontFamily,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 40.dp, vertical = 57.dp)
        ) {
            Text(
                "Skill Swap",
                fontSize = 10.sp,
                fontFamily = latoFontFamily,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

        }
    }
}