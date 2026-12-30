package com.tracecraft.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val TraceCraftColors = lightColorScheme(
    primary = TraceBlue,
    onPrimary = Color.White,
    primaryContainer = TraceBlueTint,
    onPrimaryContainer = TraceBlueDark,
    secondary = Color(0xFF357A92),
    onSecondary = Color.White,
    background = TraceCanvas,
    onBackground = TraceInk,
    surface = Color.White,
    onSurface = TraceInk,
    surfaceVariant = Color(0xFFEDF2F8),
    onSurfaceVariant = TraceMuted,
    outline = TraceBorder,
)

private val TraceCraftTypography = Typography().let { defaults ->
    defaults.copy(
        displaySmall = defaults.displaySmall.copy(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 34.sp,
            lineHeight = 40.sp,
        ),
        headlineSmall = defaults.headlineSmall.copy(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
        ),
        titleLarge = defaults.titleLarge.copy(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.SemiBold,
        ),
        titleMedium = defaults.titleMedium.copy(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.SemiBold,
        ),
    )
}

@Composable
fun TraceCraftTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TraceCraftColors,
        typography = TraceCraftTypography,
        content = content,
    )
}
