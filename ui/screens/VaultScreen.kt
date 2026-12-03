package com.devnotebook.milspec.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.devnotebook.milspec.ui.theme.*

@Composable
fun VaultScreen() {
    Column(
        Modifier.fillMaxSize().background(ODGreen).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("ШИФР-ХРАНИЛИЩЕ", style = MaterialTheme.typography.headlineMedium, color = AlertRed, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Text(
            "СЕКРЕТНО\n\nРаздел будет защищён биометрией\nи SQLCipher. Реализация — Спринт 3.",
            color = Sand,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}
