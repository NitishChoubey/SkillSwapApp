package com.ebf.skillswap.CreateAccountScreen


import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ebf.skillswap.R
import com.ebf.skillswap.viewmodel.AuthViewModel
import com.ebf.skillswap.navigation.Routes

@Composable


fun CreateAccountScreen(modifier: Modifier , navHostController: NavHostController , viewModel: AuthViewModel = viewModel()) {

    val context = LocalContext.current

    val ralewayFontFamily = FontFamily(
        Font(R.font.ralewaybold, FontWeight.Bold)
    )
    val ralewaymediumFontFamily = FontFamily(
        Font(R.font.ralewaymedium, FontWeight.Medium)
    )

    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    if(viewModel.registrationSuccess){
        Toast.makeText(context , "Registered Successfully" , Toast.LENGTH_LONG).show()
        navHostController.navigate(Routes.LoginScreen)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.background))
            .padding(top = 50.dp, start = 22.dp, end = 31.dp)
    ) {
        Column() {
            Text(
                text = "Create account",
                fontFamily = ralewayFontFamily,
                color = Color.Black,
                fontSize = 30.sp,
                modifier = Modifier.padding(top = 50.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Create an account and enjoy a world of learning and connections.",
                color = Color.Black,
                fontSize = 15.sp,
                fontFamily = ralewaymediumFontFamily,
                fontWeight = FontWeight.Medium,

                )

            Spacer(modifier = Modifier.height(50.dp))

            OutlinedTextField(
                value = firstName,
                onValueChange = {
                    firstName = it
                },
                label = { Text("First Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors =OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent ,
                    focusedContainerColor = Color.Transparent ,
                    unfocusedBorderColor = Color.Gray  ,
                    focusedBorderColor = Color.Black ,
                    unfocusedLabelColor = Color.Gray ,
                    focusedLabelColor = Color.Black ,
                    focusedTextColor = Color.Black ,
                    unfocusedTextColor = Color.Black)
            )
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = lastName,
                onValueChange = {
                    lastName = it
                },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors =OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent ,
                    focusedContainerColor = Color.Transparent ,
                    unfocusedBorderColor = Color.Gray  ,
                    focusedBorderColor = Color.Black ,
                    unfocusedLabelColor = Color.Gray ,
                    focusedLabelColor = Color.Black ,
                    focusedTextColor = Color.Black ,
                    unfocusedTextColor = Color.Black)
            )
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = phone,
                onValueChange = {
                    phone = it
                },
                label = { Text("Phone") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors =OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent ,
                    focusedContainerColor = Color.Transparent ,
                    unfocusedBorderColor = Color.Gray  ,
                    focusedBorderColor = Color.Black ,
                    unfocusedLabelColor = Color.Gray ,
                    focusedLabelColor = Color.Black ,
                    focusedTextColor = Color.Black ,
                    unfocusedTextColor = Color.Black)
            )
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors =OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent ,
                    focusedContainerColor = Color.Transparent ,
                    unfocusedBorderColor = Color.Gray  ,
                    focusedBorderColor = Color.Black ,
                    unfocusedLabelColor = Color.Gray ,
                    focusedLabelColor = Color.Black ,
                    focusedTextColor = Color.Black ,
                    unfocusedTextColor = Color.Black)
            )
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors =OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent ,
                    focusedContainerColor = Color.Transparent ,
                    unfocusedBorderColor = Color.Gray  ,
                    focusedBorderColor = Color.Black ,
                    unfocusedLabelColor = Color.Gray ,
                    focusedLabelColor = Color.Black ,
                    focusedTextColor = Color.Black ,
                    unfocusedTextColor = Color.Black)
            )
            Spacer(modifier = Modifier.height(40.dp))
            Button(
                onClick = {
                    viewModel.registerUser(
                        firstName ,
                        lastName ,
                        phone ,
                        email,
                        password
                    )
                },
                colors = ButtonDefaults.textButtonColors(containerColor = colorResource(id = R.color.buttonContainerColor)),
                modifier = Modifier.fillMaxWidth().size(51.dp) ,
                shape = CutCornerShape(percent = 10)
            ) {
                Text("Create Account", color = Color.White , fontSize = 20.sp )
            }

            if(viewModel.errorMessage.isNotEmpty()){
                Text(viewModel.errorMessage , color = Color.Red)
            }

            Spacer(modifier =  Modifier.height(16.dp))
            Row(modifier = Modifier.padding(start = 60.dp)) {
                Text(text = "Already have an account?" , color = Color.Gray)
                Text(text = " Login"  , fontWeight  = FontWeight.Bold , modifier = Modifier.clickable { navHostController.navigate(Routes.LoginScreen) } , color = Color.Blue)
            }

        }
    }
}