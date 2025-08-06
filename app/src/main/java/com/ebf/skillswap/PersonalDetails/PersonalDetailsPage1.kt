package com.ebf.skillswap.PersonalDetails

import android.icu.text.SimpleDateFormat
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ebf.skillswap.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ebf.skillswap.navigation.Routes
import com.ebf.skillswap.viewmodel.AuthViewModel
import java.util.Date
import java.util.Locale

@Composable
fun PersonalDetailsPage1(modifier: Modifier , navHostController: NavHostController) {


    val authViewModel: AuthViewModel = viewModel()

    val context = LocalContext.current

    LaunchedEffect(authViewModel.personalprofileUpdateSuccess) {
        if (authViewModel.personalprofileUpdateSuccess) {
            Toast.makeText(context, "Details saved successfully", Toast.LENGTH_SHORT).show()
            navHostController.navigate(Routes.PersonalDetailsPage2)
            authViewModel.personalprofileUpdateSuccess = false
        }
    }

    LaunchedEffect(authViewModel.errorMessage) {
        if(authViewModel.errorMessage.isNotEmpty()){
            Toast.makeText(context , authViewModel.errorMessage , Toast.LENGTH_LONG).show()
            authViewModel.errorMessage = ""
        }
    }

    var occupation by remember { mutableStateOf("") }
    var skillOwned by remember { mutableStateOf("") }
    var experienceYears by remember { mutableIntStateOf(0) }
    var location by remember { mutableStateOf("") }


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
                color = Color.Black ,
                fontFamily = ralewaymediumFontFamily ,
                fontWeight = FontWeight.Medium,
                fontSize  = 13.sp
            )


            Spacer(modifier = Modifier.height(40.dp))


            Text(
                text = "Occupation*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = occupation ,
                onValueChange = {
                    occupation = it
                },
                placeholder = {
                    Text(
                        "Enter your occupation",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },

                modifier = Modifier
                    .fillMaxWidth()
                    ,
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
                text = "Skill Owned*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = skillOwned ,
                onValueChange = {
                    skillOwned = it
                },
                placeholder = {
                    Text(
                        "Web developer , Fitness Coach ,etc ",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },

                modifier = Modifier
                    .fillMaxWidth()
                ,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    focusedContainerColor = colorResource(id = R.color.datepickercontainer) ,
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
                text = "Experience*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(53.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = colorResource(id = R.color.datepickercontainer))
                            .padding(horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween ,

                    ){
                        IconButton(
                            onClick = {
                                if (experienceYears > 0) {
                                    experienceYears--
                                }
                            },
                            // Disable the button if the value is 0
                            enabled = experienceYears > 0
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.decrementbutton),
                                contentDescription = "Decrease Experience",

                                tint = if (experienceYears > 0) Color.Black else Color.Gray.copy(alpha = 0.5f)
                            )

                        }

                        Text(
                            text = "$experienceYears",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        IconButton(onClick = { experienceYears++ }) {
                            Icon(
                                painter = painterResource(id = R.drawable.incrementbutton),
                                contentDescription = "Increase Experience",
                                tint = Color.Black ,
                            )
                        }

                    }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Location*",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,

                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = location,
                onValueChange = {
                    location = it
                },
                placeholder = {
                    Text(
                        "",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },

                modifier = Modifier
                    .fillMaxWidth()
                ,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = colorResource(id = R.color.datepickercontainer),
                    focusedContainerColor = colorResource(id = R.color.datepickercontainer) ,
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

                        val occupationEntered  =  occupation
                        val skillEntered = skillOwned
                        val experienceUser = experienceYears
                        val locationUser = location

                        authViewModel.updatePersonalDetails(occupationEntered , skillEntered , experienceUser , locationUser)


                    },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .height(51.dp)
                        .width(132.dp).padding(end = 3.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.buttonContainerColor)
                    )
                ) {
                    Text(text = "Next", fontSize = 16.sp , color = Color.White)
                }
            }


        }
    }
}