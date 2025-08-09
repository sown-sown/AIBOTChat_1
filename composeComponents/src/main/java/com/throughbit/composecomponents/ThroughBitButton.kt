package com.throughbit.composecomponents

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ThroughBitButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    title: String,
    shapeRadius: Int = 8,
    color: Color = Color.Blue,
    textColor: Color = Color.Black,
    isEnabled: Boolean = true,
    textStyle: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.titleLarge,
    contentPadding: androidx.compose.ui.unit.Dp = 16.dp,
    errorMessage: String? = null,
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(shapeRadius.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            disabledContainerColor = color.copy(alpha = 0.5f)
        ),
        enabled = isEnabled,
        contentPadding = PaddingValues(contentPadding)
    ) {
        Text(
            text = title,
            color = textColor,
            style = textStyle,
            textAlign = TextAlign.Center
        )
    }
    if (!errorMessage.isNullOrEmpty()) {
        Text(
            text = errorMessage,
            color = Color.Red,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
