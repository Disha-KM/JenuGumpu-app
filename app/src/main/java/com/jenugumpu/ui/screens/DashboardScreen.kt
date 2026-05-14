package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jenugumpu.navigation.NavRoutes
import com.jenugumpu.ui.components.DashboardCard
import com.jenugumpu.ui.theme.*

data class DashboardItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val iconTint: Color,
    val gradientColors: List<Color>,
    val route: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    val dashboardItems = listOf(
        DashboardItem(
            title = "Harvest Log",
            subtitle = "Track your collection",
            icon = Icons.Default.LocalFlorist,
            iconTint = Color.White,
            gradientColors = listOf(Color(0xFFF59E0B), Color(0xFFD97706)),
            route = NavRoutes.HARVEST_LOG
        ),
        DashboardItem(
            title = "Honey Grading",
            subtitle = "Quality assessment",
            icon = Icons.Default.Star,
            iconTint = Color.White,
            gradientColors = listOf(Color(0xFF10B981), Color(0xFF059669)),
            route = NavRoutes.HONEY_GRADING
        ),
        DashboardItem(
            title = "Price Monitor",
            subtitle = "Market prices",
            icon = Icons.Default.TrendingUp,
            iconTint = Color.White,
            gradientColors = listOf(Color(0xFF3B82F6), Color(0xFF2563EB)),
            route = NavRoutes.PRICE_MONITOR
        ),
        DashboardItem(
            title = "Batch Tracker",
            subtitle = "Manage batches",
            icon = Icons.Default.Inventory,
            iconTint = Color.White,
            gradientColors = listOf(Color(0xFF8B5CF6), Color(0xFF7C3AED)),
            route = NavRoutes.BATCH_TRACKER
        ),
        DashboardItem(
            title = "Profit Calculator",
            subtitle = "Estimate earnings",
            icon = Icons.Default.Calculate,
            iconTint = Color.White,
            gradientColors = listOf(Color(0xFFEC4899), Color(0xFFDB2777)),
            route = NavRoutes.PROFIT_CALCULATOR
        ),
        DashboardItem(
            title = "Collective Stock",
            subtitle = "Total inventory",
            icon = Icons.Default.GridView,
            iconTint = Color.White,
            gradientColors = listOf(Color(0xFFEA580C), Color(0xFFC2410C)),
            route = NavRoutes.COLLECTIVE_STOCK
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ಜೇನು ಗುಂಪು",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color.White
                        )
                        Text(
                            text = "Honey Producers' Collective",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = HoneyGold
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFBEB))
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = HoneyLight),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "🍯", fontSize = 36.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Welcome, Farmer!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = HoneyDark
                        )
                        Text(
                            text = "Manage your honey collective today",
                            fontSize = 13.sp,
                            color = EarthBrown
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Quick Access",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = HoneyDark
            )

            Spacer(modifier = Modifier.height(12.dp))

            dashboardItems.forEach { item ->
                DashboardCard(
                    title = item.title,
                    subtitle = item.subtitle,
                    icon = item.icon,
                    iconTint = item.iconTint,
                    backgroundColors = item.gradientColors,
                    onClick = { onNavigate(item.route) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
