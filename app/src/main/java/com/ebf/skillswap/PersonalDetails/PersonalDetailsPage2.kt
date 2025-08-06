package com.ebf.skillswap.PersonalDetails

import android.widget.Toast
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.ebf.skillswap.R
import com.ebf.skillswap.navigation.Routes
import com.ebf.skillswap.viewmodel.AuthViewModel
import java.net.URL

@Composable
fun PersonalDetailsPage2(modifier: Modifier , navHostController: NavHostController){

    val authViewModel : AuthViewModel = viewModel()
    val context = LocalContext.current

    LaunchedEffect(authViewModel.personalprofileUpdateSuccess1) {
        if (authViewModel.personalprofileUpdateSuccess1) {
            Toast.makeText(context, "Details saved successfully", Toast.LENGTH_SHORT).show()
            navHostController.navigate(Routes.ProfilePictureScreen)
            authViewModel.personalprofileUpdateSuccess1 = false
        }
    }

    LaunchedEffect(authViewModel.errorMessage) {
        if(authViewModel.errorMessage.isNotEmpty()){
            Toast.makeText(context , authViewModel.errorMessage , Toast.LENGTH_LONG).show()
            authViewModel.errorMessage = ""
        }
    }

    var workLink by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var achievements by remember { mutableStateOf("") }

    val ralewayFontFamily = FontFamily(
        Font(R.font.ralewaybold, FontWeight.Bold)
    )
    val ralewaymediumFontFamily = FontFamily(
        Font(R.font.ralewaymedium, FontWeight.Medium)
    )

    val interFontFamily = FontFamily(
        Font(R.font.inter18ptsemibold, FontWeight.SemiBold)
    )
    val interFontRegular = FontFamily(
        Font(R.font.inter18ptregular, FontWeight.Normal)
    )
    val interFontMedium = FontFamily(
        Font(R.font.inter18ptmedium, FontWeight.Medium)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.background))
            .padding(top = 50.dp, start = 22.dp, end = 31.dp)
    )
    {
        Column() {
            Text(
                "Personal Details",
                color = Color.Black,
                fontFamily = ralewayFontFamily,
                fontSize = 30.sp,
                modifier = Modifier.padding(top = 50.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Provide your personal details to enhance your Skill Swap experience and connect with like-minded individuals.",
                color = Color.Black,
                fontFamily = ralewaymediumFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp
            )


            Spacer(modifier = Modifier.height(40.dp))


            Text(
                text = "Work Link*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = workLink,
                onValueChange = { newURL ->
                    workLink = newURL
                },
                placeholder = {
                    Text(
                        "E.x.LinkedIn Profile: [Enter your LinkedIn profile URL] ",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal ,

                    )
                },

                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    focusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color.Black,
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    unfocusedPlaceholderColor = colorResource(id = R.color.placeholderColor)
                )


            )

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Description*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                },
                placeholder = {
                    Text(
                        "Add something about yourself... ",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },

                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    focusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color.Black,
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    unfocusedPlaceholderColor = colorResource(id = R.color.placeholderColor)
                )


            )



            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Achievements*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = achievements,
                onValueChange = {
                    achievements = it
                },
                placeholder = {
                    Text(
                        "Add your achievements... ",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },

                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    focusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color.Black,
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    unfocusedPlaceholderColor = colorResource(id = R.color.placeholderColor)
                )
            )






            Spacer(modifier = Modifier.height(25.dp))

            // --- Bottom Navigation Buttons ---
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
                            val workLinkUser  = workLink
                        val descriptionUser  = description
                        val achievementsUser = achievements

                        authViewModel.updatePersonalDetails2(workLinkUser , descriptionUser ,achievementsUser)





                    },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .height(51.dp)
                        .width(132.dp).padding(end = 3.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.buttonContainerColor)
                    )
                ) {
                    Text(text = "Next", fontSize = 16.sp, color = Color.White)
                }
            }


        }
    }
}