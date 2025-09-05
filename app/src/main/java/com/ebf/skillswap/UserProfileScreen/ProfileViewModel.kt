package com.ebf.skillswap.UserProfileScreen

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.ebf.skillswap.backend.ProfileResponse
import com.ebf.skillswap.backend.RetrofitClient
import com.ebf.skillswap.backend.TokenManager

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    var userProfile by mutableStateOf<ProfileResponse?>(null)
    var errorMessage by mutableStateOf("")

    fun fetchUserProfile(){
        val token = TokenManager.getAccessToken(getApplication())
        if(token == null){
            errorMessage = "User is not logged in"
            return
        }
        val authHeader = "Bearer $token"

        RetrofitClient.apiService.getProfileData(authHeader).enqueue(object :
            Callback<ProfileResponse> {
            override fun onResponse(call: Call<ProfileResponse>, response: Response<ProfileResponse>){
                if(response.isSuccessful){
                    Log.d("ProfileViewModel", "Image URL from server: ${response.body()?.profilePictureUrl}")
                    userProfile = response.body()
                }else{
                    errorMessage = "Failed to load profile: ${response.code()}"

                }
            }

            override fun onFailure(call: Call<ProfileResponse>, t: Throwable){
                errorMessage = "Error: ${t.message}"
            }
            })
    }
}