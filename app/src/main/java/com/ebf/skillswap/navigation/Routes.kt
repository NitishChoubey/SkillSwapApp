package com.ebf.skillswap.navigation

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    data object SplashScreen : Routes()

    @Serializable
    data object JoinScreen : Routes()

    @Serializable
    data object CreateAccountScreen : Routes()

    @Serializable
    data object LoginScreen: Routes()

    @Serializable
    data object MainScreen: Routes()

    @Serializable
    data object DOBScreen  : Routes()

    @Serializable
    data object PersonalDetailsPage1 : Routes()

    @Serializable
    data object PersonalDetailsPage2 : Routes()

    @Serializable
    data object ProfilePictureScreen : Routes()

    @Serializable
    data object SearchScreen : Routes()

    @Serializable
    data object SkillMatchScreen : Routes()

    @Serializable
    data object ChatScreen : Routes()

    @Serializable
    data object UserProfileScreen : Routes()




}