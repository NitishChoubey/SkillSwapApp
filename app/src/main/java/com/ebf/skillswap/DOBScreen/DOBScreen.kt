package com.ebf.skillswap.DOBScreen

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
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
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
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DOBScreen(modifier: Modifier , navHostController: NavHostController) {

    val authViewModel: AuthViewModel = viewModel()
    val datePickerState = rememberDatePickerState()
    val context = LocalContext.current
    //yeh success aur error ko handle krega
    LaunchedEffect(authViewModel.profileUpdateSuccess) {
        if(authViewModel.profileUpdateSuccess){
            Toast.makeText(context , "DOB Saved Successfully!" , Toast.LENGTH_SHORT).show()

            navHostController.navigate(Routes.PersonalDetailsPage1)

            authViewModel.profileUpdateSuccess  = false
        }
    }

    LaunchedEffect(authViewModel.errorMessage) {
        if(authViewModel.errorMessage.isNotEmpty()){
            Toast.makeText(context , authViewModel.errorMessage , Toast.LENGTH_LONG).show()
            authViewModel.errorMessage = ""
        }
    }

    val ralewayFontFamily = FontFamily(
        Font(R.font.ralewaybold, FontWeight.Bold)
    )

    val ralewaymediumFontFamily = FontFamily(
        Font(R.font.ralewaymedium, FontWeight.Medium)
    )






    //ye context toast dikhaane ke liye use ho rha hai yha pe


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.background))
            .padding(top = 50.dp, start = 22.dp, end = 31.dp)
    ) {
        Column() {
            Text(
                "Date of Birth",
                color = Color.Black,
                modifier = Modifier.padding(top = 50.dp),
                fontFamily = ralewayFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Enter your date of birth for better skill matching and personalized recommendations.",
                fontFamily = ralewaymediumFontFamily,
                fontSize = 15.sp,
                color = Color.Black,
            )



            Spacer(modifier = Modifier.height(40.dp))

            DatePicker(
                state = datePickerState,

                title = null, // Hiding default title
                headline = null, // Hiding default headline
                showModeToggle = false, // Hiding the mode toggle button
                modifier = Modifier.padding(5.dp).clip(shape = RoundedCornerShape(10.dp)) ,
                colors = DatePickerDefaults.colors(
                    containerColor = colorResource(id = R.color.datepickercontainer),
                    selectedDayContainerColor = Color.Black,
                    selectedDayContentColor = Color.White,
                    todayDateBorderColor = Color.Black,
                    todayContentColor = Color.Black,
                    disabledSelectedDayContentColor = Color.Black ,
                    weekdayContentColor = Color.Black ,
                    subheadContentColor = Color.Black ,
                    navigationContentColor = Color.Black ,
                    yearContentColor = Color.Black ,
                    dayContentColor = Color.Black ,
                    currentYearContentColor = Color.Red,

                )
            )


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
                        val selectedDate = datePickerState.selectedDateMillis  //providing the selected date

                        if(selectedDate != null ){
                            // Date ko readable format mein convert karna
                            val formatter = SimpleDateFormat("yyyy-MM-dd" , Locale.getDefault())
                            val dateString = formatter.format(Date(selectedDate))

                            //Toast dikhaega
                            authViewModel.updateUserProfile(dateString)
                            Toast.makeText(context , "Selected Date: $dateString"  , Toast.LENGTH_LONG).show()
                        }else{
                            Toast.makeText(context , "Please select a date" , Toast.LENGTH_LONG).show()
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
                    Text(text = "Next", fontSize = 16.sp , color = Color.White)
                }
            }
        }
    }
}





