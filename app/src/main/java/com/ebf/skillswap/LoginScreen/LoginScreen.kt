package com.ebf.skillswap.LoginScreen

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ebf.skillswap.R
import com.ebf.skillswap.backend.LoginRequest
import com.ebf.skillswap.navigation.Routes
import com.ebf.skillswap.viewmodel.AuthViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.Api
import com.google.android.gms.common.api.ApiException


@Composable

fun LoginScreen(
    modifier: Modifier,
    navHostController: NavHostController,
    authViewModel: AuthViewModel = viewModel()
) {

    val context = LocalContext.current


    //Configuring the google sign in client
    val gso = remember {
        GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(context.getString(R.string.web_client_id)).requestEmail().build()

    }

    val googleSignInClient = remember { GoogleSignIn.getClient(context , gso) }

    // Activity Launcher -- ye launch krega
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)!!
            val idToken = account.idToken!!

            //ViewModel ko call karein
            authViewModel.loginWithGoogle(idToken)
        } catch(e : ApiException){
            //Handle Error
        }
    }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }

    val loginSuccess = authViewModel.loginSuccess
    val errorMessage = authViewModel.errorMessage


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
            .padding(top = 50.dp, start = 16.dp, end = 31.dp)
    ) {
        Column() {

            val shadow = Shadow(
                color = Color.Black,
                offset = Offset(3f, 3f),
                blurRadius = 2f
            )
            IconButton(
                onClick = {},
                colors = IconButtonDefaults.iconButtonColors(containerColor = colorResource(id = R.color.background)),
                modifier = Modifier.padding(start = 2.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.mdilightarroweftcircle),
                    contentDescription = null,
                    tint = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.padding(start = 4.dp)) {
                Text(
                    text = "Hi ,Welcome Back!",
                    color = Color.Black,
                    modifier = Modifier.padding(start = 4.dp),
                    fontSize = 30.sp,
                    fontFamily = ralewayFontFamily,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(4.dp))

                Image(
                    painter = painterResource(id = R.drawable.notowavinghand),
                    contentDescription = null,
                    modifier = Modifier.size(30.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Hello again , You have been missed!",
                color = Color.Black,
                fontFamily = ralewaymediumFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                modifier = Modifier.padding(start = 8.dp)
            )

            Spacer(modifier = Modifier.height(80.dp))

            Text(
                text = "Email",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(8.dp),
                fontSize = 17.sp
            )
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                },
                placeholder = {
                    Text(
                        "Email, phone & username",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color.Black,
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    unfocusedPlaceholderColor = colorResource(id = R.color.placeholderColor)
                )


            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Password",
                color = Color.Black,
                fontFamily = interFontFamily,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(8.dp),
                fontSize = 17.sp
            )

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                },
                placeholder = {
                    Text(
                        "Password",
                        fontFamily = interFontRegular,
                        fontWeight = FontWeight.Normal
                    )
                },


                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color.Black,
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    unfocusedPlaceholderColor = colorResource(id = R.color.placeholderColor)
                )
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,

                ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    colors = CheckboxDefaults.colors(uncheckedColor = colorResource(id = R.color.checkboxcolor))
                )
                Text(
                    "Remember Password",
                    color = colorResource(id = R.color.rempass),
                    fontFamily = interFontRegular,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.width(70.dp))

                Text(
                    "Forgot Password?",
                    color = colorResource(id = R.color.forgotpass),
                    fontFamily = interFontMedium,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    authViewModel.loginUser(email, password)
                },
                colors = ButtonDefaults.textButtonColors(containerColor = colorResource(id = R.color.buttonContainerColor)),
                modifier = Modifier
                    .fillMaxWidth()
                    .size(51.dp)
                    .padding(start = 8.dp, end = 7.dp),
                shape = CutCornerShape(percent = 10)
            ) {
                Text("LOGIN", color = Color.White, fontSize = 20.sp)
            }

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    modifier = Modifier.padding(8.dp)
                )
            }

            LaunchedEffect(loginSuccess) {
                if (loginSuccess) {
                    Toast.makeText(context, "Login successful!", Toast.LENGTH_SHORT).show()
                    navHostController.navigate(Routes.DOBScreen) {
                        popUpTo<Routes.LoginScreen> { inclusive = true }
                    }

                }
            }


            Spacer(modifier = Modifier.height(30.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                Divider(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp),
                    color = colorResource(id = R.color.divider)
                )
                Text(
                    text = "or",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    fontFamily = interFontMedium
                )
                Divider(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp),
                    color = colorResource(id = R.color.divider)
                )


            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.padding(start = 108.dp)) {
                IconButton(onClick = {
                    //sign-in process shuru karein
                    googleSignInClient.signOut().addOnCompleteListener {
                        val signInIntent = googleSignInClient.signInIntent
                        launcher.launch(signInIntent)
                    }
                }) {
                    Image(
                        painter = painterResource(R.drawable.devicongoogle),
                        contentDescription = null,
                        modifier = Modifier.size(height = 25.dp, width = 25.dp),

                        )


                }
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.logosfacebook),
                        contentDescription = null,
                        modifier = Modifier.size(height = 25.dp, width = 25.dp),

                        )


                }
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.icbaselineapple),
                        contentDescription = null,
                        modifier = Modifier.size(height = 35.dp, width = 35.dp),

                        )


                }


            }
        }
    }
}



