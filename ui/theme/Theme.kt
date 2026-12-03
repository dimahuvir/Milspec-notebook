package com.devnotebook.milspec.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MilColorScheme = darkColorScheme(
    primary = StencilYellow,
    onPrimary = Gunmetal,
    secondary = FieldKhaki,
    onSecondary = Gunmetal,
    background = ODGreen,
    onBackground = Sand,
    surface = Gunmetal,
    onSurface = FieldKhaki,
    surfaceVariant = CamoAccent,
    onSurfaceVariant = Sand,
    error = AlertRed,
    onError = Sand
)

@Composable
fun MilSpecTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MilColorScheme,
        typography = MilTypography,
        shapes = MilShapes,
        content = content
    )
}
