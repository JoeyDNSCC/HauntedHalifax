package com.example.hauntedhalifax.ui.theme

import androidx.compose.ui.graphics.Color

// DEFAULTS - KEEP FOR TROUBLESHOOTING
//val Purple80 = Color(0xFFD0BCFF)
//val PurpleGrey80 = Color(0xFFCCC2DC)
//val Pink80 = Color(0xFFEFB8C8)
//
//val Purple40 = Color(0xFF6650a4)
//val PurpleGrey40 = Color(0xFF625b71)
//val Pink40 = Color(0xFF7D5260)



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