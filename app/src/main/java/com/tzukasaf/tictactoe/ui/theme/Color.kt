package com.tzukasaf.tictactoe.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The only file that writes Color(0x...). X is always primary (blue ink), O is always tertiary (red ink).

val LightColors = lightColorScheme(
    primary = Color(0xFF2F45C5),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE1FF),
    onPrimaryContainer = Color(0xFF0A1A6B),
    tertiary = Color(0xFFB83A14),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDBD0),
    onTertiaryContainer = Color(0xFF5A1500),
    background = Color(0xFFF3F5FB),
    onBackground = Color(0xFF171B26),
    surface = Color(0xFFF3F5FB),
    onSurface = Color(0xFF171B26),
    onSurfaceVariant = Color(0xFF4A5061),
    outline = Color(0xFF747B8E),
    outlineVariant = Color(0xFFBFC6DA),
)

val DarkColors = darkColorScheme(
    primary = Color(0xFFB4C0FF),
    onPrimary = Color(0xFF12247F),
    primaryContainer = Color(0xFF2B3C9E),
    onPrimaryContainer = Color(0xFFDEE1FF),
    tertiary = Color(0xFFFFB199),
    onTertiary = Color(0xFF5F1A03),
    tertiaryContainer = Color(0xFF7D2E12),
    onTertiaryContainer = Color(0xFFFFDBD0),
    background = Color(0xFF141824),
    onBackground = Color(0xFFE2E5F0),
    surface = Color(0xFF141824),
    onSurface = Color(0xFFE2E5F0),
    onSurfaceVariant = Color(0xFFC1C6D6),
    outline = Color(0xFF8B91A3),
    outlineVariant = Color(0xFF434A5E),
)
