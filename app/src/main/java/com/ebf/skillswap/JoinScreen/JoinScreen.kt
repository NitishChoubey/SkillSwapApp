package com.ebf.skillswap.JoinScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults.shape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ebf.skillswap.R
import com.ebf.skillswap.navigation.Routes

@Composable

fun JoinScreen(modifier: Modifier , navHostController: NavHostController) {

    val ralewayfontFamily = FontFamily(
        Font(R.font.ralewaybold)
    )
    val ralewaymediumFontFamily = FontFamily(
        Font(R.font.ralewaymedium)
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

        Image(
            painter = painterResource(id = R.drawable.pic1),
            contentDescription = null,
            modifier = Modifier
                .size(200.dp)
                .offset(x = 200.dp, y = 250.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.pic2),
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .offset(x = 50.dp, y = 100.dp)
                .clip(shape = CircleShape)
                .graphicsLayer {
                    rotationZ = -30f
                }
        )
        Image(
            painter = painterResource(id = R.drawable.pic3),
            contentDescription = null,
            modifier = Modifier
                .size(70.dp)
                .offset(x = 20.dp, y = 250.dp)
                .clip(shape = RectangleShape)
                .graphicsLayer {
                    rotationZ = 30f
                }
        )
        Image(
            painter = painterResource(id = R.drawable.pic4),
            contentDescription = null,
            modifier = Modifier
                .size(130.dp)
                .offset(x = 210.dp, y = 100.dp)
                .clip(shape = CircleShape)
                .graphicsLayer {
                    rotationZ = 30f
                }
        )





        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 20.dp)
                .offset(y = 200.dp)
        ) {
            Text(
                text = "Let's  Get",
                fontWeight = FontWeight(weight = 1000),
                fontFamily = ralewayfontFamily,
               color = Color.Black ,
                fontSize = 57.sp
            )
            Text(
                text = "Started",
                fontWeight = FontWeight(weight = 1000),
                fontFamily = ralewayfontFamily,
                color = Color.Black ,
                fontSize = 57.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Unlock a world of limitless skills and knowledge with our free skill swapping app, where sharing is caring!",
                fontSize = 15.sp,
                fontWeight = FontWeight(weight = 600),
                fontFamily = ralewaymediumFontFamily ,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(110.dp))

            Button(
                onClick = {navHostController.navigate(Routes.CreateAccountScreen)},
                colors = ButtonDefaults.textButtonColors(containerColor = colorResource(id = R.color.buttonContainerColor)),
                modifier = Modifier.fillMaxWidth().size(51.dp) ,
                shape = CutCornerShape(percent = 10)
            ) {
                Text("Join Now", color = Color.White , fontSize = 20.sp )
            }

            Spacer(modifier =  Modifier.height(8.dp))
            Row(modifier = Modifier.padding(horizontal = 60.dp)) {
                Text(text = "Already have an account?" , color = Color.Gray)
                Text(text = " Login"  , fontWeight  = FontWeight.Bold , modifier = Modifier.clickable {navHostController.navigate(Routes.LoginScreen)  } , color = Color.Blue)
            }

        }


    }
}