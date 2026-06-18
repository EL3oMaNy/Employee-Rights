package com.example.employeerights.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.employeerights.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

val LocalDarkTheme = compositionLocalOf { false }
val LocalThemeToggle = compositionLocalOf<() -> Unit> { {} }
object AppColors {
    val background: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF0F172A) else Color(0xFFF8F9FB)

    val primary: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF8CB8F5) else Color(0xFF022448)

    val onPrimary: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF022448) else Color(0xFFffffff)

    val secondary: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF5C9CFF) else Color(0xFF0058be)

    val onSecondary: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF001840) else Color(0xFFffffff)

    val surface: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF111827) else Color(0xFFfaf9fc)

    val onSurface: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFFE2E8F0) else Color(0xFF1a1c1e)

    val surfaceVariant: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF334155) else Color(0xFFe3e2e6)

    val onSurfaceVariant: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFFCBD5E1) else Color(0xFF43474e)

    val surfaceContainerLow: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF0F172A) else Color(0xFFf4f3f7)

    val surfaceContainerHigh: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF1E293B) else Color(0xFFe9e7eb)

    val surfaceContainer: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF1E293B) else Color(0xFFeeedf1)

    val secondaryContainer: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF1D4ED8) else Color(0xFF2170e4)

    val onSecondaryContainer: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFFEFF6FF) else Color(0xFFfefcff)

    val outlineVariant: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFF475569) else Color(0xFFc4c6cf)

    val inverseSurface: Color
        @Composable get() = if (LocalDarkTheme.current) Color(0xFFF1F5F9) else Color(0xFF2f3033)
}
object AppSpacing {
    val xs = 4.dp
    val sm = 8.dp
    val md = 16.dp
    val lg = 24.dp
    val xl = 32.dp
    val xxl = 48.dp
    val marginMobile = 20.dp
}


val LemonadaFontFamily = FontFamily(
    Font(R.font.lemonada)
)

object AppTypography {
    val displayLg = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 30.sp, lineHeight = 42.sp, letterSpacing = (-0.02).sp, fontWeight = FontWeight.Bold)
    val headlineLg = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 24.sp, lineHeight = 34.sp, fontWeight = FontWeight.Bold)
    val headlineLgMobile = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 22.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold)
    val headlineMd = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold)
    val headlineMdMobile = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 18.sp, lineHeight = 26.sp, fontWeight = FontWeight.SemiBold)
    val bodyLg = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 18.sp, lineHeight = 30.sp, fontWeight = FontWeight.Normal)
    val bodyMd = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 16.sp, lineHeight = 26.sp, fontWeight = FontWeight.Normal)
    val bodySm = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 14.sp, lineHeight = 22.sp, fontWeight = FontWeight.Normal)
    val labelMd = TextStyle(fontFamily = LemonadaFontFamily, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.05.sp, fontWeight = FontWeight.SemiBold)
}