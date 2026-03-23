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
fun ChangePasswordScreen(navController: NavController, adminDao: AdminDao) {
    var username by remember { mutableStateOf("admin") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    fun isStrong(password: String): Boolean {
        return password.length >= 6 && password.any { it.isDigit() }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Change Password", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(value = newPassword, onValueChange = { newPassword = it }, label = { Text("New Password") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, label = { Text("Confirm Password") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            scope.launch {
                if (newPassword == confirmPassword && newPassword.isNotBlank()) {
                    if (isStrong(newPassword)) {
                        adminDao.changePassword(username, newPassword)
                        message = "Password updated successfully"
                    } else {
                        message = "Password too weak (min 6 chars, must include a number)"
                    }
                } else {
                    message = "Passwords do not match"
                }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Update Password")
        }

        message?.let { Text(it, color = MaterialTheme.colorScheme.primary) }

        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}
