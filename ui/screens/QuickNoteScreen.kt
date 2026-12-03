package com.devnotebook.milspec.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devnotebook.milspec.data.NoteType
import com.devnotebook.milspec.ui.theme.*
import com.devnotebook.milspec.vm.NoteViewModel

@Composable
fun QuickNoteScreen(vm: NoteViewModel) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(NoteType.NOTE) }
    var priority by remember { mutableStateOf(2) }

    Column(
        Modifier.fillMaxSize().background(ODGreen).padding(16.dp)
    ) {
        Text("БЫСТРАЯ ЗАМЕТКА", style = MaterialTheme.typography.headlineMedium, color = StencilYellow)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("ЗАГОЛОВОК") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Sand, unfocusedTextColor = Sand,
                focusedBorderColor = StencilYellow, unfocusedBorderColor = Sand.copy(alpha = 0.4f),
                focusedLabelColor = StencilYellow, unfocusedLabelColor = Sand.copy(alpha = 0.6f)
            )
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = body,
            onValueChange = { body = it },
            label = { Text("СОДЕРЖАНИЕ") },
            modifier = Modifier.fillMaxWidth().height(160.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Sand, unfocusedTextColor = Sand,
                focusedBorderColor = StencilYellow, unfocusedBorderColor = Sand.copy(alpha = 0.4f),
                focusedLabelColor = StencilYellow, unfocusedLabelColor = Sand.copy(alpha = 0.6f)
            )
        )
        Spacer(Modifier.height(12.dp))
        Row {
            NoteType.entries.forEach { t ->
                FilterChip(
                    selected = type == t,
                    onClick = { type = t },
                    label = { Text(t.name, color = if (type == t) Gunmetal else Sand) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StencilYellow,
                        containerColor = Gunmetal
                    )
                )
                Spacer(Modifier.width(6.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
        Row {
            (0..3).forEach { p ->
                FilterChip(
                    selected = priority == p,
                    onClick = { priority = p },
                    label = { Text("P$p", color = if (priority == p) Gunmetal else Sand) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StencilYellow,
                        containerColor = Gunmetal
                    )
                )
                Spacer(Modifier.width(6.dp))
            }
        }
        Spacer(Modifier.weight(1f))
        Button(
            onClick = {
                vm.createQuick(title, body, type, priority)
                title = ""; body = ""
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = StencilYellow, contentColor = Gunmetal)
        ) { Text("ОТПРАВИТЬ") }
    }
}
