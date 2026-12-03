package com.devnotebook.milspec.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devnotebook.milspec.ui.theme.*
import com.devnotebook.milspec.vm.NoteViewModel

@Composable
fun ArchiveScreen(vm: NoteViewModel) {
    val notes by vm.notes.collectAsState()
    val query by vm.query.collectAsState()

    Column(Modifier.fillMaxSize().background(ODGreen).padding(16.dp)) {
        Text("АРХИВ", style = MaterialTheme.typography.headlineMedium, color = StencilYellow)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { vm.setQuery(it) },
            label = { Text("ПОИСК") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Sand, unfocusedTextColor = Sand,
                focusedBorderColor = StencilYellow, unfocusedBorderColor = Sand.copy(alpha = 0.4f),
                focusedLabelColor = StencilYellow, unfocusedLabelColor = Sand.copy(alpha = 0.6f)
            )
        )
        Spacer(Modifier.height(12.dp))
        if (notes.isEmpty()) {
            Text("Пусто. Ни одной записи.", color = Sand, style = MaterialTheme.typography.bodyMedium)
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(notes) { n ->
                    Card(colors = CardDefaults.cardColors(containerColor = Gunmetal)) {
                        Column(Modifier.padding(12.dp)) {
                            Text("[${n.serial}] ${n.title}", color = Sand, style = MaterialTheme.typography.titleMedium)
                            Text("${n.type} · P${n.priority} · ${n.status}", color = StencilYellow, style = MaterialTheme.typography.labelSmall)
                            if (n.body.isNotBlank()) Text(n.body, color = Sand.copy(alpha = 0.85f), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
