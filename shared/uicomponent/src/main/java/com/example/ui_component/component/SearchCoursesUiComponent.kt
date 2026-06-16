package com.example.ui_component.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_component.R
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundEditTextGrayColor
import com.example.uicomponent.theme.ButtonGreenColor
import com.example.uicomponent.theme.TextWhiteColor

@Composable
fun SearchCoursesUiComponent(
    query: String,
    onQueryChange: (String) -> Unit,
    onClickFilter: () -> Unit
){
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = query,
                onValueChange = onQueryChange,
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.search_icon),
                        contentDescription = null
                    )
                },
                placeholder = {
                    Text(
                        text = stringResource(R.string.SearchTextLable),
                        style = AppTypography.bodyMedium
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(28.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = BakgroundEditTextGrayColor,
                    unfocusedContainerColor = BakgroundEditTextGrayColor,
                    focusedTextColor = TextWhiteColor,
                    unfocusedTextColor = TextWhiteColor,
                    focusedPlaceholderColor = TextWhiteColor.copy(alpha = 0.5f),
                    unfocusedPlaceholderColor = TextWhiteColor.copy(alpha = 0.5f),
                    focusedLeadingIconColor = TextWhiteColor,
                    unfocusedLeadingIconColor = TextWhiteColor,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                ),
                modifier = Modifier
                    .weight(1f)
            )

            IconButton(
                onClick = onClickFilter,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .size(56.dp)
                    .clip(CircleShape),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = BakgroundEditTextGrayColor,
                    contentColor = TextWhiteColor
                )
            ) {
                Icon(
                    painter = painterResource(R.drawable.filter_ic),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Row(
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End

        ) {
            Text(
                text = stringResource(R.string.SearchFilterTextStatus),
                style = AppTypography.labelLarge,
                color = ButtonGreenColor
            )
            Icon(
                painter = painterResource(R.drawable.filter_status_ic),
                contentDescription = null,
                modifier = Modifier
                    .padding(start = 4.dp),
                tint = ButtonGreenColor,
            )

        }
    }
}

@Preview
@Composable
fun pewSearch(){
    var query by remember { mutableStateOf("") }

    SearchCoursesUiComponent(
        query = query,
        onQueryChange = {query = it},
        onClickFilter = {}
    )
}