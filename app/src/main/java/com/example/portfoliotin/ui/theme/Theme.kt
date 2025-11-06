package com.example.portfoliotin.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary   = Color(0xFF78A6FF),
    secondary = Color(0xFFA491FF),
    background= Color(0xFF0B1220),
    surface   = Color(0xFF111827),
    onSurface = Color(0xFFE5E7EB),
)

private val LightColorScheme = lightColorScheme(
    primary   = Color(0xFF3F8CFF),   // xanh
    secondary = Color(0xFF7C4DFF),   // tím
    background= Color(0xFFF6F7FB),
    surface   = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
)

@Composable
fun PortfolioTinTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Để màu không bị đổi bởi Material You, để false (có thể bật true nếu bạn muốn theo wallpaper)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
