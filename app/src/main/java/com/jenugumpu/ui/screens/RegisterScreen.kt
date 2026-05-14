package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jenugumpu.ui.components.HoneyButton
import com.jenugumpu.ui.components.HoneyTextField
import com.jenugumpu.ui.theme.EarthBrown
import com.jenugumpu.ui.theme.HoneyAmber
import com.jenugumpu.ui.theme.HoneyDark
import com.jenugumpu.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf<String?>(null) }

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) onRegisterSuccess()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF8E1), Color(0xFFFFF3CD))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            Text(text = "🌿", fontSize = 60.sp)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Join Jenu Gumpu",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = HoneyDark
            )
            Text(
                text = "Create your account",
                fontSize = 14.sp,
                color = EarthBrown
            )

            Spacer(modifier = Modifier.height(32.dp))

            HoneyTextField(value = email, onValueChange = { email = it }, label = "Email")
            Spacer(modifier = Modifier.height(16.dp))
            HoneyTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                isPassword = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            HoneyTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = "Confirm Password",
                isPassword = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            val error = localError ?: uiState.errorMessage
            if (error != null) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (uiState.isLoading) {
                CircularProgressIndicator(color = HoneyAmber)
            } else {
                HoneyButton(
                    text = "Create Account",
                    onClick = {
                        if (password != confirmPassword) {
                            localError = "Passwords do not match"
                        } else if (email.isBlank() || password.isBlank()) {
                            localError = "Please fill all fields"
                        } else {
                            localError = null
                            viewModel.register(email, password)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = onNavigateToLogin) {
                Text(
                    text = "Already have an account? Login",
                    color = HoneyDark,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
