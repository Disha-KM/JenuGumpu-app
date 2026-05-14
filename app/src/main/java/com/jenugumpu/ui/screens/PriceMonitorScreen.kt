package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jenugumpu.ui.components.JenuTopBar
import com.jenugumpu.ui.theme.*

data class HoneyPrice(
    val type: String,
    val wholesale: String,
    val retail: String,
    val trend: String,
    val emoji: String
)

@Composable
fun PriceMonitorScreen(onBack: () -> Unit) {
    val prices = listOf(
        HoneyPrice("Forest Honey (Wild)", "₹280–350/kg", "₹500–700/kg", "↑ 12%", "🌲"),
        HoneyPrice("Apis Cerana (Rock Bee)", "₹200–280/kg", "₹400–550/kg", "↑ 8%", "🐝"),
        HoneyPrice("Sunflower Honey", "₹150–200/kg", "₹300–400/kg", "→ Stable", "🌻"),
        HoneyPrice("Multifloral Honey", "₹180–240/kg", "₹350–480/kg", "↑ 5%", "🌸"),
        HoneyPrice("Neem Honey (Medicinal)", "₹300–400/kg", "₹600–800/kg", "↑ 15%", "🌿"),
        HoneyPrice("Litchi Honey", "₹220–300/kg", "₹450–580/kg", "↑ 10%", "🍈")
    )

    Scaffold(
        topBar = { JenuTopBar(title = "📈 Price Monitor", onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFBEB))
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = HoneyGold)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🏪 Market Price Overview",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                    Text(
                        text = "Karnataka Region • Updated Monthly",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
                        PriceSummaryItem("Avg Wholesale", "₹230/kg", Color.White)
                        PriceSummaryItem("Avg Retail", "₹480/kg", Color.White)
                        PriceSummaryItem("Margin", "~52%", Color(0xFFFEF9C3))
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Column headers
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(HoneyLight, RoundedCornerShape(10.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text("Honey Type", modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold, color = HoneyDark, fontSize = 13.sp)
                Text("Wholesale", modifier = Modifier.weight(1.5f), fontWeight = FontWeight.Bold, color = HoneyDark, fontSize = 13.sp)
                Text("Retail", modifier = Modifier.weight(1.5f), fontWeight = FontWeight.Bold, color = HoneyDark, fontSize = 13.sp)
            }

            Spacer(Modifier.height(8.dp))

            prices.forEach { price ->
                PriceRow(price)
                Spacer(Modifier.height(8.dp))
            }

            Spacer(Modifier.height(16.dp))

            // Tips card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("💡 Selling Tips", fontWeight = FontWeight.Bold, color = Color(0xFF065F46), fontSize = 16.sp)
                    Spacer(Modifier.height(8.dp))
                    val tips = listOf(
                        "Grade and certify honey for higher prices",
                        "Sell directly to consumers when possible",
                        "Package in branded jars for retail premium",
                        "Target health stores and organic markets",
                        "Forest honey commands 30–40% premium"
                    )
                    tips.forEach { tip ->
                        Row(modifier = Modifier.padding(vertical = 3.dp)) {
                            Text("✓ ", color = ForestGreen, fontWeight = FontWeight.Bold)
                            Text(tip, fontSize = 13.sp, color = Color(0xFF064E3B))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PriceSummaryItem(label: String, value: String, valueColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 11.sp, color = Color.White.copy(alpha = 0.8f))
        Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = valueColor)
    }
}

@Composable
fun PriceRow(price: HoneyPrice) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(price.emoji, fontSize = 20.sp, modifier = Modifier.padding(end = 8.dp))
            Column(modifier = Modifier.weight(2f)) {
                Text(price.type, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = HoneyDark)
                Text(price.trend, fontSize = 11.sp, color = if (price.trend.contains("↑")) ForestGreen else Color.Gray)
            }
            Text(price.wholesale, modifier = Modifier.weight(1.5f), fontSize = 12.sp, color = EarthBrown)
            Text(price.retail, modifier = Modifier.weight(1.5f), fontSize = 12.sp, color = ForestGreen, fontWeight = FontWeight.SemiBold)
        }
    }
}
