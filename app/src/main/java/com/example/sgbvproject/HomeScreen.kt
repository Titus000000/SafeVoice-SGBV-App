package com.example.sgbvproject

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    val purple      = Color(0xFF7C3AED)
    val purpleLight = Color(0xFFF5F3FF)
    val white       = Color.White

    val tips = listOf(
        "Trust your instincts. If something feels wrong, it probably is.",
        "Tell a trusted friend or family member where you are going.",
        "Keep emergency numbers saved on your phone.",
        "You are not alone. Help is always available.",
        "Document any incidents with dates and details."
    )
    var tipIndex by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleLight)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Top Header ──
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(purple)
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            Column {
                Text("SafeVoice", color = white, fontWeight = FontWeight.Bold, fontSize = 26.sp)
                Text("Your safety matters", color = white.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }

        Spacer(Modifier.height(16.dp))

        // ── Quick Action Grid ──
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionCard("Report",    Icons.Filled.Description,  purple, white, Modifier.weight(1f)) { navController.navigate("report") }
            QuickActionCard("Resources", Icons.Filled.MedicalServices, purple, white, Modifier.weight(1f)) { navController.navigate("help") }
            QuickActionCard("Learn",     Icons.Filled.School,        purple, white, Modifier.weight(1f)) { navController.navigate("learn") }
            QuickActionCard("Emergency", Icons.Filled.Warning,       Color(0xFFDC2626), white, Modifier.weight(1f)) { navController.navigate("emergency") }
        }

        Spacer(Modifier.height(16.dp))

        // ── Safety Tip Card ──
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = white),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                Box(
                    modifier = Modifier.size(36.dp).clip(CircleShape).background(purple.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Lightbulb, null, tint = purple, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Safety Tip", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = purple)
                    Spacer(Modifier.height(4.dp))
                    Text(tips[tipIndex], fontSize = 13.sp, color = Color(0xFF374151), lineHeight = 20.sp)
                }
                IconButton(onClick = { tipIndex = (tipIndex + 1) % tips.size }) {
                    Icon(Icons.Filled.Refresh, null, tint = purple)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // ── Emergency Hotlines ──
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Emergency Hotlines", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1F2937))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.AccessTime, null, tint = purple, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text("24/7", fontSize = 12.sp, color = purple, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(Modifier.height(8.dp))

        listOf(
            Triple("SGBV Hotline (GVRC)", "0800720900",   Icons.Filled.Phone),
            Triple("Nairobi Women Hospital", "0800720150", Icons.Filled.LocalHospital),
            Triple("Emergency Services",  "999",           Icons.Filled.Warning)
        ).forEach { (name, number, icon) ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = white),
                elevation = CardDefaults.cardElevation(1.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(40.dp).clip(CircleShape).background(purple.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(icon, null, tint = purple, modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text(number, fontSize = 12.sp, color = Color.Gray)
                    }
                    Box(
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(purple),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Phone, null, tint = white, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // ── Bottom Nav ──
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = white),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                BottomNavItem(Icons.Filled.Home,             "Home",      purple, true)  {}
                BottomNavItem(Icons.Filled.School,           "Learn",     purple, false) { navController.navigate("learn") }
                BottomNavItem(Icons.Filled.AdminPanelSettings,"Admin",    purple, false) { navController.navigate("login") }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun QuickActionCard(
    label: String, icon: ImageVector,
    bgColor: Color, iconColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = iconColor, modifier = Modifier.size(28.dp))
            Spacer(Modifier.height(6.dp))
            Text(label, color = iconColor, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun BottomNavItem(
    icon: ImageVector, label: String,
    color: Color, selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable { onClick() }.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, null, tint = if (selected) color else Color.Gray, modifier = Modifier.size(22.dp))
        Text(label, fontSize = 10.sp, color = if (selected) color else Color.Gray)
    }
}
