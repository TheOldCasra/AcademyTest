package it.beatcode.academytest.ui.theme

import androidx.compose.ui.graphics.Color

// Material 3 tonal palette, hand-authored from a deep teal seed (#006A6B)
// following the standard M3 role convention (primary/onPrimary/
// primaryContainer/...). On API 31+ this is overridden by dynamic color
// (see Theme.kt) which is the more "correct" Material You expression for
// a real device - this palette is the deliberate fallback for API 26-30
// and for anyone with dynamic color turned off.

val md_theme_light_primary = Color(0xFF006A6B)
val md_theme_light_onPrimary = Color(0xFFFFFFFF)
val md_theme_light_primaryContainer = Color(0xFF6FF7F6)
val md_theme_light_onPrimaryContainer = Color(0xFF002020)
val md_theme_light_secondary = Color(0xFF4A6363)
val md_theme_light_onSecondary = Color(0xFFFFFFFF)
val md_theme_light_secondaryContainer = Color(0xFFCCE8E7)
val md_theme_light_onSecondaryContainer = Color(0xFF051F1F)
val md_theme_light_tertiary = Color(0xFF4B607C)
val md_theme_light_onTertiary = Color(0xFFFFFFFF)
val md_theme_light_tertiaryContainer = Color(0xFFD3E4FF)
val md_theme_light_onTertiaryContainer = Color(0xFF041C35)
val md_theme_light_error = Color(0xFFBA1A1A)
val md_theme_light_onError = Color(0xFFFFFFFF)
val md_theme_light_errorContainer = Color(0xFFFFDAD6)
val md_theme_light_onErrorContainer = Color(0xFF410002)
val md_theme_light_background = Color(0xFFFAFDFC)
val md_theme_light_onBackground = Color(0xFF191C1C)
val md_theme_light_surface = Color(0xFFFAFDFC)
val md_theme_light_onSurface = Color(0xFF191C1C)
val md_theme_light_surfaceVariant = Color(0xFFDAE5E4)
val md_theme_light_onSurfaceVariant = Color(0xFF3F4948)
val md_theme_light_outline = Color(0xFF6F7979)

val md_theme_dark_primary = Color(0xFF4DDADA)
val md_theme_dark_onPrimary = Color(0xFF003737)
val md_theme_dark_primaryContainer = Color(0xFF004F50)
val md_theme_dark_onPrimaryContainer = Color(0xFF6FF7F6)
val md_theme_dark_secondary = Color(0xFFB0CCCB)
val md_theme_dark_onSecondary = Color(0xFF1B3534)
val md_theme_dark_secondaryContainer = Color(0xFF324B4B)
val md_theme_dark_onSecondaryContainer = Color(0xFFCCE8E7)
val md_theme_dark_tertiary = Color(0xFFB3C8E8)
val md_theme_dark_onTertiary = Color(0xFF1D314A)
val md_theme_dark_tertiaryContainer = Color(0xFF334761)
val md_theme_dark_onTertiaryContainer = Color(0xFFD3E4FF)
val md_theme_dark_error = Color(0xFFFFB4AB)
val md_theme_dark_onError = Color(0xFF690005)
val md_theme_dark_errorContainer = Color(0xFF93000A)
val md_theme_dark_onErrorContainer = Color(0xFFFFDAD6)
val md_theme_dark_background = Color(0xFF191C1C)
val md_theme_dark_onBackground = Color(0xFFE0E3E2)
val md_theme_dark_surface = Color(0xFF191C1C)
val md_theme_dark_onSurface = Color(0xFFE0E3E2)
val md_theme_dark_surfaceVariant = Color(0xFF3F4948)
val md_theme_dark_onSurfaceVariant = Color(0xFFBEC9C8)
val md_theme_dark_outline = Color(0xFF899393)

/**
 * Fixed accent used specifically for the favourite star, independent of the
 * brand/tonal palette above - matching the iOS source's use of the system
 * `.yellow` for the same purpose. "Favourited" is a strong enough UI
 * convention on its own that it deliberately does not follow the theme's
 * primary color.
 */
val FavoriteGold = Color(0xFFF9A825)
