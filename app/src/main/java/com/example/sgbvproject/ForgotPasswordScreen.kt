package com.example.sgbvproject

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import com.example.sgbvproject.AdminDao

@Composable
fun ForgotPasswordScreen(navController: NavController, adminDao: AdminDao) {
    var message by remember { mutableStateOf<String?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        Text("Forgot Password", style = MaterialTheme.typography.titleLarge)

        Button(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth()) { Text("Reset Password") }

        message?.let { Text(it, color = MaterialTheme.colorScheme.primary) }

        Button(onClick = { navController.navigate("login") }) { Text("Back to Login") }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Confirm Reset") },
            text = { Text("Reset password back to 123456?") },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        adminDao.changePassword("admin", "123456")
                        message = "Password reset to default (123456)"
                        showDialog = false
                    }
                }) { Text("Yes") }
            },
            dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Cancel") } }
        )
    }
}
