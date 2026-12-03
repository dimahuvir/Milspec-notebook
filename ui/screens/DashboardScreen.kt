package com.devnotebook.milspec.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devnotebook.milspec.ui.components.MilGridBackground
import com.devnotebook.milspec.ui.components.MilStatusBar
import com.devnotebook.milspec.ui.theme.*
import com.devnotebook.milspec.vm.NoteViewModel

@Composable
fun DashboardScreen(vm: NoteViewModel) {
    Box(Modifier.fillMaxSize().background(ODGreen)) {
        MilGridBackground()
        Column(Modifier.fillMaxSize()) {
            MilStatusBar(text = "OP // ONLINE // BAT 87% // NET:ON")
            Spacer(Modifier.height(12.dp))
            Text(
                "ГЛАВНЫЙ ТЕРМИНАЛ",
                color = StencilYellow,
                style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                "Спринт 0: каркас развёрнут.\nДалее: CRUD заметок.",
                color = Sand,
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
