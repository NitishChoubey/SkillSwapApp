package com.ebf.skillswap.HomeScreen


import android.icu.util.Calendar
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color


import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.ebf.skillswap.HomeScreen.BottomBar
import com.ebf.skillswap.R
import com.ebf.skillswap.navigation.Routes

@Composable

fun MainScreen(modifier : Modifier ,navController: NavController) {




    Scaffold(
        bottomBar = {BottomBar(navController = navController as NavHostController)}
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorResource(id=  R.color.backgroundcolorMainScreen))
                .padding(bottom = paddingValues.calculateBottomPadding())
        ) {

            item {
                HeaderSection()
            }
        }
    }
}
@Composable
    fun HeaderSection() {

    val greeting = remember { getGreetingMessage() }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorResource(id = R.color.backgroundcolorMainScreen))
                .padding(top = 50.dp, start = 22.dp, end = 31.dp)
        ) {
            Column (){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(R.drawable.skillswaplogo),

                        contentDescription = "logo",
                        modifier = Modifier.size(width = 63.dp, height = 70.dp)
                    )
                    Spacer(modifier = Modifier.width(250.dp))
                    Image(
                        painter = painterResource(R.drawable.iconnotification),
                        contentDescription = null,
                        modifier = Modifier
                            .size(width = 40.dp, height = 45.dp)
                            .padding(top = 10.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Hi , Welcome Back",
                    fontSize = 22.sp,
                    modifier = Modifier
                        .width(278.dp)
                        .height(22.dp),
                    fontWeight = FontWeight.Bold ,
                    color = Color.White ,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = greeting, fontSize = 15.sp , color = Color.White)

                Text(
                    "Swap , Learn , Grow",
                    fontSize = 30.sp,
                    modifier = Modifier.padding(start = 45.dp, top = 40.dp),
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )


            }
        }
    }


//Dynamic Greeting ke liye function
private fun getGreetingMessage(): String {

    val calendar = Calendar.getInstance() // phone ka current time milega isse

    val hourOfDay = calendar.get(Calendar.HOUR_OF_DAY)  //YE HOURS DEGA 24hrs format me

    //logic to chnage the greeting according to time

    return when (hourOfDay) {
        in 5..11 -> "Good Morning"
        in 12..16 -> "Good Afternoon"
        in 17..20 -> "Good Evening"
        else -> "Good Night"
    }
}


