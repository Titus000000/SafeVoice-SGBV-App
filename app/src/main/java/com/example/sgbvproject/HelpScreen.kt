package com.example.sgbvproject

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class HelpResource(
    val name: String,
    val category: String,
    val address: String,
    val phone: String,
    val is24h: Boolean = false,
    val hasWebsite: Boolean = false,
    val websiteUrl: String = "",
    val icon: ImageVector = Icons.Filled.Phone
)

@Composable
fun HelpScreen(navController: NavController) {
    val context = LocalContext.current
    val green = Color(0xFF059669)
    val categories = listOf("All", "Hospital", "Police", "Shelter", "NGO", "Legal Aid", "Counseling", "Hotline")
    var selectedCategory by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val resources = listOf(
        HelpResource("Nairobi Women Hospital - SGBV", "Hospital", "Hurlingham, Nairobi", "0900720150", true, true, "https://www.nairobiwomenshospital.org", Icons.Filled.LocalHospital),
        HelpResource("Kenyatta National Hospital", "Hospital", "Hospital Rd, Nairobi", "0202726300", true, true, "https://www.knh.or.ke", Icons.Filled.LocalHospital),
        HelpResource("Gender Violence Recovery Centre", "Hospital", "Nairobi Women Hospital", "0800720900", true, true, "https://www.gvrc.or.ke", Icons.Filled.HealthAndSafety),
        HelpResource("National Police Service", "Police", "Nationwide", "999", true, true, "https://www.nationalpolice.go.ke", Icons.Filled.LocalPolice),
        HelpResource("Gender Desk - Kilimani Police", "Police", "Kilimani, Nairobi", "0202712767", false, false, "", Icons.Filled.LocalPolice),
        HelpResource("FIDA Kenya", "Legal Aid", "Kirundi Rd, Nairobi", "0202712694", false, true, "https://www.fidakenya.org", Icons.Filled.Gavel),
        HelpResource("Federation of Women Lawyers", "Legal Aid", "Nairobi", "0203875346", false, true, "https://www.fidakenya.org", Icons.Filled.Gavel),
        HelpResource("Befrienders Kenya", "Hotline", "Nairobi", "0800723253", true, false, "", Icons.Filled.Phone),
        HelpResource("Kenya Red Cross", "Hotline", "Nationwide", "1199", true, true, "https://www.redcross.or.ke", Icons.Filled.Favorite),
        HelpResource("Coalition on Violence Against Women", "NGO", "Nairobi", "0202715982", false, true, "https://www.covaw.or.ke", Icons.Filled.People),
        HelpResource("CREAW Kenya", "NGO", "Nairobi", "0202611400", false, true, "https://www.creaw.org", Icons.Filled.People),
        HelpResource("Safe House - Wangu Kanja Foundation", "Shelter", "Nairobi", "0722178177", true, false, "", Icons.Filled.Home),
        HelpResource("Faraja Counseling Centre", "Counseling", "Nairobi", "0202673497", false, true, "https://www.farajaafrica.org", Icons.Filled.Psychology),
        HelpResource("Oasis Africa", "Counseling", "Nairobi", "0202690512", false, true, "https://www.oasisafrica.co.ke", Icons.Filled.SelfImprovement)
    )

    val filtered = resources.filter {
        (selectedCategory == "All" || it.category == selectedCategory) &&
        (searchQuery.isEmpty() || it.name.contains(searchQuery, ignoreCase = true))
    }

    val categoryColors = mapOf(
        "Hospital" to Color(0xFFECFDF5), "Police" to Color(0xFFEFF6FF),
        "Shelter" to Color(0xFFFFFBEB), "NGO" to Color(0xFFF0FDF4),
        "Legal Aid" to Color(0xFFF5F3FF), "Counseling" to Color(0xFFFFF1F2), "Hotline" to Color(0xFFFEF2F2)
    )
    val categoryIconColors = mapOf(
        "Hospital" to Color(0xFF059669), "Police" to Color(0xFF3B82F6),
        "Shelter" to Color(0xFFD97706), "NGO" to Color(0xFF10B981),
        "Legal Aid" to Color(0xFF7C3AED), "Counseling" to Color(0xFFEC4899), "Hotline" to Color(0xFFEF4444)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxWidth().background(green).padding(16.dp)) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Column {
                        Text("Support Resources", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Find help near you in Kenya", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = searchQuery, onValueChange = { searchQuery = it },
                    placeholder = { Text("Search resources...", color = Color.White.copy(alpha = 0.7f)) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f), focusedBorderColor = Color.White,
                        unfocusedTextColor = Color.White, focusedTextColor = Color.White
                    ),
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = Color.White) }
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            categories.take(5).forEach { cat ->
                FilterChip(selected = selectedCategory == cat, onClick = { selectedCategory = cat },
                    label = { Text(cat, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = green, selectedLabelColor = Color.White))
            }
        }
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            categories.drop(5).forEach { cat ->
                FilterChip(selected = selectedCategory == cat, onClick = { selectedCategory = cat },
                    label = { Text(cat, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = green, selectedLabelColor = Color.White))
            }
        }

        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 12.dp)) {
            filtered.forEach { resource ->
                val bgColor = categoryColors[resource.category] ?: Color(0xFFF9FAFB)
                val iconColor = categoryIconColors[resource.category] ?: Color.Gray
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(bgColor), contentAlignment = Alignment.Center) {
                                Icon(resource.icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(resource.name, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text(resource.category, fontSize = 11.sp, color = iconColor)
                            }
                            if (resource.is24h) {
                                Box(modifier = Modifier.background(Color(0xFFECFDF5), RoundedCornerShape(6.dp)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                                    Text("24/7", fontSize = 10.sp, color = green, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(resource.address, fontSize = 11.sp, color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            // ✅ CALL BUTTON — actually dials the number
                            Button(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${resource.phone}"))
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFECFDF5)),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(8.dp)
                            ) {
                                Icon(Icons.Filled.Phone, contentDescription = null, tint = green, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Call ${resource.phone}", color = green, fontSize = 11.sp)
                            }
                            // ✅ WEBSITE BUTTON — actually opens the URL
                            if (resource.hasWebsite && resource.websiteUrl.isNotEmpty()) {
                                Button(
                                    onClick = {
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(resource.websiteUrl))
                                        context.startActivity(intent)
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5F3FF)),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(8.dp)
                                ) {
                                    Icon(Icons.Filled.OpenInNew, contentDescription = null, tint = Color(0xFF7C3AED), modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Website", color = Color(0xFF7C3AED), fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
