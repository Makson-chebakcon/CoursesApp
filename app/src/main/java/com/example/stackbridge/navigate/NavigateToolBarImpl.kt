package com.example.stackbridge.navigate

import androidx.fragment.app.FragmentActivity
import com.example.favourite.FavouriteFragment
import com.example.favourite.navigate.FavouriteNavigateToolBar
import com.example.mainscreen.MainFragment
import com.example.mainscreen.navigate.MainNavigateToolBar
import com.example.profile.ProfileFragment
import com.example.profile.navigate.ProfileNavigateToolBar
import com.example.stackbridge.R
import javax.inject.Inject

class NavigateToolBarImpl@Inject constructor(): MainNavigateToolBar,
    FavouriteNavigateToolBar,
    ProfileNavigateToolBar {

    override fun navToolBar(
        activity: FragmentActivity,
        selectItem: Int
    ) {
        if (selectItem == 0){
            activity.supportFragmentManager
                .beginTransaction()
                .replace(
                    R.id.fragment_container,
                    MainFragment()
                )
                .commit()
        }
        if (selectItem == 1){
            activity.supportFragmentManager
                .beginTransaction()
                .replace(
                    R.id.fragment_container,
                    FavouriteFragment()
                )
                .commit()
        }
        if (selectItem == 2){
            activity.supportFragmentManager
                .beginTransaction()
                .replace(
                    R.id.fragment_container,
                    ProfileFragment()
                )
                .commit()
        }


    }
}