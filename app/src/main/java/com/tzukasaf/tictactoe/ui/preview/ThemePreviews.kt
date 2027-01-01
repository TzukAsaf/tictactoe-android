package com.tzukasaf.tictactoe.ui.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/** The configurations the screen is checked in (SPEC.md, Look and feel). */
@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL)
@Preview(name = "Hebrew", locale = "iw")
@Preview(name = "Font 200%", fontScale = 2f)
@Preview(name = "Small phone", widthDp = 320, heightDp = 568)
@Preview(name = "Landscape", widthDp = 800, heightDp = 360)
annotation class ThemePreviews
