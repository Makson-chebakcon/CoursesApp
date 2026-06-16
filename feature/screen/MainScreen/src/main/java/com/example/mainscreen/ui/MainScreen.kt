package com.example.mainscreen.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.domain.entity.Course
import com.example.ui_component.component.CardCourceUiComponent
import com.example.ui_component.component.NavigationMenuBarUiComponent
import com.example.ui_component.component.SearchCoursesUiComponent
import com.example.uicomponent.theme.BakgroundScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainUiScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    onClickFilter: () -> Unit,
    onItemSelected: (Int) -> Unit,
    selectedIndex: Int = 0,
    itemsCourse: List<Course> = emptyList(),
    onFavouriteClick: (Int) -> Unit
    ){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BakgroundScreen),
    ) {
        Column(
            modifier = Modifier
                .padding(top = 16.dp)
                .padding(horizontal = 16.dp)
                .weight(1f)
        ) {
            SearchCoursesUiComponent(
                query = query,
                onQueryChange = onQueryChange,
                onClickFilter = onClickFilter
            )

            LazyColumn(
                modifier = Modifier.padding(top = 16.dp),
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

