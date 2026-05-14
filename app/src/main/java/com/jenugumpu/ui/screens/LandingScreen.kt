package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hexagon
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jenugumpu.ui.components.HoneyButton
import com.jenugumpu.ui.theme.*

@Composable
fun LandingScreen(
    onGetStarted: () -> Unit,
    onLogin: () -> Unit,
    onRegister: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF8E1),
                        Color(0xFFFFF3CD),
                        Color(0xFFFFE082)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(HoneyAmber, HoneyDark)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🍯",
                    fontSize = 56.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "ಜೇನು ಗುಂಪು",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = HoneyDark,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Jenu Gumpu",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = HoneyGold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Honey Producers' Collective",
                fontSize = 15.sp,
                color = EarthBrown,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Empowering tribal honey hunters with knowledge, technology and fair pricing.",
                fontSize = 13.sp,
                color = Color(0xFF795548),
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Decorative honeycomb row
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(5) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(HoneyAmber.copy(alpha = 0.4f + it * 0.15f))
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            HoneyButton(
                text = "🚀  Get Started",
                onClick = onGetStarted
            )

            Spacer(modifier = Modifier.height(12.dp))

            HoneyButton(
                text = "Login",
                onClick = onLogin,
                isSecondary = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            HoneyButton(
                text = "Register",
                onClick = onRegister,
                isSecondary = true
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "🌿 Supporting Karnataka Tribal Farmers",
                fontSize = 12.sp,
                color = ForestGreen,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
