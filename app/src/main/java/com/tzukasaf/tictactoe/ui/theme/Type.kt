package com.tzukasaf.tictactoe.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.tzukasaf.tictactoe.R

// Rubik has Latin and Hebrew letters, so both languages look the same. One file holds every weight.
@OptIn(ExperimentalTextApi::class)
private val Rubik = FontFamily(
    Font(R.font.rubik, FontWeight.Medium, variationSettings = FontVariation.Settings(FontVariation.weight(500))),
    Font(R.font.rubik, FontWeight.Bold, variationSettings = FontVariation.Settings(FontVariation.weight(700))),
)

private val Default = Typography()

/** The two text styles this app uses: the status line and the button. The rest stay Material's own. */
val AppTypography = Typography(
    displaySmall = Default.displaySmall.copy(fontFamily = Rubik, fontWeight = FontWeight.Bold),
    titleMedium = Default.titleMedium.copy(fontFamily = Rubik, fontWeight = FontWeight.Medium),
)
