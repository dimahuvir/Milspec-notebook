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
fun ReferenceScreen() {
    Column(Modifier.fillMaxSize().background(ODGreen).padding(16.dp)) {
        Text("СПРАВОЧНИК", style = MaterialTheme.typography.headlineMedium, color = StencilYellow)
        Spacer(Modifier.height(12.dp))
        Text("Будет наполнен: Git, SQL, HTTP, IDE hotkeys.", color = Sand, style = MaterialTheme.typography.bodyMedium)
    }
}
