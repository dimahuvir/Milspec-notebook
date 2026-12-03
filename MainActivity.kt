package com.devnotebook.milspec

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.devnotebook.milspec.ui.nav.AppNav
import com.devnotebook.milspec.ui.theme.MilSpecTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MilSpecTheme {
                AppNav()
            }
        }
    }
}
