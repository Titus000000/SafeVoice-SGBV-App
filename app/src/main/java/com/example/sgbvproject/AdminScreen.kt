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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
private fun StatCard(
    title: String, value: String, sub: String,
    icon: ImageVector, color: Color, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier, shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(32.dp).clip(CircleShape)
                        .background(color.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = color, modifier = Modifier.size(16.dp))
                }
                Spacer(Modifier.width(8.dp))
                Text(title, fontSize = 11.sp, color = Color.Gray)
            }
            Spacer(Modifier.height(6.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(0xFF1F2937))
            Text(sub, fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Composable
private fun AdminActionRow(
    icon: ImageVector, title: String, subtitle: String,
    color: Color, onClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(36.dp).clip(RoundedCornerShape(8.dp))
                .background(color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            Text(subtitle, fontSize = 11.sp, color = Color.Gray)
        }
        IconButton(onClick = onClick) {
            Icon(Icons.Filled.ChevronRight, null, tint = Color.LightGray)
        }
    }
}

@Composable
private fun ResourceStatCard(
    label: String, count: String,
    icon: ImageVector, color: Color, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier, shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(36.dp).clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.height(6.dp))
            Text(count, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1F2937))
            Text(label, fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Composable
fun AdminScreen(navController: NavController, metricDao: AdminMetricDao) {
    val dark   = Color(0xFF1F2937)
    val purple = Color(0xFF7C3AED)

    val reports by FirestoreRepository.getAllReports().collectAsState(initial = emptyList())
    val totalCount     = reports.size
    val pendingCount   = reports.count { it.status == "pending" }
    val resolvedCount  = reports.count { it.status == "resolved" }
    val physicalCount  = reports.count { it.title == "Physical Violence" }
    val sexualCount    = reports.count { it.title == "Sexual Violence" }
    val emotionalCount = reports.count { it.title == "Emotional Abuse" }
    val harassCount    = reports.count { it.title == "Harassment" }
    val stalkCount     = reports.count { it.title == "Stalking" }
    val economicCount  = reports.count { it.title == "Economic Abuse" }
    val otherCount     = reports.count { it.title == "Other" }

    Scaffold(
        topBar = {
            Box(modifier = Modifier.fillMaxWidth().background(dark).padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Admin Dashboard", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("$totalCount reports in Firestore", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp)
                    }
                    Button(
                        onClick = { navController.navigate("admin") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.15f)),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Filled.Refresh, null, tint = Color.White, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Refresh", color = Color.White, fontSize = 12.sp)
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .background(Color(0xFFF9FAFB))
                .verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // ── Stat Cards ──
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Total Reports", "$totalCount", "All time", Icons.Filled.Description, Color(0xFF7C3AED), Modifier.weight(1f))
                StatCard("Anonymous", "$totalCount", "100%", Icons.Filled.VisibilityOff, Color(0xFF3B82F6), Modifier.weight(1f))
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Pending", "$pendingCount", "Under review", Icons.Filled.HourglassEmpty, Color(0xFFF59E0B), Modifier.weight(1f))
                StatCard("Resolved", "$resolvedCount", "${if (totalCount > 0) resolvedCount * 100 / totalCount else 0}%", Icons.Filled.CheckCircle, Color(0xFF10B981), Modifier.weight(1f))
            }
            Spacer(Modifier.height(16.dp))

            if (totalCount > 0) {
                // ── Reports by Type ──
                Text("Reports by Type", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = dark)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        listOf(
                            Triple("Physical Violence", physicalCount,  Color(0xFFEF4444)),
                            Triple("Sexual Violence",   sexualCount,    Color(0xFF7C3AED)),
                            Triple("Emotional Abuse",   emotionalCount, Color(0xFFEC4899)),
                            Triple("Harassment",        harassCount,    Color(0xFFF59E0B)),
                            Triple("Stalking",          stalkCount,     Color(0xFF3B82F6)),
                            Triple("Economic Abuse",    economicCount,  Color(0xFF10B981)),
                            Triple("Other",             otherCount,     Color(0xFF6B7280))
                        ).filter { it.second > 0 }.forEach { (type, count, color) ->
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
                                Spacer(Modifier.width(8.dp))
                                Text(type, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp, modifier = Modifier.weight(1f))
                                Text("$count", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            LinearProgressIndicator(
                                progress = { if (totalCount > 0) count.toFloat() / totalCount else 0f },
                                modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                                color = color, trackColor = Color.White.copy(alpha = 0.1f)
                            )
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))

                // ── Recent Reports ──
                Text("Recent Reports", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                reports.take(10).forEach { report ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(1.dp)
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(36.dp).clip(CircleShape)
                                    .background(purple.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.Description, null, tint = purple, modifier = Modifier.size(18.dp))
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(report.title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text(
                                    java.text.SimpleDateFormat("dd MMM yyyy, HH:mm", java.util.Locale.getDefault())
                                        .format(java.util.Date(report.timestamp)),
                                    fontSize = 11.sp, color = Color.Gray
                                )
                                val locationLine = report.description.lines()
                                    .firstOrNull { it.startsWith("Location:") } ?: ""
                                if (locationLine.isNotEmpty())
                                    Text(locationLine, fontSize = 10.sp, color = Color.Gray)
                            }
                            Box(
                                modifier = Modifier.background(
                                    if (report.status == "resolved") Color(0xFFECFDF5) else Color(0xFFFFFBEB),
                                    RoundedCornerShape(6.dp)
                                ).padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    if (report.status == "resolved") "Resolved" else "Pending",
                                    fontSize = 10.sp,
                                    color = if (report.status == "resolved") Color(0xFF059669) else Color(0xFFD97706),
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))

            } else {
                // ── Empty State ──
                Card(
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Filled.Inbox, null, tint = Color.LightGray, modifier = Modifier.size(40.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("No reports in Firestore yet", color = Color.Gray, fontSize = 13.sp)
                        Text("Submit a report to see it here", color = Color.Gray, fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // ── Admin Actions ──
            Text("Admin Actions", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(8.dp))
            Card(
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(4.dp)) {
                    AdminActionRow(Icons.Filled.Lock, "Change Password", "Update your admin password", Color(0xFF7C3AED)) {
                        navController.navigate("changePassword")
                    }
                    HorizontalDivider(color = Color(0xFFF3F4F6))
                    AdminActionRow(Icons.Filled.LockOpen, "Forgot Password", "Reset to default password", Color(0xFF3B82F6)) {
                        navController.navigate("forgotPassword")
                    }
                    HorizontalDivider(color = Color(0xFFF3F4F6))
                    AdminActionRow(Icons.Filled.ExitToApp, "Logout", "Sign out of admin panel", Color(0xFFEF4444)) {
                        AdminSession.logout()
                        navController.navigate("login") { popUpTo("home") { inclusive = false } }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))

            // ── Support Resources ──
            Text("Support Resources", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ResourceStatCard("Hospitals", "3", Icons.Filled.LocalHospital, Color(0xFF059669), Modifier.weight(1f))
                ResourceStatCard("Shelters",  "1", Icons.Filled.Home,          Color(0xFFD97706), Modifier.weight(1f))
                ResourceStatCard("NGOs",      "2", Icons.Filled.People,        Color(0xFF3B82F6), Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}
