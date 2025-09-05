package com.ebf.skillswap.SplashScreen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ebf.skillswap.backend.TokenManager
import com.ebf.skillswap.navigation.Routes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel(application: Application) : AndroidViewModel(application) {

    //yeh state batayega ki kahan navigate krna hai
    private val _startDestination  = MutableStateFlow<Routes?>(null)
    val startDestination = _startDestination.asStateFlow()

    init{
        checkAuthToken()
    }

    private fun checkAuthToken(){
        viewModelScope.launch{
            //Token Manager se check kro ki token hai yaa nhi
            val token = TokenManager.getAccessToken(getApplication())

            if(token.isNullOrBlank()){
                //Agr token nhi hai , toh Join Screen pe jaao
                _startDestination.value = Routes.JoinScreen
            }else{
                //Agr token hai , toh Main Screen pe jaao
                _startDestination.value = Routes.MainScreen
            }
        }
    }
}