package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jenugumpu.ui.components.JenuTopBar
import com.jenugumpu.ui.theme.*
import com.jenugumpu.viewmodel.HarvestViewModel

@Composable
fun CollectiveStockScreen(
    onBack: () -> Unit,
    viewModel: HarvestViewModel = hiltViewModel()
) {
    val harvests by viewModel.harvests.collectAsState()
    val totalStock by viewModel.totalStock.collectAsState()

    Scaffold(
        topBar = { JenuTopBar(title = "🏪 Collective Stock", onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFBEB))
                .padding(padding)
                .padding(16.dp)
        ) {
            // Total stock hero card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HoneyGold)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🍯", fontSize = 48.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Total Stock Collected",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    Text(
                        text = "${String.format("%.2f", totalStock ?: 0.0)} kg",
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                        StockStatItem("Entries", "${harvests.size}", Color.White)
                        StockStatItem(
                            "Avg/Entry",
                            if (harvests.isNotEmpty())
                                "${String.format("%.1f", (totalStock ?: 0.0) / harvests.size)} kg"
                            else "0 kg",
                            Color.White
                        )
                        StockStatItem(
                            "Est. Value",
                            "₹${String.format("%.0f", (totalStock ?: 0.0) * 350)}",
                            Color(0xFFFEF9C3)
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Location breakdown
            if (harvests.isNotEmpty()) {
                val locationMap = harvests.groupBy { it.location }
                    .mapValues { (_, v) -> v.sumOf { it.quantityKg } }
                    .toList()
                    .sortedByDescending { it.second }

                Text("Stock by Location", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = HoneyDark)
                Spacer(Modifier.height(10.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(locationMap) { (location, qty) ->
                        LocationStockCard(
                            location = location,
                            quantity = qty,
                            totalQuantity = totalStock ?: 1.0
                        )
                    }
                }
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📊", fontSize = 48.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("No stock data yet", color = EarthBrown, fontWeight = FontWeight.Medium)
                        Text("Add harvests in Harvest Log first", color = Color.Gray, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun StockStatItem(label: String, value: String, valueColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 11.sp, color = Color.White.copy(alpha = 0.8f))
        Text(value, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = valueColor)
    }
}

@Composable
fun LocationStockCard(location: String, quantity: Double, totalQuantity: Double) {
    val percentage = (quantity / totalQuantity * 100).toFloat()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(HoneyLight, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📍", fontSize = 14.sp)
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(location, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = HoneyDark)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "${String.format("%.1f", quantity)} kg",
                        fontWeight = FontWeight.Bold,
                        color = EarthBrown
                    )
                    Text("${String.format("%.0f", percentage)}%", fontSize = 11.sp, color = Color.Gray)
                }
            }
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { percentage / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = HoneyAmber,
                trackColor = HoneyLight
            )
        }
    }
}
