package com.example.sgbvproject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun ForgotPasswordScreen(navController: NavController, adminDao: AdminDao) {
    val purple = Color(0xFF7C3AED)
    var newPassword     by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var message         by remember { mutableStateOf<String?>(null) }
    var isSuccess       by remember { mutableStateOf(false) }
    var showConfirm     by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3FF))
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(purple)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, null, tint = Color.White)
                    }
                    Spacer(Modifier.weight(1f))
                }
                Box(
                    modifier = Modifier.size(56.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.LockReset, null, tint = Color.White, modifier = Modifier.size(30.dp))
                }
                Spacer(Modifier.height(10.dp))
                Text("Reset Password", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("Set a new admin password", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                if (isSuccess) {
                    // Success state
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier.size(56.dp).clip(CircleShape).background(Color(0xFFECFDF5)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.CheckCircle, null, tint = Color(0xFF059669), modifier = Modifier.size(32.dp))
                        }
                        Spacer(Modifier.height(12.dp))
                        Text("Password Reset!", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Your password has been updated successfully.", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { navController.navigate("login") { popUpTo("home") { inclusive = false } } },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = purple),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Filled.Login, null)
                            Spacer(Modifier.width(8.dp))
                            Text("Go to Login")
                        }
                    }
                } else {
                    Text("Create New Password", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Must be at least 6 characters with a number", fontSize = 12.sp, color = Color.Gray)
                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it; message = null },
                        label = { Text("New Password") },
                        leadingIcon = { Icon(Icons.Filled.Lock, null, tint = purple) },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = purple, focusedLabelColor = purple, cursorColor = purple)
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it; message = null },
                        label = { Text("Confirm New Password") },
                        leadingIcon = { Icon(Icons.Filled.LockOpen, null, tint = purple) },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = purple, focusedLabelColor = purple, cursorColor = purple)
                    )
                    Spacer(Modifier.height(8.dp))

                    // Password strength hint
                    if (newPassword.isNotEmpty()) {
                        val isStrong = newPassword.length >= 6 && newPassword.any { it.isDigit() }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (isStrong) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                                null,
                                tint = if (isStrong) Color(0xFF059669) else Color(0xFFEF4444),
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                if (isStrong) "Password is strong" else "Add numbers and make it 6+ chars",
                                fontSize = 11.sp,
                                color = if (isStrong) Color(0xFF059669) else Color(0xFFEF4444)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                    }

                    message?.let {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
                            shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Error, null, tint = Color(0xFFEF4444), modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(it, color = Color(0xFFEF4444), fontSize = 12.sp)
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                    }

                    Button(
                        onClick = { showConfirm = true },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = purple),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Filled.LockReset, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Reset Password", fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = purple)
                    ) {
                        Icon(Icons.Filled.ArrowBack, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Back to Login")
                    }
                }
            }
        }
    }

    // Confirmation dialog
    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            icon = { Icon(Icons.Filled.LockReset, null, tint = purple) },
            title = { Text("Confirm Reset") },
            text = { Text("Are you sure you want to reset the admin password?") },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirm = false
                        scope.launch {
                            when {
                                newPassword.isBlank() -> message = "Password cannot be empty"
                                newPassword != confirmPassword -> message = "Passwords do not match"
                                newPassword.length < 6 || !newPassword.any { it.isDigit() } ->
                                    message = "Password too weak (min 6 chars + a number)"
                                else -> {
                                    adminDao.changePassword("admin", newPassword)
                                    isSuccess = true
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = purple)
                ) { Text("Yes, Reset") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirm = false }) { Text("Cancel", color = purple) }
            }
        )
    }
}
