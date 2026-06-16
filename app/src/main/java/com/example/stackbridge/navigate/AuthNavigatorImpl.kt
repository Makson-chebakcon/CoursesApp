package com.example.stackbridge.navigate

import androidx.fragment.app.FragmentActivity
import com.example.auth.navigate.AuthNavigator
import com.example.mainscreen.MainFragment
import com.example.stackbridge.R
import javax.inject.Inject

class AuthNavigatorImpl @Inject constructor() : AuthNavigator {

    override fun navAuthToMain(activity: FragmentActivity) {
        activity.supportFragmentManager
            .beginTransaction()
            .replace(
                R.id.fragment_container,
                MainFragment()
            )
            .commit()
    }

}