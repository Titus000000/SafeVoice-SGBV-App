package com.example.sgbvproject

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val purple = Color(0xFF7C3AED)
    val tips = listOf(
        "Trust your instincts. If something feels wrong, it probably is.",
        "Create a safety plan with trusted people.",
        "You are not alone. Help is available 24/7.",
        "Document incidents with dates and details.",
        "Reach out to a trusted friend or family member."
    )
    var tipIndex by remember { mutableStateOf(0) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("emergency") },
                containerColor = Color(0xFFEF4444),
                shape = CircleShape
            ) {
                Icon(Icons.Filled.Phone, contentDescription = "Emergency", tint = Color.White)
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Filled.Home, null) }, label = { Text("Home") })
                NavigationBarItem(selected = false, onClick = { navController.navigate("report") }, icon = { Icon(Icons.Filled.Description, null) }, label = { Text("Report") })
                NavigationBarItem(selected = false, onClick = { navController.navigate("help") }, icon = { Icon(Icons.Filled.HeartBroken, null) }, label = { Text("Help") })
                NavigationBarItem(selected = false, onClick = { navController.navigate("learn") }, icon = { Icon(Icons.Filled.School, null) }, label = { Text("Learn") })
                NavigationBarItem(selected = false, onClick = { navController.navigate("login") }, icon = { Icon(Icons.Filled.AdminPanelSettings, null) }, label = { Text("Admin") })
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFF5F3FF)).padding(16.dp)) {
                Column {
                    Text("SafeVoice", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = purple)
                    Text("Your safety matters", fontSize = 12.sp, color = Color.Gray)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                QuickCard("Report", Icons.Filled.Description, Color(0xFFF3E8FF), purple, Modifier.weight(1f)) { navController.navigate("report") }
                QuickCard("Resources", Icons.Filled.Healing, Color(0xFFECFDF5), Color(0xFF059669), Modifier.weight(1f)) { navController.navigate("help") }
                QuickCard("Learn", Icons.Filled.School, Color(0xFFFFFBEB), Color(0xFFD97706), Modifier.weight(1f)) { navController.navigate("learn") }
                QuickCard("Emergency", Icons.Filled.People, Color(0xFFFFEBEB), Color(0xFFEF4444), Modifier.weight(1f)) { navController.navigate("emergency") }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F3FF)), shape = RoundedCornerShape(12.dp)) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = purple, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Safety Tip", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text(tips[tipIndex], fontSize = 12.sp, color = Color.Gray)
                    }
                    IconButton(onClick = { tipIndex = (tipIndex + 1) % tips.size }) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Next tip", tint = purple, modifier = Modifier.size(16.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Emergency Hotlines", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.AccessTime, contentDescription = null, tint = purple, modifier = Modifier.size(14.dp))
                    Text(" 24/7", fontSize = 12.sp, color = purple)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            listOf(
                Triple("SGBV Hotline (GVRC)", "0800720900", Icons.Filled.Phone),
                Triple("Nairobi Women Hospital", "0900720150", Icons.Filled.LocalHospital),
                Triple("Emergency Services", "999", Icons.Filled.Warning)
            ).forEach { (name, number, icon) ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp).clickable {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
                        context.startActivity(intent)
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFF5F3FF)), contentAlignment = Alignment.Center) {
                            Icon(icon, contentDescription = null, tint = purple, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(name, fontWeight = FontWeight.Medium, fontSize = 13.sp)
                            Text(number, fontSize = 12.sp, color = Color.Gray)
                        }
                        Icon(Icons.Filled.Phone, contentDescription = null, tint = purple, modifier = Modifier.size(16.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp).clickable { navController.navigate("report") },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = purple)
            ) {
                Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("Report an Incident", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 15.sp)
                        Text("Confidential & secure reporting", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                    Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = Color.White)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Your safety matters. Every voice counts.", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.align(Alignment.CenterHorizontally))
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun QuickCard(label: String, icon: ImageVector, bg: Color, iconColor: Color, modifier: Modifier, onClick: () -> Unit) {
    Card(modifier = modifier.clickable { onClick() }, shape = RoundedCornerShape(10.dp), colors = CardDefaults.cardColors(containerColor = bg), elevation = CardDefaults.cardElevation(0.dp)) {
        Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = label, tint = iconColor, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(label, fontSize = 10.sp, color = iconColor, fontWeight = FontWeight.Medium)
        }
    }
}
