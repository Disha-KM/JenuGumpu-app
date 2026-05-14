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
import com.jenugumpu.data.local.entity.HarvestEntity
import com.jenugumpu.ui.components.HoneyButton
import com.jenugumpu.ui.components.HoneyTextField
import com.jenugumpu.ui.components.JenuTopBar
import com.jenugumpu.ui.theme.*
import com.jenugumpu.viewmodel.HarvestViewModel

@Composable
fun HarvestLogScreen(
    onBack: () -> Unit,
    viewModel: HarvestViewModel = hiltViewModel()
) {
    val harvests by viewModel.harvests.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            JenuTopBar(title = "🌾 Harvest Log", onBack = onBack)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = HoneyAmber,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, "Add Harvest")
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
            if (harvests.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🌱", fontSize = 48.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "No harvests recorded yet",
                            color = EarthBrown,
                            fontWeight = FontWeight.Medium
                        )
                        Text("Tap + to add your first harvest", color = Color.Gray, fontSize = 13.sp)
                    }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(harvests) { harvest ->
                        HarvestCard(harvest = harvest, onDelete = { viewModel.deleteHarvest(it) })
                    }
                }
            }
        }
    }

    if (showDialog) {
        AddHarvestDialog(
            onDismiss = { showDialog = false },
            onAdd = { date, location, qty ->
                viewModel.addHarvest(date, location, qty)
                showDialog = false
            }
        )
    }
}

@Composable
fun HarvestCard(harvest: HarvestEntity, onDelete: (HarvestEntity) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(HoneyLight, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("🍯", fontSize = 24.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = harvest.location,
                    fontWeight = FontWeight.Bold,
                    color = HoneyDark,
                    fontSize = 15.sp
                )
                Text(
                    text = "📅 ${harvest.date}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Text(
                    text = "⚖️ ${harvest.quantityKg} kg",
                    fontSize = 13.sp,
                    color = EarthBrown,
                    fontWeight = FontWeight.SemiBold
                )
            }
            IconButton(onClick = { onDelete(harvest) }) {
                Icon(Icons.Default.Delete, "Delete", tint = Color(0xFFEF4444))
            }
        }
    }
}

@Composable
fun AddHarvestDialog(onDismiss: () -> Unit, onAdd: (String, String, Double) -> Unit) {
    var date by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB))
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "🌾 Add Harvest",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = HoneyDark
                )
                Spacer(Modifier.height(16.dp))
                HoneyTextField(value = date, onValueChange = { date = it; showError = false }, label = "Harvest Date (DD/MM/YYYY)")
                Spacer(Modifier.height(12.dp))
                HoneyTextField(value = location, onValueChange = { location = it; showError = false }, label = "Location / Village")
                Spacer(Modifier.height(12.dp))
                HoneyTextField(value = quantity, onValueChange = { quantity = it; showError = false }, label = "Quantity (kg)")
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
                    HoneyButton(
                        text = "Cancel",
                        onClick = onDismiss,
                        isSecondary = true,
                        modifier = Modifier.weight(1f)
                    )
                    HoneyButton(
                        text = "Save",
                        onClick = {
                            val qty = quantity.trim().replace(",", ".").toDoubleOrNull() ?: 0.0
                            if (date.isNotBlank() && location.isNotBlank() && qty > 0) {
                                onAdd(date, location, qty)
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
}git config --global core.compression 0