package com.example.todoproject.ui.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoproject.EspressoIdlingResource
import com.example.todoproject.data.local.User
import com.example.todoproject.data.local.UserDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SignUpViewModel(private val userDao: UserDao) : ViewModel() {

    fun signUp(
        username: String,
        pass: String,
        onSignUpSuccess: (Int) -> Unit,
        onSignUpFailed: () -> Unit
    ) {
        // Tell Espresso the app is busy
        EspressoIdlingResource.increment()
        
        viewModelScope.launch {
            try {
                val existingUser = withContext(Dispatchers.IO) {
                    userDao.getUser(username).firstOrNull()
                }
                if (existingUser == null) {
                    val newUser = User(username = username, passwordHash = pass.hashCode().toString())
                    val newUserId = withContext(Dispatchers.IO) {
                        userDao.insert(newUser)
                        userDao.getUser(username).firstOrNull()?.id
                    }
                    if (newUserId != null) {
                        onSignUpSuccess(newUserId)
                    } else {
                        onSignUpFailed()
                    }
                } else {
                    onSignUpFailed()
                }
            } finally {
                // Tell Espresso the app is idle
                EspressoIdlingResource.decrement()
            }
        }
    }
}
