package com.ebf.skillswap.backend

import java.net.URL

// Yeh data class DOB ko JSON format mein bhejne ke liye hai.
data class ProfileUpdateRequest (
    val dob : String  ,

    )

data class ProfileUpdatePersonalDetails1(
    val occupation : String ,
    val skill : String ,
    val experience : Int ,
    val location : String ,
)

data class ProfileUpdatePersonalDetails2(
    val workLink : String ,
    val description : String ,
    val achievements : String ,
)

data class GoogleLoginRequest(
    val id_token: String ,
)