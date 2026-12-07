package com.example.hauntedhalifax.ui.theme

import androidx.compose.ui.graphics.Color




//COLOUR RULES
//Black for background. Navy Blue is primary, Purple is secondary, Light green is Accent Colour
//Normal "Goosebumps" mode
val BackgroundBlack = Color(0xFF09080D)
val NavyBlue = Color(0xFF151440)
val LightPurple = Color(0xFF402E83)
val LightGreen = Color(0xFF50BF58)

//Night "Halloween mode"
// Halloween Theme
val HalloweenBlack = Color(0xFF000000)
val HalloweenDarkGrey = Color(0xFF1A1A1A)
val HalloweenOrange = Color(0xFFFF7A00)

val GoosebumpsTheme = AppThemeColors(
    primary = NavyBlue,
    secondary = LightPurple,
    accent = LightGreen,
    background = BackgroundBlack
)

val HalloweenTheme = AppThemeColors(
    primary = HalloweenBlack,
    secondary = HalloweenDarkGrey,
    accent = HalloweenOrange,
    background = HalloweenBlack
)