package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jenugumpu.ui.components.JenuTopBar
import com.jenugumpu.ui.theme.*

@Composable
fun ProfitCalculatorScreen(onBack: () -> Unit) {
    var quantity by remember { mutableStateOf("") }
    var filteringCost by remember { mutableStateOf("") }
    var sellingPrice by remember { mutableStateOf("") }
    var packagingCost by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<ProfitResult?>(null) }
    var errorMsg by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = { JenuTopBar(title = "🧮 Profit Calculator", onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFBEB))
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "📊 Input Details",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = HoneyDark
                    )
                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        value = quantity,
                        onValueChange = { quantity = it },
                        label = { Text("Honey Quantity (kg)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HoneyAmber,
                            focusedLabelColor = HoneyDark,
                            cursorColor = HoneyAmber
                        )
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = sellingPrice,
                        onValueChange = { sellingPrice = it },
                        label = { Text("Selling Price per kg (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HoneyAmber,
                            focusedLabelColor = HoneyDark,
                            cursorColor = HoneyAmber
                        )
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = filteringCost,
                        onValueChange = { filteringCost = it },
                        label = { Text("Filtering / Processing Cost (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HoneyAmber,
                            focusedLabelColor = HoneyDark,
                            cursorColor = HoneyAmber
                        )
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = packagingCost,
                        onValueChange = { packagingCost = it },
                        label = { Text("Packaging Cost (₹) [optional]") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HoneyAmber,
                            focusedLabelColor = HoneyDark,
                            cursorColor = HoneyAmber
                        )
                    )
                    Spacer(Modifier.height(20.dp))

                    if (errorMsg.isNotEmpty()) {
                        Text(
                            text = errorMsg,
                            color = Color(0xFFDC2626),
                            fontSize = 13.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    Button(
                        onClick = {
                            errorMsg = ""
                            val qty = quantity.trim().toDoubleOrNull()
                            val sp = sellingPrice.trim().toDoubleOrNull()
                            val fc = filteringCost.trim().toDoubleOrNull() ?: 0.0
                            val pc = packagingCost.trim().toDoubleOrNull() ?: 0.0

                            when {
                                qty == null || qty <= 0.0 -> {
                                    errorMsg = "Please enter a valid honey quantity"
                                }
                                sp == null || sp <= 0.0 -> {
                                    errorMsg = "Please enter a valid selling price"
                                }
                                else -> {
                                    val revenue = qty * sp
                                    val totalCost = fc + pc
                                    val profit = revenue - totalCost
                                    val margin = if (revenue > 0) (profit / revenue * 100) else 0.0
                                    result = ProfitResult(revenue, totalCost, profit, margin, qty)
                                    errorMsg = ""
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HoneyAmber)
                    ) {
                        Text(
                            "🧮  Calculate Profit",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            if (result != null) {
                val r = result!!
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (r.profit > 0) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
                    ),
                    elevation = CardDefaults.cardElevation(3.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = if (r.profit > 0) "🎉 Profit Estimate" else "⚠️ Loss Estimate",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = if (r.profit > 0) ForestGreen else Color(0xFFDC2626)
                        )
                        Spacer(Modifier.height(16.dp))

                        ResultRow(
                            label = "Honey Quantity",
                            value = "${r.qty} kg",
                            valueColor = EarthBrown
                        )
                        HorizontalDivider(
                            color = Color(0xFFD1FAE5),
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        ResultRow(
                            label = "Total Revenue",
                            value = "₹ ${String.format("%.2f", r.revenue)}",
                            valueColor = Color(0xFF065F46)
                        )
                        HorizontalDivider(
                            color = Color(0xFFD1FAE5),
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        ResultRow(
                            label = "Total Costs",
                            value = "₹ ${String.format("%.2f", r.cost)}",
                            valueColor = Color(0xFF991B1B)
                        )
                        HorizontalDivider(
                            color = Color(0xFFD1FAE5),
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        ResultRow(
                            label = "Net Profit",
                            value = "₹ ${String.format("%.2f", r.profit)}",
                            valueColor = if (r.profit > 0) ForestGreen else Color(0xFFDC2626),
                            isHighlighted = true
                        )
                        Spacer(Modifier.height(6.dp))
                        ResultRow(
                            label = "Profit Margin",
                            value = "${String.format("%.1f", r.margin)}%",
                            valueColor = if (r.profit > 0) ForestGreen else Color(0xFFDC2626)
                        )
                        ResultRow(
                            label = "Profit per kg",
                            value = "₹ ${String.format("%.2f", r.profit / r.qty)}",
                            valueColor = if (r.profit > 0) ForestGreen else Color(0xFFDC2626)
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = HoneyLight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💡 Profitability Tips",
                        fontWeight = FontWeight.Bold,
                        color = HoneyDark,
                        fontSize = 15.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    listOf(
                        "Grade A honey sells for 30–40% more",
                        "Reduce processing costs with bulk operations",
                        "Direct-to-consumer doubles your margin",
                        "Branded packaging adds ₹80–120/kg value"
                    ).forEach {
                        Text(
                            "• $it",
                            fontSize = 12.sp,
                            color = EarthBrown,
                            modifier = Modifier.padding(vertical = 3.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

data class ProfitResult(
    val revenue: Double,
    val cost: Double,
    val profit: Double,
    val margin: Double,
    val qty: Double
)

@Composable
fun ResultRow(
    label: String,
    value: String,
    valueColor: Color,
    isHighlighted: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = if (isHighlighted) 15.sp else 14.sp,
            color = Color(0xFF374151),
            fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = value,
            fontSize = if (isHighlighted) 18.sp else 15.sp,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}