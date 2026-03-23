package com.example.sgbvproject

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.room.Room
import androidx.compose.ui.platform.LocalContext

@Composable
fun AdminScreen(navController: NavController, metricDao: AdminMetricDao) {
    val context = LocalContext.current
    val dark = Color(0xFF1F2937)
    val purple = Color(0xFF7C3AED)

    // Read real data from Room
    val db = remember { AppDatabase.getInstance(context) }
    val incidents by db.incidentDao().getAllIncidents().collectAsState(initial = emptyList())
    val totalCount = incidents.size
    val physicalCount = incidents.count { it.title == "Physical Violence" }
    val sexualCount = incidents.count { it.title == "Sexual Violence" }
    val emotionalCount = incidents.count { it.title == "Emotional Abuse" }
    val harassmentCount = incidents.count { it.title == "Harassment" }
    val stalkingCount = incidents.count { it.title == "Stalking" }
    val economicCount = incidents.count { it.title == "Economic Abuse" }
    val otherCount = incidents.count { it.title == "Other" }

    Scaffold(
        topBar = {
            Box(modifier = Modifier.fillMaxWidth().background(dark).padding(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("Admin Dashboard", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Anonymized insights & trends", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp)
                    }
                    Button(
                        onClick = { navController.navigate("admin") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.15f)),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Refresh", color = Color.White, fontSize = 12.sp)
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF9FAFB)).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // ✅ REAL stats from Room database
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Total Reports", "$totalCount", if (totalCount > 0) "Active" else "None yet", Icons.Filled.Description, Color(0xFF7C3AED), Modifier.weight(1f))
                StatCard("Anonymous", "$totalCount", "100%", Icons.Filled.VisibilityOff, Color(0xFF3B82F6), Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Pending", "$totalCount", "Under review", Icons.Filled.HourglassEmpty, Color(0xFFF59E0B), Modifier.weight(1f))
                StatCard("Resolved", "0", "0%", Icons.Filled.CheckCircle, Color(0xFF10B981), Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ✅ Incident breakdown by type
            if (totalCount > 0) {
                Text("Reports by Type", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = dark)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        listOf(
                            Triple("Physical Violence", physicalCount, Color(0xFFEF4444)),
                            Triple("Sexual Violence", sexualCount, Color(0xFF7C3AED)),
                            Triple("Emotional Abuse", emotionalCount, Color(0xFFEC4899)),
                            Triple("Harassment", harassmentCount, Color(0xFFF59E0B)),
                            Triple("Stalking", stalkingCount, Color(0xFF3B82F6)),
                            Triple("Economic Abuse", economicCount, Color(0xFF10B981)),
                            Triple("Other", otherCount, Color(0xFF6B7280))
                        ).filter { it.second > 0 }.forEach { (type, count, color) ->
                            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(type, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp, modifier = Modifier.weight(1f))
                                Text("$count", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            // Progress bar
                            LinearProgressIndicator(
                                progress = { if (totalCount > 0) count.toFloat() / totalCount else 0f },
                                modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                                color = color,
                                trackColor = Color.White.copy(alpha = 0.1f)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))

                // Recent incidents list
                Text("Recent Reports", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                incidents.take(5).forEach { incident ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(1.dp)
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(36.dp).clip(CircleShape).background(purple.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.Description, contentDescription = null, tint = purple, modifier = Modifier.size(18.dp))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(incident.title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text(
                                    java.text.SimpleDateFormat("dd MMM yyyy, HH:mm", java.util.Locale.getDefault())
                                        .format(java.util.Date(incident.timestamp)),
                                    fontSize = 11.sp, color = Color.Gray
                                )
                            }
                            Box(
                                modifier = Modifier.background(Color(0xFFFFFBEB), RoundedCornerShape(6.dp)).padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text("Pending", fontSize = 10.sp, color = Color(0xFFD97706), fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            } else {
                // No reports yet
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.Inbox, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No reports submitted yet", color = Color.Gray, fontSize = 13.sp)
                        Text("Reports will appear here once submitted", color = Color.Gray, fontSize = 11.sp)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Admin Actions
            Text("Admin Actions", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(modifier = Modifier.padding(4.dp)) {
                    AdminActionRow(Icons.Filled.Lock, "Change Password", "Update your admin password", Color(0xFF7C3AED)) {
                        navController.navigate("changePassword")
                    }
                    Divider(color = Color(0xFFF3F4F6))
                    AdminActionRow(Icons.Filled.LockReset, "Forgot Password", "Reset to default password", Color(0xFF3B82F6)) {
                        navController.navigate("forgotPassword")
                    }
                    Divider(color = Color(0xFFF3F4F6))
                    AdminActionRow(Icons.Filled.Logout, "Logout", "Sign out of admin panel", Color(0xFFEF4444)) {
                        AdminSession.logout()
                        navController.navigate("login") { popUpTo("home") { inclusive = false } }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Support Resources", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ResourceStatCard("Hospitals", "3", Icons.Filled.LocalHospital, Color(0xFF059669), Modifier.weight(1f))
                ResourceStatCard("Shelters", "1", Icons.Filled.Home, Color(0xFFD97706), Modifier.weight(1f))
                ResourceStatCard("NGOs", "2", Icons.Filled.People, Color(0xFF3B82F6), Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun StatCard(title: String, value: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier) {
    val dark = Color(0xFF1F2937)
    Card(modifier = modifier, shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = dark)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(title, color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                Box(modifier = Modifier.size(28.dp).clip(CircleShape).background(color.copy(alpha = 0.2f)), contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(subtitle, color = Color.White.copy(alpha = 0.5f), fontSize = 11.sp)
        }
    }
}

@Composable
fun AdminActionRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(color.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Medium, fontSize = 13.sp)
            Text(subtitle, fontSize = 11.sp, color = Color.Gray)
        }
        IconButton(onClick = onClick) {
            Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}

@Composable
fun ResourceStatCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(10.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp)) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(title, fontSize = 10.sp, color = Color.Gray)
        }
    }
}
