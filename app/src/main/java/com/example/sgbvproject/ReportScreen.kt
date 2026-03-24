package com.example.sgbvproject

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun ReportScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var step by remember { mutableStateOf(1) }
    val totalSteps = 4
    val purple = Color(0xFF7C3AED)
    var selectedType by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var knowsPerson by remember { mutableStateOf(false) }
    val supportOptions = listOf("Counseling Support","Medical Assistance","Legal Aid","Safe Shelter","Financial Support","Other Support")
    val selectedSupport = remember { mutableStateListOf<String>() }
    var isSubmitting by remember { mutableStateOf(false) }
    var submitSuccess by remember { mutableStateOf(false) }
    var submitError by remember { mutableStateOf<String?>(null) }

    if (submitSuccess) {
        AlertDialog(
            onDismissRequest = {},
            icon = { Icon(Icons.Filled.Check, contentDescription = null, tint = Color(0xFF059669)) },
            title = { Text("Report Submitted", fontWeight = FontWeight.Bold) },
            text = { Text("Your report has been saved to the cloud. You are not alone.") },
            confirmButton = {
                Button(onClick = { navController.navigate("home") },
                    colors = ButtonDefaults.buttonColors(containerColor = purple)) { Text("Go Home") }
            }
        )
    }

    Scaffold(
        topBar = {
            Box(modifier = Modifier.fillMaxWidth().background(purple).padding(16.dp)) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { if (step > 1) step-- else navController.popBackStack() }) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                        Column {
                            Text("Report Incident", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Step $step of $totalSteps", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        repeat(totalSteps) { i ->
                            Box(modifier = Modifier.weight(1f).height(4.dp).background(
                                if (i < step) Color.White else Color.White.copy(alpha = 0.3f), RoundedCornerShape(2.dp)))
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState())) {
            when (step) {
                1 -> {
                    Text("Are you safe right now?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("This report is confidential. Your identity will be protected.", fontSize = 13.sp, color = Color.Gray)
                    Spacer(Modifier.height(16.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4)), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Lock, contentDescription = null, tint = Color(0xFF059669))
                            Spacer(Modifier.width(8.dp))
                            Column {
                                Text("Your report is anonymous", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text("No personal information is required", fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                    Button(onClick = { step = 2 }, modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = purple), shape = RoundedCornerShape(10.dp)) {
                        Text("I am safe, continue reporting"); Spacer(Modifier.width(8.dp)); Icon(Icons.Filled.ArrowForward, null)
                    }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = { navController.navigate("emergency") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp)) {
                        Icon(Icons.Filled.Phone, null, tint = Color.Red); Spacer(Modifier.width(8.dp)); Text("I need immediate help", color = Color.Red)
                    }
                }
                2 -> {
                    Text("Type of Incident", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("Select the category that best describes what happened", fontSize = 13.sp, color = Color.Gray)
                    Spacer(Modifier.height(16.dp))
                    val types = listOf(
                        Triple("Physical Violence", Icons.Filled.Warning, Color(0xFFFEF2F2)),
                        Triple("Sexual Violence", Icons.Filled.Shield, Color(0xFFF5F3FF)),
                        Triple("Emotional Abuse", Icons.Filled.Favorite, Color(0xFFFFF1F2)),
                        Triple("Economic Abuse", Icons.Filled.AttachMoney, Color(0xFFFFFBEB)),
                        Triple("Stalking", Icons.Filled.Visibility, Color(0xFFEFF6FF)),
                        Triple("Harassment", Icons.Filled.Message, Color(0xFFFFFBEB)),
                        Triple("Other", Icons.Filled.MoreHoriz, Color(0xFFF9FAFB))
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        types.chunked(2).forEach { row ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                row.forEach { (label, icon, bg) ->
                                    Card(
                                        modifier = Modifier.weight(1f).clickable { selectedType = label }.border(
                                            width = if (selectedType == label) 2.dp else 0.dp,
                                            color = if (selectedType == label) purple else Color.Transparent,
                                            shape = RoundedCornerShape(10.dp)),
                                        colors = CardDefaults.cardColors(containerColor = bg),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Icon(icon, contentDescription = label, tint = purple, modifier = Modifier.size(20.dp))
                                            Spacer(Modifier.height(4.dp))
                                            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                        }
                                    }
                                }
                                if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { step-- }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) { Icon(Icons.Filled.ArrowBack, null); Spacer(Modifier.width(4.dp)); Text("Back") }
                        Button(onClick = { if (selectedType.isNotEmpty()) step++ }, modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = purple), shape = RoundedCornerShape(10.dp)) { Text("Next"); Spacer(Modifier.width(4.dp)); Icon(Icons.Filled.ArrowForward, null) }
                    }
                }
                3 -> {
                    Text("Incident Details", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("Share as much or as little as you are comfortable with", fontSize = 13.sp, color = Color.Gray)
                    Spacer(Modifier.height(16.dp))
                    Text("Date", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(value = date, onValueChange = { date = it }, placeholder = { Text("dd/mm/yyyy") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                    Spacer(Modifier.height(12.dp))
                    Text("Location", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(value = location, onValueChange = { location = it }, placeholder = { Text("Where did this happen?") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp), leadingIcon = { Icon(Icons.Filled.LocationOn, null) })
                    Spacer(Modifier.height(12.dp))
                    Text("What happened?", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(value = description, onValueChange = { description = it }, placeholder = { Text("Describe the incident...") }, modifier = Modifier.fillMaxWidth().height(120.dp), shape = RoundedCornerShape(10.dp))
                    Spacer(Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = knowsPerson, onCheckedChange = { knowsPerson = it })
                        Text("I know the person who did this", fontSize = 13.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { step-- }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) { Icon(Icons.Filled.ArrowBack, null); Spacer(Modifier.width(4.dp)); Text("Back") }
                        Button(onClick = { step++ }, modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = purple), shape = RoundedCornerShape(10.dp)) { Text("Next"); Spacer(Modifier.width(4.dp)); Icon(Icons.Filled.ArrowForward, null) }
                    }
                }
                4 -> {
                    Text("Support Needed", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("What kind of help would be most useful?", fontSize = 13.sp, color = Color.Gray)
                    Spacer(Modifier.height(16.dp))
                    supportOptions.forEach { option ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable {
                                if (selectedSupport.contains(option)) selectedSupport.remove(option) else selectedSupport.add(option)
                            }.border(
                                width = if (selectedSupport.contains(option)) 2.dp else 1.dp,
                                color = if (selectedSupport.contains(option)) purple else Color.LightGray,
                                shape = RoundedCornerShape(10.dp)),
                            colors = CardDefaults.cardColors(containerColor = if (selectedSupport.contains(option)) Color(0xFFF5F3FF) else Color.White),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = selectedSupport.contains(option),
                                    onCheckedChange = { if (it) selectedSupport.add(option) else selectedSupport.remove(option) },
                                    colors = CheckboxDefaults.colors(checkedColor = purple))
                                Text(option, fontSize = 13.sp)
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    submitError?.let { Text(it, color = Color.Red, fontSize = 12.sp); Spacer(Modifier.height(8.dp)) }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { step-- }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) { Icon(Icons.Filled.ArrowBack, null); Spacer(Modifier.width(4.dp)); Text("Back") }
                        Button(
                            onClick = {
                                isSubmitting = true
                                submitError = null
                                scope.launch {
                                    try {
                                        val incident = Incident(
                                            title = selectedType,
                                            description = buildString {
                                                append("Type: $selectedType\n")
                                                append("Date: $date\n")
                                                append("Location: $location\n")
                                                append("Description: $description\n")
                                                append("Knows perpetrator: $knowsPerson\n")
                                                append("Support needed: ${selectedSupport.joinToString(", ")}")
                                            },
                                            timestamp = System.currentTimeMillis()
                                        )
                                        // Save to Room (local backup)
                                        AppDatabase.getInstance(context).incidentDao().insertIncident(incident)
                                        // Save to Firestore (cloud — visible to admin)
                                        FirestoreRepository.saveReport(incident)
                                        isSubmitting = false
                                        submitSuccess = true
                                    } catch (e: Exception) {
                                        isSubmitting = false
                                        submitError = "Submit failed: ${e.message}"
                                    }
                                }
                            },
                            enabled = !isSubmitting,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = purple),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            if (isSubmitting) CircularProgressIndicator(modifier = Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                            else { Text("Submit Report"); Spacer(Modifier.width(4.dp)); Icon(Icons.Filled.Check, null) }
                        }
                    }
                }
            }
        }
    }
}
