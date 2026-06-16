package com.example.profile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_component.R
import com.example.ui_component.component.NavigationMenuBarUiComponent
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundScreen
import com.example.uicomponent.theme.TextWhiteColor

@Composable
fun ProfileUiScreen(
    onItemSelected: (Int) -> Unit,
    selectedIndex: Int = 1,
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BakgroundScreen),
    ){
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .weight(1f),
        ) {
            Text(
                text = stringResource(R.string.ProfileButtonTextNavigationBar),
                style = AppTypography.titleLarge,
                color = TextWhiteColor,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }
        NavigationMenuBarUiComponent(
            selectedIndex = selectedIndex,
            onItemSelected = onItemSelected,
            modifier = Modifier
        )
    }


}

@Preview
@Composable
fun prewProf(){
    ProfileUiScreen(
        onItemSelected = {},
        selectedIndex = 2,
    )
}
