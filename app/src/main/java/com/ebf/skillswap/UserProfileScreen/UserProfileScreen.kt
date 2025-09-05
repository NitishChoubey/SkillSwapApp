package com.ebf.skillswap.UserProfileScreen

import android.R.attr.onClick


import androidx.compose.ui.graphics.Color
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.ebf.skillswap.HomeScreen.BottomBar


import com.ebf.skillswap.R
import okhttp3.internal.http2.Header

@Composable
fun UserProfileScreen(modifier: Modifier, navController: NavHostController) {

    val profileViewModel: ProfileViewModel = viewModel()
    val userProfile = profileViewModel.userProfile

    //Jab screen pehli baar banega , toh profile fetch krega
    LaunchedEffect(Unit) {
        profileViewModel.fetchUserProfile()
    }

    val poppinsFontBoldFamily = FontFamily(
        Font(R.font.poppinsbold) ,

    )
    val poppinsFontRegularFamily = FontFamily(
        Font(R.font.poppinsregular) ,

        )

    var imageUri by remember { mutableStateOf<Uri?>(null) }


    //Image Picker Launcher
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Scaffold(
        bottomBar = { BottomBar(navController = navController as NavHostController) }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorResource(id = R.color.backgroundcolorMainScreen))
                .padding(paddingValues)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 25.dp, top = 15.dp)
            ) {
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(id = R.drawable.bringback),
                        contentDescription = null,
                        modifier = Modifier.size(width = 19.dp, height = 16.dp),
                        tint = colorResource(id = R.color.white)

                    )
                }
                Spacer(modifier = Modifier.width(300.dp))
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.iconnotification),
                        contentDescription = null,
                        modifier = Modifier
                            .size(width = 30.dp, height = 30.dp)

                    )


                }

            }

            Column(
                modifier = Modifier

                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(130.dp))

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                        .background(color = colorResource(id = R.color.backgroundcolor2MainScreen))
                        // Add padding inside this column for its content
                        .padding(top = 60.dp) // Extra padding for the user's name below the picture
                ) {

                    Text(
                        text = "${userProfile?.firstName?:"User"} ${userProfile?.lastName?:""}",
                        modifier = Modifier.padding(start = 143.dp),

                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontFamily = poppinsFontBoldFamily,
                        fontSize = 20.sp
                    )

                    Spacer(modifier = Modifier.height(60.dp))

                    Column(modifier = Modifier.padding(start = 35.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable {}
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.iconprofile),
                                contentDescription = null,
                                modifier = Modifier.size(width = 57.dp, height = 53.dp)

                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "Edit Profile",
                                fontSize = 16.sp,
                                fontFamily = poppinsFontRegularFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(30.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable {}
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.iconsecurity),
                                contentDescription = null,
                                modifier = Modifier.size(width = 57.dp, height = 53.dp)

                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "Security",
                                fontSize = 16.sp,
                                fontFamily = poppinsFontRegularFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(30.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable {}
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.iconsetting),
                                contentDescription = null,
                                modifier = Modifier.size(width = 57.dp, height = 53.dp)

                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "Setting",
                                fontSize = 16.sp,
                                fontFamily = poppinsFontRegularFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(30.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable {}
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.iconhelp),
                                contentDescription = null,
                                modifier = Modifier.size(width = 57.dp, height = 53.dp)

                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "Help",
                                fontSize = 16.sp,
                                fontFamily = poppinsFontRegularFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(30.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable {}
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.iconlogout),
                                contentDescription = null,
                                modifier = Modifier.size(width = 57.dp, height = 53.dp)

                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "Logout",
                                fontSize = 16.sp,
                                fontFamily = poppinsFontRegularFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    }

                }


            Log.d("UserProfileScreen", "URL passed to Coil: ${userProfile?.profilePictureUrl}")
            Image(
                painter = rememberAsyncImagePainter(
                    model = userProfile?.profilePictureUrl?: ""
                ),
                contentDescription = null,
                modifier = Modifier
                    .padding(top = 80.dp)
                    .align(Alignment.TopCenter)
                    .size(100.dp)
                    .clip(shape = CircleShape)
                    .border(
                        2.dp,
                        color = androidx.compose.ui.graphics.Color.Gray,
                        shape = CircleShape
                    )
                    .clickable { imagePickerLauncher.launch("image/*") }
            )


        }


    }
    }






