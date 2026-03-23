package com.example.sgbvproject

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun AdminLoginScreen(navController: NavController, adminDao: AdminDao) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Admin Login", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Username") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            scope.launch {
                val admin = adminDao.login(username, password)
                if (admin != null) {
                    AdminSession.login(admin)
                    navController.navigate("admin")
                } else {
                    errorMessage = "Invalid credentials"
                }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Login")
        }

        errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
