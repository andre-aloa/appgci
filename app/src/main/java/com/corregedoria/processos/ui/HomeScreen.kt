package com.corregedoria.processos.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onAdd: () -> Unit, onList: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        Text("Sistema Correicional", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onAdd) { Text("Novo Processo") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onList) { Text("Listar Processos") }
    }
}