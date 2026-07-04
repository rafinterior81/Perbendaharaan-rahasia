package com.example.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

object SufiThemeColors {
    var DivineGold by mutableStateOf(Color(0xFFE5C158))
    var MetallicGold by mutableStateOf(Color(0xFFD4AF37))
    var SoftGold by mutableStateOf(Color(0xFFCBB26A))
    var DeepEmerald by mutableStateOf(Color(0xFF041A12))
    var MysticalJade by mutableStateOf(Color(0xFF0A3326))
    var BrightJade by mutableStateOf(Color(0xFF144D3D))
    var GlowingGreen by mutableStateOf(Color(0xFF1BE19F))
    var TextMintWhite by mutableStateOf(Color(0xFFE2F1E5))
    var TextSoftSage by mutableStateOf(Color(0xFF9FBFA8))
    var TextDarkGreen by mutableStateOf(Color(0xFF03140E))
    var RedAccent by mutableStateOf(Color(0xFFE05252))
}

// Delegate top-level properties to SufiThemeColors to preserve source-compatibility across the app
val DivineGold: Color get() = SufiThemeColors.DivineGold
val MetallicGold: Color get() = SufiThemeColors.MetallicGold
val SoftGold: Color get() = SufiThemeColors.SoftGold
val DeepEmerald: Color get() = SufiThemeColors.DeepEmerald
val MysticalJade: Color get() = SufiThemeColors.MysticalJade
val BrightJade: Color get() = SufiThemeColors.BrightJade
val GlowingGreen: Color get() = SufiThemeColors.GlowingGreen
val TextMintWhite: Color get() = SufiThemeColors.TextMintWhite
val TextSoftSage: Color get() = SufiThemeColors.TextSoftSage
val TextDarkGreen: Color get() = SufiThemeColors.TextDarkGreen
val RedAccent: Color get() = SufiThemeColors.RedAccent

