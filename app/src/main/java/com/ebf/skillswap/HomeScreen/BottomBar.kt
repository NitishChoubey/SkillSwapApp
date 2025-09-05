package com.ebf.skillswap.HomeScreen

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column



import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ebf.skillswap.R
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ebf.skillswap.navigation.Routes

@Composable

fun BottomBar(navController: NavHostController) {
    val navItems = listOf(
        NavItem(R.drawable.homeicon, Routes.MainScreen),
        NavItem(R.drawable.searchscreen, Routes.SearchScreen),
        NavItem(R.drawable.skillmatch, Routes.SkillMatchScreen),
        NavItem(R.drawable.chaticon, Routes.ChatScreen),
        NavItem(R.drawable.profile, Routes.UserProfileScreen)
    )


    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route


    NavigationBar(
        containerColor = colorResource(id = R.color.bottombabackgroundcolor),
        modifier = Modifier.height(110.dp)
            .padding( bottom = 20.dp)

                .clip(RoundedCornerShape(30.dp))
                .fillMaxWidth(),

        ) {
            navItems.forEach { item ->
                NavigationBarItem(
                    icon = {
                        Icon(
                            painterResource(id = item.iconResId),
                            contentDescription = "home icon logo",
                            tint = Color.Black,
                            modifier = Modifier.size(30.dp),


                            )
                    },

                    selected = currentRoute == item.route.toString(),
                    onClick = {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop =
                                true;//ye ek hi screen ke multiple copies bnne se rokta hai
                            restoreState =
                                true //ye screen ke ussi state ko maintain ko restore rkhega jhaa apn uss screen ko chor ke gye the

                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = colorResource(id = R.color.selectediconcolor),
                        selectedTextColor = colorResource(id = R.color.selectediconcolor),

                        )


                )

            }
    }

}

