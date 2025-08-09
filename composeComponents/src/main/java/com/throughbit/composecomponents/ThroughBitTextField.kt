package com.throughbit.composecomponents

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.VisualTransformation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ThroughBitTextField(
    backgroundColor: Color,
    borderRadius: Dp = 0.dp,
    placeholderText: String = " ",
    placeholderColor: Color = Color.Gray,
    textColor: Color = Color.Black,
    textStyle: TextStyle = TextStyle.Default,
    characterChangedCallback: ((String) -> Unit)? = null,
    returnKeyPressedCallback: (() -> Unit)? = null,
    enable: Boolean = true,
    accessoryIcon: Painter? = null,
    accessoryIconColor: Color = Color.Black,
    accessoryIconSize: Dp = 0.dp,
    didTapAccessoryIcon: (() -> Unit)? = null,
    errorState: DQITextFieldErrorState = DQITextFieldErrorState(),
    initialValue: String = "",
    visualTransformation: VisualTransformation,
    borderColor: Color = Color.Transparent,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    focusRequester: FocusRequester = FocusRequester()
) {
    var textState by remember { mutableStateOf(initialValue) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(color = backgroundColor, shape = RoundedCornerShape(borderRadius))
                .border(1.dp, color = if (errorState.isError) Color.Red else borderColor, shape = RoundedCornerShape(borderRadius))
                .padding(horizontal = 16.dp)
        ) {
            BasicTextField(
                value = textState,
                onValueChange = {
                    textState = it
                    characterChangedCallback?.invoke(it)
                },
                enabled = enable,
                textStyle = textStyle.copy(color = textColor),
                keyboardOptions = keyboardOptions,
                keyboardActions = KeyboardActions(
                    onDone = { returnKeyPressedCallback?.invoke() }
                ),
                visualTransformation = visualTransformation,
                maxLines = 1,
                modifier = Modifier.focusRequester(focusRequester),
                decorationBox = { innerTextField ->
                    Box(modifier = Modifier.fillMaxSize()
                        .padding(vertical = 12.dp)
                    ) {
                        if (textState.isEmpty()) {
                            Text(
                                text = placeholderText,
                                style = textStyle.copy(color = placeholderColor, fontSize = 12.sp),
                                modifier = Modifier.align(Alignment.CenterStart)
                            )
                        }
                        innerTextField()

                        accessoryIcon?.let {
                            Icon(
                                painter = it,
                                contentDescription = "Accessory Icon",
                                tint = accessoryIconColor,
                                modifier = Modifier
                                    .size(accessoryIconSize)
                                    .align(Alignment.CenterEnd)
                                    .clickable { didTapAccessoryIcon?.invoke() }
                                    .padding(end = 8.dp)
                            )
                        }
                    }
                }

            )
        }

        if (errorState.isError) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = errorState.errorMessage,
                color = errorState.errorColor,
                style = MaterialTheme.typography.titleSmall,
            )
        }

    }
}


data class DQITextFieldErrorState(
    val isError: Boolean = false,
    val errorMessage: String = "",
    val errorColor: Color = Color.Red
)