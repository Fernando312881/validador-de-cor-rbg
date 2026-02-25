package com.example.quem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.example.quem.ui.theme.QuemTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuemTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        ColorPickerApp()
                    }
                }
            }
        }
    }
}




@Composable
fun ColorPickerApp() {
        val redChannel = remember { mutableStateOf("") }
        val greenChannel = remember { mutableStateOf("") }
        val blueChannel = remember { mutableStateOf("") }
        val displayColor = remember { mutableStateOf(Color.White) }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = "testador de cores RGB", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Insira 2 caracteres hexadecimais (0-9, A-F) para cada canal.")

        // Campos de Entrada
        ColorInputField("Canal Vermelho", redChannel)
        ColorInputField("Canal Verde", greenChannel)
        ColorInputField("Canal Azul", blueChannel)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (redChannel.value.length == 2 && greenChannel.value.length == 2 && blueChannel.value.length == 2) {
                val hexColor = "#${redChannel.value}${greenChannel.value}${blueChannel.value}"
                displayColor.value = Color(android.graphics.Color.parseColor(hexColor))
            }
        }) {
            Text("Criar Cor RGB")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(displayColor.value)
        )
    }
}
@Composable
fun ColorInputField(label: String, state: MutableState<String>) {
    OutlinedTextField(
        value = state.value,
        onValueChange = { newValue ->
            if (newValue.length <= 2) state.value = newValue
        },
        label = { Text(label) }
    )
}
