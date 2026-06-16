package com.example.ui_component.component.button


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_component.R
import com.example.uicomponent.theme.ButtonGardientOkColor
import com.example.uicomponent.theme.ButtonVkColor


@Composable
fun ImageButtonUiComponent(
    onClick: () -> Unit,
    modifier: Modifier,
    state: InputTypeButton
){

    val backgroundColor = when (state) {
        is InputTypeButton.VK -> Brush.linearGradient(
            colors = listOf(
                ButtonVkColor,
                ButtonVkColor
            )
        )
        is InputTypeButton.OK -> ButtonGardientOkColor
    }

    val iconId = when(state){
        is InputTypeButton.OK -> R.drawable.ok_icon
        is InputTypeButton.VK -> R.drawable.vk_icon
    }


    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        contentPadding = PaddingValues(0.dp),
    ){
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    brush = backgroundColor,
                    shape = RoundedCornerShape(30.dp))
                .clickable { onClick() }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(iconId),
                contentDescription = null
            )
        }

    }


}

@Preview
@Composable
fun prewButton(){
    ImageButtonUiComponent(
        onClick = {},
        modifier = Modifier,
        state = InputTypeButton.VK
    )
}
