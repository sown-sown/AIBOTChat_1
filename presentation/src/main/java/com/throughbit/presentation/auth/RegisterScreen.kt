package com.throughbit.presentation.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.throughbit.composecomponents.ThroughBitButton
import com.throughbit.composecomponents.ThroughBitTextField
import com.throughbit.presentation.R


@Composable
fun RegisterScreen(navController: NavController, viewModel: AuthViewModel = hiltViewModel()) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "App Logo",
            modifier = Modifier
                .size(100.dp)
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = "Register",
            style = MaterialTheme.typography.titleSmall.copy(
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E88E5)
            ),
            modifier = Modifier
                .padding(top = 32.dp, bottom = 24.dp)
        )

        Spacer(modifier = Modifier.height(2.dp))

        ThroughBitTextField(
            backgroundColor = Color.White,
            borderRadius = 8.dp,
            placeholderText = "Email",
            textColor = Color.Black,
            textStyle = MaterialTheme.typography.bodyMedium,
            characterChangedCallback = { email = it },
            initialValue = email,
            visualTransformation = VisualTransformation.None,
            borderColor = Color.Gray
        )

        Spacer(modifier = Modifier.height(8.dp))

        ThroughBitTextField(
            backgroundColor = Color.White,
            borderRadius = 8.dp,
            placeholderText = "Password",
            textColor = Color.Black,
            textStyle = MaterialTheme.typography.bodyMedium,
            characterChangedCallback = { password = it },
            initialValue = password,
            visualTransformation = PasswordVisualTransformation(),
            borderColor = Color.Gray
        )

        Spacer(modifier = Modifier.height(30.dp))

        ThroughBitButton(
            title = "Register",
            onClick = {
                viewModel.register(
                    email,
                    password,
                    onSuccess = { navController.navigate("chat") },
                    onFailure = { error = it }
                )
            },
            color = Color.Blue,
            textColor = Color.White
        )

        error?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(150.dp))

        TextButton(onClick = { navController.popBackStack() }) {
            Text(
                "Already have an account? Login",
                color = Color(0xFF1E88E5)
            )
        }
    }
}
