package com.ebf.skillswap.backend

import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface APIService {

    @Headers("Content-Type: application/json")
    @POST("api/register/")
    fun registerUser(@Body registerRequest : RegisterRequest): Call<Void>

    @Headers("Content-Type: application/json")
    @POST("api/login/")
    fun loginUser(@Body loginRequest: LoginRequest): Call<AuthResponse>

    @Headers("Content-Type: application/json")
    @POST("api/google-login/")
    fun loginWithGoogle(@Body googleLoginRequest : GoogleLoginRequest) : Call<AuthResponse>

    @Headers("Content-Type: application/json")
    @POST("api/profile/update/")
    fun updateProfile(
        @Header("Authorization") token: String ,
        @Body profileUpdateRequest: ProfileUpdateRequest ,

    ) : Call<Void>

    @Headers("Content-Type: application/json")
    @POST("api/profile/update/")
    fun updatePersonalDetails(
        @Header("Authorization") token: String ,
        @Body personalDetails1: ProfileUpdatePersonalDetails1 ,
    ) : Call<Void>

    @Headers("Content-Type: application/json")
    @POST("api/profile/update/")
    fun updatePersonalDetails2(
        @Header("Authorization") token : String ,
        @Body personalDetails2 : ProfileUpdatePersonalDetails2
    ) : Call<Void>


    @Multipart
    @POST("api/profile/picture/upload/")
    fun updateProfilePicture(
            @Header("Authorization") token : String ,
            // Image ke liye @Part ka istemaal karein
            @Part profile_picture : MultipartBody.Part
    ) :Call<Void>


    @GET("api/profile/update/")
    fun getProfileData(@Header("Authorization") token : String) : Call<ProfileResponse>






    }

