package com.ebf.skillswap.backend

import com.google.gson.annotations.SerializedName

data class ProfileResponse(

    @SerializedName("first_name")
    val firstName: String? ,

    @SerializedName("last_name")
    val lastName :String? ,

    @SerializedName("profile_picture_url")
    val profilePictureUrl : String?


)
