package com.example.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.auth.state.AuthUiState
import com.example.ui_component.component.button.BaseButtonUiComponent
import com.example.ui_component.component.button.ImageButtonUiComponent
import com.example.ui_component.component.button.InputTypeButton
import com.example.ui_component.component.text.EditTextComponent
import com.example.ui_component.component.text.InputFieldType
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundScreen
import com.example.uicomponent.theme.ButtonGreenColor
import com.example.uicomponent.theme.TextWhiteColor


@Composable
fun AuthorizationUiScreen(
    state: AuthUiState,
    onLoginClick: () -> Unit,
    onVkClick: () -> Unit,
    onOkClick: () -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BakgroundScreen)
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = stringResource(R.string.AuthTitleText),
            style = AppTypography.headlineMedium,
            color = TextWhiteColor,
            modifier = Modifier
                .padding(top = 100.dp, bottom = 28.dp)
        )
        Column() {
            Text(
                text = stringResource(R.string.AuthEmailBlockTitleText),
                style = AppTypography.bodyLarge,
                color = TextWhiteColor,
            )

            EditTextComponent(
                value = state.email,
                onValueChange = onEmailChange,
                type = InputFieldType.EMAIL,
            )

            Text(
                text = stringResource(R.string.AuthPasswordBlockTitleText),
                style = AppTypography.bodyLarge,
                color = TextWhiteColor,
            )

            EditTextComponent(
                value = state.password,
                onValueChange =  onPasswordChange,
                type = InputFieldType.PASSWORD,
            )
        }

        BaseButtonUiComponent(
            onClick = onLoginClick,
            text = stringResource(R.string.AuthButton),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            color = ButtonGreenColor
        )

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(color = TextWhiteColor)
                ){
                    append(stringResource(R.string.AuthGoToRegistrationStartText) + " ")
                }
                withStyle(
                    style = SpanStyle(
                        color = ButtonGreenColor
                    )
                ) {
                    append(stringResource(R.string.AuthGoToRegistrationFinishText))
                }
            },
            maxLines = 1,
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = ButtonGreenColor
                    )
                ) {
                    append(stringResource(R.string.AuthFinishText))
                }
            },
            maxLines = 1,
            modifier = Modifier
                .padding(top = 8.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Image(
            painter = painterResource(R.drawable.line),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth()
        )
        Row(
            modifier = Modifier
                .padding(top= 32.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center

        ){
            ImageButtonUiComponent(
                onClick = onVkClick,
                modifier = Modifier
                    .padding(end = 8.dp)
                    .weight(1f) ,
                state = InputTypeButton.VK
            )
            ImageButtonUiComponent(
                onClick = onOkClick,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .weight(1f),
                state = InputTypeButton.OK
            )
        }

    }
}
