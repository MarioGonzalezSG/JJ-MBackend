package com.jjm.frontend.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import com.jjm.frontend.data.model.LoginRequest
import com.jjm.frontend.data.remote.RetrofitInstance

@Composable
fun LoginScreen() {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "JJM Academic",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                scope.launch {

                    try {

                        val response = RetrofitInstance.api.login(
                            LoginRequest(
                                email = email,
                                password = password
                            )
                        )

                        if (response.isSuccessful) {

                            mensaje =
                                response.body()?.message
                                    ?: "Login exitoso"

                        } else {

                            mensaje =
                                "Error ${response.code()}"
                        }

                    } catch (e: Exception) {

                        mensaje =
                            "No se pudo conectar al servidor"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Iniciar sesión")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = mensaje
        )
    }
}