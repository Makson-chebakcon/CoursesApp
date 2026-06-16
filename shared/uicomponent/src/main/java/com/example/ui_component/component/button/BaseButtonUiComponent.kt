package com.example.ui_component.component.button

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.ButtonGreenColor
import com.example.uicomponent.theme.TextWhiteColor


@Composable
fun BaseButtonUiComponent(
    onClick: () -> Unit,
    text: String,
    color: Color = ButtonGreenColor,
    modifier: Modifier = Modifier
){
    ButtonUi(
        onClick = onClick,
        text = text,
        color = color,
        modifier = modifier
    )

}


@Composable
private fun ButtonUi(
    onClick: () -> Unit = {},
    text: String,
    color: Color = ButtonGreenColor,
    modifier: Modifier
){
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(100.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = TextWhiteColor,
        )
    ) {
        Text(
            text = text,
            style = AppTypography.labelLarge,
            modifier = Modifier.padding(10.dp)
        )
    }
}

@Preview
@Composable
fun prew(){
    BaseButtonUiComponent(
        onClick = {},
        "Hello",
        color = ButtonGreenColor,
    )
}

