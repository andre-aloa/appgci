package com.corregedoria.processos.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.corregedoria.processos.data.*

@Composable
fun AddProcessScreen(onBack: () -> Unit) {

    var numero by remember { mutableStateOf("") }
    var interessado by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("PAD") }

    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val dao = AppDatabase.get(ctx).dao()

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(numero, { numero = it }, label = { Text("Número") })
        OutlinedTextField(interessado, { interessado = it }, label = { Text("Interessado") })

        Button(onClick = {
            scope.launch {
                dao.insert(
                    ProcessEntity(
                        numero = numero,
                        interessado = interessado,
                        tipo = tipo,
                        status = "AUTUADO",
                        dataAutuacao = System.currentTimeMillis(),
                        prazoFinal = System.currentTimeMillis() + 86400000L
                    )
                )
                onBack()
            }
        }) {
            Text("Salvar")
        }
    }
}