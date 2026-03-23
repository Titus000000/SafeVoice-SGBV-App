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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun EmergencyScreen(navController: NavController) {
    val context = LocalContext.current
    val red = Color(0xFFDC2626)

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFFFF5F5)).verticalScroll(rememberScrollState())) {
        Column(modifier = Modifier.fillMaxWidth().background(red).padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Column {
                    Text("Emergency", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Get help immediately", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(Color.White), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.Warning, contentDescription = null, tint = red, modifier = Modifier.size(28.dp))
                    Text("SOS", color = red, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Tap a number below to call for help", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
        }

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("Call for Help", fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(bottom = 8.dp))
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column {
                    EmergencyCallRow(Icons.Filled.Warning, "Emergency Services", "999 / 112", "999", Color(0xFFDC2626), context)
                    Divider(color = Color(0xFFF3F4F6))
                    EmergencyCallRow(Icons.Filled.Shield, "GVRC Hotline", "0800 720 900", "0800720900", Color(0xFF7C3AED), context)
                    Divider(color = Color(0xFFF3F4F6))
                    EmergencyCallRow(Icons.Filled.LocalHospital, "Nairobi Women Hospital", "0900 720 150", "0900720150", Color(0xFF059669), context)
                    Divider(color = Color(0xFFF3F4F6))
                    EmergencyCallRow(Icons.Filled.Favorite, "Kenya Red Cross", "1199", "1199", Color(0xFFEF4444), context)
                    Divider(color = Color(0xFFF3F4F6))
                    EmergencyCallRow(Icons.Filled.LocalPolice, "National Police", "999", "999", Color(0xFF3B82F6), context)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Trusted Contacts", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                TextButton(onClick = { navController.navigate("help") }) { Text("Find Help", color = Color(0xFF7C3AED)) }
            }
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.People, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(36.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("No trusted contacts added", color = Color.Gray, fontSize = 13.sp)
                    TextButton(onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0800720900"))
                        context.startActivity(intent)
                    }) {
                        Text("Call GVRC Hotline instead", color = Color(0xFF7C3AED), fontSize = 13.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Share Location — opens Google Maps
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFECFDF5)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.LocationOn, contentDescription = null, tint = Color(0xFF059669), modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Share Location", fontWeight = FontWeight.Medium, fontSize = 13.sp)
                        Text("Opens Google Maps to share", fontSize = 11.sp, color = Color.Gray)
                    }
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com"))
                            context.startActivity(intent)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFECFDF5)),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Filled.Share, contentDescription = null, tint = Color(0xFF059669), modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Share", color = Color(0xFF059669), fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB))) {
                Row(modifier = Modifier.padding(12.dp)) {
                    Icon(Icons.Filled.Info, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("If you are in immediate danger, call emergency services (999/112) directly. Your safety is the priority.", fontSize = 12.sp, color = Color(0xFF92400E))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun EmergencyCallRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, displayNumber: String, dialNumber: String, color: Color, context: android.content.Context) {
    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(color.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Medium, fontSize = 13.sp)
            Text(displayNumber, fontSize = 11.sp, color = Color.Gray)
        }
        IconButton(onClick = {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$dialNumber"))
            context.startActivity(intent)
        }) {
            Icon(Icons.Filled.Phone, contentDescription = null, tint = color)
        }
    }
}
