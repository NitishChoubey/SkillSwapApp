package com.ebf.skillswap.backend

data class RegisterRequest(
    val first_name : String ,
    val last_name : String ,
    val phone : String ,
    val email : String ,
    val password : String
)

