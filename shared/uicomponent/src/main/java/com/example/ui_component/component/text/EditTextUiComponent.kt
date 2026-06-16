package com.example.ui_component.component.text

import android.util.Patterns
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_component.R
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundEditTextGrayColor
import com.example.uicomponent.theme.TextWhiteColor


@Composable
fun EditTextComponent(
    value: String,
    onValueChange: (String) -> Unit,
    type: InputFieldType = InputFieldType.TEXT,
    modifier: Modifier = Modifier,
    onValidationChanged: (Boolean) -> Unit = {},
    externalError: String? = null
) {

    var passwordVisible by remember { mutableStateOf(false) }
    var isTouched by remember { mutableStateOf(false) }
    var isFocused by remember { mutableStateOf(false) }

    val label = when(type){
        InputFieldType.EMAIL -> stringResource(id =R.string.EditTextEmailLable)
        InputFieldType.PASSWORD -> stringResource(id =R.string.EditTextEmailPassword)
        InputFieldType.TEXT -> ""
    }

    val keyboardOptions = when (type) {
        InputFieldType.EMAIL -> KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        )
        InputFieldType.PASSWORD -> KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done
        )
        else -> KeyboardOptions.Default
    }

    val visualTransformation =
        if (type == InputFieldType.PASSWORD && !passwordVisible)
            PasswordVisualTransformation()
        else
            VisualTransformation.None


    val validationError = when (type) {

        InputFieldType.EMAIL -> {
            if (value.isNotEmpty() && value.toString()!="" &&
                !Patterns.EMAIL_ADDRESS.matcher(value).matches()
            ) {
                "Некорректный email"
            } else null
        }

        InputFieldType.PASSWORD -> {
            if (value.isNotEmpty() && value.length < 6) {
                "Минимум 6 символов"
            } else null
        }

        else -> null
    }

    val isValid = validationError == null

    LaunchedEffect(value, isValid) {
        onValidationChanged(isValid)
    }
    //todo пока решил выпилить, по врестке их вообще нет
    val showError = false

    val finalError =
        externalError ?: if (showError) validationError else null

    OutlinedTextField(
        value = value,

        onValueChange = {

            val filtered =
                if (type == InputFieldType.EMAIL)
                    it.replace(" ", "").lowercase()
                else
                    it

            onValueChange(filtered)
        },

        label = {
            Text(
                text =  label,
                color = TextWhiteColor.copy(alpha = 0.5f)
            )
        },

        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged {
                if (it.isFocused) {
                    isTouched = true
                }
                isFocused = it.isFocused
            },

        shape = RoundedCornerShape(30.dp),

        textStyle = AppTypography.labelLarge,

        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,

        isError = finalError != null,

        supportingText = {
            if (finalError != null) {
                Text(finalError)
            }
        },

        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = TextWhiteColor,
            unfocusedTextColor = TextWhiteColor,

            focusedLabelColor = TextWhiteColor,
            unfocusedLabelColor = TextWhiteColor.copy(alpha = 0.5f),

            focusedContainerColor = BakgroundEditTextGrayColor,
            unfocusedContainerColor = BakgroundEditTextGrayColor,

            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,

            cursorColor = TextWhiteColor
        )
    )
}

@Preview
@Composable
fun previewEditText(){

    var text by remember { mutableStateOf("") }

    EditTextComponent(
        value = "",
        onValueChange = {},
        type = InputFieldType.PASSWORD
    )
}