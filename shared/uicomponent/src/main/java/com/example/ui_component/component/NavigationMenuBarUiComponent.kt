package com.example.ui_component.component

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.ui_component.R
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundEditTextGrayColor
import com.example.uicomponent.theme.ButtonGrayColor
import com.example.uicomponent.theme.ButtonGreenColor
import com.example.uicomponent.theme.TextWhiteColor

@Composable
fun NavigationMenuBarUiComponent(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier
) {
    NavigationBar(
        containerColor = ButtonGrayColor,
        modifier = modifier
    ) {
        NavigationBarItem(
            selected = selectedIndex == 0,
            onClick = { onItemSelected(0) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ButtonGreenColor,
                unselectedIconColor = TextWhiteColor,
                selectedTextColor = ButtonGreenColor,
                unselectedTextColor = TextWhiteColor,
                indicatorColor = BakgroundEditTextGrayColor
            ),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_home_select),
                    contentDescription = null
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.MainButtonTextNavigationBar),
                    style = AppTypography.bodySmall
                ) }
        )

        NavigationBarItem(
            selected = selectedIndex == 1,
            onClick = { onItemSelected(1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ButtonGreenColor,
                unselectedIconColor = TextWhiteColor,
                selectedTextColor = ButtonGreenColor,
                unselectedTextColor = TextWhiteColor,
                indicatorColor = BakgroundEditTextGrayColor
            ),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_favorite),
                    contentDescription = null
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.FavoriteButtonTextNavigationBar),
                    style = AppTypography.bodySmall
                )
            }
        )

        NavigationBarItem(
            selected = selectedIndex == 2,
            onClick = { onItemSelected(2) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ButtonGreenColor,
                unselectedIconColor = TextWhiteColor,
                selectedTextColor = ButtonGreenColor,
                unselectedTextColor = TextWhiteColor,
                indicatorColor = BakgroundEditTextGrayColor
            ),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_profile),
                    contentDescription = null
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.ProfileButtonTextNavigationBar),
                    style = AppTypography.bodySmall
                )
            }
        )
    }
}

@Preview
@Composable
fun pewNavMenu(){
    var selectedIndex by remember { mutableStateOf(1) }

    NavigationMenuBarUiComponent(
        selectedIndex = selectedIndex,
        onItemSelected = { selectedIndex = it },
        modifier = Modifier
    )
}