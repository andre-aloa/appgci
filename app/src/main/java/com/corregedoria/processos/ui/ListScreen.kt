package com.corregedoria.processos.ui

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.lazy.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.corregedoria.processos.data.AppDatabase

@Composable
fun ListScreen() {
    val dao = AppDatabase.get(LocalContext.current).dao()
    val list by dao.listAll().collectAsState(initial = emptyList())

    LazyColumn {
        items(list) {
            ListItem(
                headlineContent = { Text(it.numero) },
                supportingContent = { Text("${it.tipo} - ${it.status}") }
            )
        }
    }
}