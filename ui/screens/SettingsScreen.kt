package com.devnotebook.milspec.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devnotebook.milspec.ui.theme.*

@Composable
fun SettingsScreen() {
    Column(Modifier.fillMaxSize().background(ODGreen).padding(16.dp)) {
        Text("НАСТРОЙКИ", style = MaterialTheme.typography.headlineMedium, color = StencilYellow)
        Spacer(Modifier.height(12.dp))
        Text("Тема: FULL MIL-SPEC", color = Sand, style = MaterialTheme.typography.bodyMedium)
        Text("Звук: ВКЛ", color = Sand, style = MaterialTheme.typography.bodyMedium)
        Text("Вибро: ВКЛ", color = Sand, style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(12.dp))
        Text("v0.1.0 — Спринт 0", color = StencilYellow, style = MaterialTheme.typography.labelSmall)
    }
}
