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
import androidx.compose.ui.graphics.Brush
import com.jenugumpu.ui.components.JenuTopBar
import com.jenugumpu.ui.theme.*

data class HoneyGrade(
    val emoji: String,
    val grade: String,
    val description: String,
    val moisture: String,
    val color: String,
    val cardColor: Color,
    val priceRange: String
)

@Composable
fun HoneyGradingScreen(onBack: () -> Unit) {
    val grades = listOf(
        HoneyGrade("🥇", "Grade A – Premium", "Crystal clear, low moisture", "< 17%", "Pale Amber", Color(0xFFFEF9C3), "₹450–600/kg"),
        HoneyGrade("🥈", "Grade B – Standard", "Good quality, slight cloudiness", "17–19%", "Amber", Color(0xFFFEF3C7), "₹300–450/kg"),
        HoneyGrade("🥉", "Grade C – Processing", "Higher moisture, darker color", "19–21%", "Dark Amber", Color(0xFFFDE68A), "₹180–300/kg"),
        HoneyGrade("⚠️", "Ungraded", "Needs processing or filtration", "> 21%", "Brown/Dark", Color(0xFFFCD34D), "₹100–180/kg")
    )

    Scaffold(
        topBar = { JenuTopBar(title = "⭐ Honey Grading Guide", onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFBEB))
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Moisture Indicator Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "💧 Moisture Level Guide",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF065F46)
                    )
                    Spacer(Modifier.height(12.dp))

                    // Visual moisture bar
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Low", fontSize = 11.sp, color = Color(0xFF065F46))
                        Spacer(Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(16.dp)
                                .background(
                                    brush = Brush.horizontalGradient(
                                        listOf(
                                            Color(0xFF34D399),
                                            Color(0xFFFBBF24),
                                            Color(0xFFEF4444)
                                        )
                                    ),
                                    shape = RoundedCornerShape(8.dp)
                                )
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("High", fontSize = 11.sp, color = Color(0xFF991B1B))
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
                        MoistureLabel("< 17%", "Ideal", Color(0xFF065F46))
                        MoistureLabel("17-19%", "Good", Color(0xFF92400E))
                        MoistureLabel("19-21%", "Fair", Color(0xFFEA580C))
                        MoistureLabel("> 21%", "Poor", Color(0xFFDC2626))
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Grading Cards",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = HoneyDark
            )
            Spacer(Modifier.height(12.dp))

            grades.forEach { grade ->
                GradeCard(grade)
                Spacer(Modifier.height(12.dp))
            }

            // Color guide card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = HoneyLight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🎨 Color Grading Visual Guide", fontWeight = FontWeight.Bold, color = HoneyDark)
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val colorSamples = listOf(
                            Color(0xFFFFFBEB) to "White",
                            Color(0xFFFBBF24) to "Lt. Amber",
                            Color(0xFFF59E0B) to "Amber",
                            Color(0xFFD97706) to "Dk. Amber",
                            Color(0xFF92400E) to "Brown"
                        )
                        colorSamples.forEach { (color, label) ->
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .height(32.dp)
                                        .fillMaxWidth()
                                        .background(color, RoundedCornerShape(6.dp))
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(label, fontSize = 9.sp, color = EarthBrown)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MoistureLabel(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = color)
        Text(label, fontSize = 10.sp, color = color.copy(alpha = 0.7f))
    }
}

@Composable
fun GradeCard(grade: HoneyGrade) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = grade.cardColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(grade.emoji, fontSize = 36.sp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(grade.grade, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = HoneyDark)
                Text(grade.description, fontSize = 12.sp, color = EarthBrown)
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column {
                        Text("Moisture", fontSize = 10.sp, color = Color.Gray)
                        Text(grade.moisture, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = EarthBrown)
                    }
                    Column {
                        Text("Color", fontSize = 10.sp, color = Color.Gray)
                        Text(grade.color, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = EarthBrown)
                    }
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Price", fontSize = 10.sp, color = Color.Gray)
                Text(grade.priceRange, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ForestGreen)
            }
        }
    }
}
