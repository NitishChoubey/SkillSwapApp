package com.ebf.skillswap.viewmodel

import android.app.Application
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import com.ebf.skillswap.backend.AuthResponse
import com.ebf.skillswap.backend.GoogleLoginRequest
import com.ebf.skillswap.backend.LoginRequest
import com.ebf.skillswap.backend.ProfileUpdatePersonalDetails1
import com.ebf.skillswap.backend.ProfileUpdatePersonalDetails2
import com.ebf.skillswap.backend.ProfileUpdateRequest
import com.ebf.skillswap.backend.RegisterRequest
import com.ebf.skillswap.backend.RetrofitClient
import com.ebf.skillswap.backend.TokenManager
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.Callback
import java.net.URL

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    var registrationSuccess by mutableStateOf(false)
    var loginSuccess by mutableStateOf(false)
    var errorMessage by mutableStateOf("")

    var accessToken by mutableStateOf("")
    var refreshToken by mutableStateOf("")

    var profileUpdateSuccess by mutableStateOf(false)

    var personalprofileUpdateSuccess by mutableStateOf(false)
    var personalprofileUpdateSuccess1 by mutableStateOf(false)

    var imageUploadSuccess by mutableStateOf(false)

    fun registerUser(
        firstName: String,
        lastName: String,
        phone: String,
        email: String,
        password: String
    ) {
        val request = RegisterRequest(firstName, lastName, phone, email, password)

        RetrofitClient.apiService.registerUser(request).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    registrationSuccess = true
                } else {
                    errorMessage = "Registration failed: ${response.code()}"
                }

            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                errorMessage = "Error: ${t.message}"
            }

        })
    }

    fun loginUser(email: String, password: String) {
        val request = LoginRequest(email, password)

        RetrofitClient.apiService.loginUser(request).enqueue(object : Callback<AuthResponse> {
            override fun onResponse(call: Call<AuthResponse>, response: Response<AuthResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val authResponse = response.body()!!
                    loginSuccess = true

                    TokenManager.saveTokens(
                        context = getApplication(), //pass the context
                        accessToken = authResponse.access,
                        refreshToken = authResponse.refresh
                    )
                } else {
                    errorMessage = "Login failed: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
                errorMessage = "Error: ${t.message}"
            }
        })
    }

    fun loginWithGoogle(idToken: String){
        val request = GoogleLoginRequest(id_token = idToken)

        RetrofitClient.apiService.loginWithGoogle(request).enqueue(object : Callback<AuthResponse>{
            override fun onResponse(call: Call<AuthResponse> , response: Response<AuthResponse>){
                if(response.isSuccessful && response.body() != null){
                    val authResponse = response.body()!!
                    loginSuccess = true

                    //using token manager to save the token

                    TokenManager.saveTokens(
                        context = getApplication()  ,
                        accessToken = authResponse.access ,
                        refreshToken = authResponse.refresh

                    )
                }else{
                    errorMessage = "Google Login Failed : ${response.code()}"
                }
            }

            override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
                errorMessage = "Error : ${t.message}"
            }
        })
    }

    fun updateUserProfile(dob: String) {
        //checking user looged-in hai ki nhi
        val accessToken = TokenManager.getAccessToken(getApplication())
        if (accessToken == null) {
            errorMessage = "User not logged in. Cannot update profile."
            return
        }

        val request = ProfileUpdateRequest(dob)
        // Token ke saath "Bearer " prefix lagana zaroori hai
        val authHeader = "Bearer $accessToken"

        RetrofitClient.apiService.updateProfile(authHeader, request)
            .enqueue(object : Callback<Void> {
                override fun onResponse(call: Call<Void>, response: Response<Void>) {
                    if (response.isSuccessful) {
                        profileUpdateSuccess = true
                    } else {
                        errorMessage = "Profile update failed: ${response.code()}"
                        profileUpdateSuccess = false
                    }
                }

                override fun onFailure(call: Call<Void>, t: Throwable) {
                    errorMessage = "Error: ${t.message}"
                    profileUpdateSuccess = false
                }
            })
    }

    fun updatePersonalDetails(
        occupation: String,
        skill: String,
        experience: Int,
        location: String
    ) {
        //checking user logged-in or not
        val accessToken = TokenManager.getAccessToken(getApplication())
        if (accessToken == null) {
            errorMessage = "User is not logged-in. Cannot Update Profile."
            return
        }

        val request = ProfileUpdatePersonalDetails1(occupation, skill, experience, location)
        val authHeader = "Bearer $accessToken"

        RetrofitClient.apiService.updatePersonalDetails(authHeader, request)
            .enqueue(object : Callback<Void> {
                override fun onResponse(call: Call<Void>, response: Response<Void>) {
                    if (response.isSuccessful) {
                        personalprofileUpdateSuccess = true
                    } else {
                        errorMessage = "Personal Profile update failed: ${response.code()}"
                        personalprofileUpdateSuccess = false
                    }
                }

                override fun onFailure(call: Call<Void>, t: Throwable) {
                    errorMessage = "Error: ${t.message}"
                    personalprofileUpdateSuccess = false
                }
            })

    }

    fun updatePersonalDetails2(workLink : String, description : String , achievements : String){
        val accessToken =  TokenManager.getAccessToken(getApplication())
        if(accessToken == null){
            errorMessage = "User is not logged-in. Cannot Update Profile."
            return
        }
        val request = ProfileUpdatePersonalDetails2(workLink , description , achievements)
        val authHeader = "Bearer $accessToken"

        RetrofitClient.apiService.updatePersonalDetails2(authHeader , request).enqueue(object : Callback<Void>{
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if(response.isSuccessful){
                    personalprofileUpdateSuccess1 = true
                }else{
                    errorMessage = "Personal Profile update failed: ${response.code()}"
                    personalprofileUpdateSuccess1 = false

                }

            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                errorMessage = "Error: ${t.message}"
                personalprofileUpdateSuccess1 = false
            }
        })
    }

    fun uploadProfileImage(imageUri : Uri){
        val accessToken = TokenManager.getAccessToken(getApplication())
        if(accessToken == null){
            errorMessage = "User not logged in. Cannot upload image. "
            return
        }

        //Uri ko file ke bytes mein convert krega
        val context = getApplication<Application>().applicationContext
        val inputStream = context.contentResolver.openInputStream(imageUri)
        val fileBytes = inputStream?.readBytes()
        inputStream?.close()

        if(fileBytes == null){
            errorMessage = "Could not read image file."
            return
        }

        //Bytes se RequestBody bana rhe h
        val requestFile = fileBytes.toRequestBody("image/*".toMediaTypeOrNull())

        //RequestBody se MultipartBody.part bana rhe hai
        val imagePart = MultipartBody.Part.createFormData("profile_picture" , "profile_pic.jpg" , requestFile)
        val authHeader = "Bearer $accessToken"

        //API function call

        RetrofitClient.apiService.updateProfilePicture(authHeader , imagePart).enqueue(object: Callback<Void>{
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if(response.isSuccessful){
                    imageUploadSuccess = true
                }else{
                    errorMessage = "Image upload failed: ${response.code()}"
                    imageUploadSuccess = false
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                errorMessage = "Error: ${t.message}"
                imageUploadSuccess = false
            }
        })

    }
}