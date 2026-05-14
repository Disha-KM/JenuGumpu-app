package com.jenugumpu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.jenugumpu.data.local.entity.BatchEntity
import com.jenugumpu.ui.components.HoneyButton
import com.jenugumpu.ui.components.HoneyTextField
import com.jenugumpu.ui.components.JenuTopBar
import com.jenugumpu.ui.theme.*
import com.jenugumpu.viewmodel.BatchViewModel

@Composable
fun BatchTrackerScreen(
    onBack: () -> Unit,
    viewModel: BatchViewModel = hiltViewModel()
) {
    val batches by viewModel.batches.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { JenuTopBar(title = "📦 Batch Tracker", onBack = onBack) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = Color(0xFF8B5CF6),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, "New Batch")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFBEB))
                .padding(padding)
                .padding(16.dp)
        ) {
            // Stats row
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE9FE))
                ) {
                    Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Total Batches", fontSize = 11.sp, color = Color(0xFF6D28D9))
                        Text("${batches.size}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF5B21B6))
                    }
                }
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = HoneyLight)
                ) {
                    Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Total Qty", fontSize = 11.sp, color = HoneyDark)
                        val total = batches.sumOf { it.quantityKg }
                        Text("${String.format("%.1f", total)} kg", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = HoneyDark)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            if (batches.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📦", fontSize = 48.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("No batches created yet", color = EarthBrown, fontWeight = FontWeight.Medium)
                        Text("Tap + to create your first batch", color = Color.Gray, fontSize = 13.sp)
                    }
                }
            } else {
                Text("Batch History", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = HoneyDark)
                Spacer(Modifier.height(8.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(batches) { batch ->
                        BatchCard(batch = batch, onDelete = { viewModel.deleteBatch(it) })
                    }
                }
            }
        }
    }

    if (showDialog) {
        CreateBatchDialog(
            onDismiss = { showDialog = false },
            onCreate = { date, location, qty, grade ->
                viewModel.createBatch(date, location, qty, grade)
                showDialog = false
            }
        )
    }
}

@Composable
fun BatchCard(batch: BatchEntity, onDelete: (BatchEntity) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .background(Color(0xFFEDE9FE), RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = batch.batchId,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = Color(0xFF5B21B6)
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { onDelete(batch) }) {
                    Icon(Icons.Default.Delete, "Delete", tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                BatchInfoItem("📅 Date", batch.harvestDate)
                BatchInfoItem("📍 Location", batch.location)
                BatchInfoItem("⚖️ Qty", "${batch.quantityKg} kg")
                BatchInfoItem("⭐ Grade", batch.grade)
            }
        }
    }
}

@Composable
fun BatchInfoItem(label: String, value: String) {
    Column {
        Text(label, fontSize = 11.sp, color = Color.Gray)
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = EarthBrown)
    }
}

@Composable
fun CreateBatchDialog(onDismiss: () -> Unit, onCreate: (String, String, Double, String) -> Unit) {
    var date by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("A") }
    var showError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB))
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("📦 Create New Batch", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = HoneyDark)
                Spacer(Modifier.height(16.dp))
                HoneyTextField(value = date, onValueChange = { date = it; showError = false }, label = "Harvest Date")
                Spacer(Modifier.height(12.dp))
                HoneyTextField(value = location, onValueChange = { location = it; showError = false }, label = "Location")
                Spacer(Modifier.height(12.dp))
                HoneyTextField(value = quantity, onValueChange = { quantity = it; showError = false }, label = "Quantity (kg)")
                Spacer(Modifier.height(12.dp))

                // Grade selector
                Text("Grade", fontSize = 14.sp, color = HoneyDark, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A", "B", "C").forEach { g ->
                        FilterChip(
                            selected = grade == g,
                            onClick = { grade = g },
                            label = { Text("Grade $g") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = HoneyAmber,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                if (showError) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "⚠️ Please fill all fields with valid values",
                        color = Color(0xFFEF4444),
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    HoneyButton("Cancel", onDismiss, isSecondary = true, modifier = Modifier.weight(1f))
                    HoneyButton(
                        "Create",
                        onClick = {
                            val qty = quantity.trim().replace(",", ".").toDoubleOrNull() ?: 0.0
                            if (date.isNotBlank() && location.isNotBlank() && qty > 0) {
                                onCreate(date, location, qty, grade)
                                showError = false
                            } else {
                                showError = true
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}