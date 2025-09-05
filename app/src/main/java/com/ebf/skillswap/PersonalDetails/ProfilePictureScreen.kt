package com.ebf.skillswap.PersonalDetails

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter

import com.ebf.skillswap.R
import com.ebf.skillswap.navigation.Routes
import com.ebf.skillswap.viewmodel.AuthViewModel


@Composable
fun ProfilePictureScreen(modifier: Modifier , navHostController: NavHostController) {

    val authViewModel : AuthViewModel = viewModel()
    val context = LocalContext.current

    var imageUri by  remember {mutableStateOf<Uri?>(null)}

    //Image Picker Launcher
    val imagePickerLauncher =  rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    LaunchedEffect(authViewModel.imageUploadSuccess) {
        if(authViewModel.imageUploadSuccess){
            Toast.makeText(context , "Image uploaded successfully!" , Toast.LENGTH_SHORT).show()
            navHostController.navigate(Routes.MainScreen)
            authViewModel.imageUploadSuccess = false // resetting the flag

        }
    }

    LaunchedEffect(authViewModel.errorMessage) {
        if (authViewModel.errorMessage.isNotEmpty()) {
            Toast.makeText(context, authViewModel.errorMessage, Toast.LENGTH_LONG).show()
            authViewModel.errorMessage = "" // Reset the flag
        }
    }



    val publicSansBoldFont = FontFamily(
        Font(R.font.publicsansbold, FontWeight.Bold))

    val ralewaymediumFontFamily = FontFamily(
        Font(R.font.ralewaymedium, FontWeight.Medium)
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.background))
            .padding(top = 50.dp, start = 22.dp, end = 31.dp)
    ) {
        Column() {
            Text(
                "Upload your Pictures",
                color = Color.Black,
                fontSize = 30.sp,
                fontFamily = publicSansBoldFont,
                fontWeight = FontWeight.Bold ,
                modifier = Modifier.padding(top = 50.dp)
            )

            Text(
                "Personalize your account with a profile picture upload",
                color = Color.Black,
                fontSize = 13.sp,
                fontFamily = ralewaymediumFontFamily,
                fontWeight = FontWeight.Medium ,

            )

            Spacer(modifier = Modifier.height(80.dp))

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .clip(shape = CircleShape)
                        .border(2.dp, color = Color.Black, shape = CircleShape)
                        .clickable { imagePickerLauncher.launch("image/*") }
                ){
                    if(imageUri != null){
                        Image(
                            painter = rememberAsyncImagePainter(imageUri),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(shape = CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Image(
                            painterResource(id = R.drawable.portraitplaceholder),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .align(Alignment.Center)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text("Click on the circle to select the image from your device" , color = Color.Black , fontSize = 10.sp)
            }



            Spacer(modifier = Modifier.height(50.dp))


            Button(onClick = {} , modifier = Modifier.fillMaxWidth(1f ).padding(start = 50.dp , end= 60.dp) ) {

                Text("Skip for Now" , fontSize = 17.sp)

            }


            Spacer(modifier = Modifier.height(50.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Back Button
                IconButton(
                    onClick = { /* Handle back action */ },
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(color = colorResource(id = R.color.background))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }

                // Next Button
                Button(
                    onClick = {

                            imageUri?.let{ uri ->
                                authViewModel.uploadProfileImage(uri)
                            } ?: run {
                                Toast.makeText(context ,"Please select an image first" , Toast.LENGTH_SHORT ).show()
                    }




                    },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .height(51.dp)
                        .width(132.dp).padding(end = 3.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.buttonContainerColor)
                    )
                ) {
                    Text(text = "Done", fontSize = 16.sp, color = Color.White)
                }
            }



        }
    }
}
