package com.example.favourite.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.domain.entity.Course
import com.example.ui_component.R
import com.example.ui_component.component.CardCourceUiComponent
import com.example.ui_component.component.NavigationMenuBarUiComponent
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundScreen
import com.example.uicomponent.theme.TextWhiteColor


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FavouriteUiScreen(
    itemsCourse: List<Course> = emptyList(),
    onItemSelected: (Int) -> Unit,
    selectedIndex: Int = 1,
    onFavouriteClick: (Int) -> Unit
){
    FavouriteScreen(
        itemsCourse = itemsCourse,
        onItemSelected = onItemSelected,
        onFavouriteClick = onFavouriteClick,
        selectedIndex = selectedIndex
    )
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun  FavouriteScreen(
    itemsCourse: List<Course> = emptyList(),
    onItemSelected: (Int) -> Unit,
    selectedIndex: Int = 1,
    onFavouriteClick: (Int) -> Unit
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BakgroundScreen),
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .weight(1f),
        ) {
            Text(
                text = stringResource(R.string.FavoriteButtonTextNavigationBar),
                style = AppTypography.titleLarge,
                color = TextWhiteColor,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(itemsCourse) { course ->

                    CardCourceUiComponent(
                        textTitle = course.title,
                        textDescription = course.text,
                        prise = course.price,
                        rate = course.rate,
                        startDate = course.startDate,
                        hasLike = course.hasLike,

                        onMoreClick = {
                            onItemSelected(course.id)
                        },

                        onFavouritesClick = {
                            onFavouriteClick(course.id)
                        }
                    )
                }
            }
        }

        NavigationMenuBarUiComponent(
            selectedIndex = selectedIndex,
            onItemSelected = onItemSelected,
            modifier = Modifier
        )
    }

}


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun prew(){
    FavouriteScreen(
        onItemSelected = {},
        selectedIndex = 1,
        itemsCourse = emptyList(),
        onFavouriteClick = {}

    )
}