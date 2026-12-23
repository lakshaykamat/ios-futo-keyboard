package org.futo.inputmethod.latin.uix.theme.presets

import androidx.compose.ui.graphics.Color
import org.futo.inputmethod.latin.R
import org.futo.inputmethod.latin.uix.extendedDarkColorScheme
import org.futo.inputmethod.latin.uix.extendedLightColorScheme
import org.futo.inputmethod.latin.uix.theme.ThemeOption

private val darkScheme = extendedDarkColorScheme(
    primary=Color(0xFFC5D2FF),
    onPrimary=Color(0xFF17213A),
    primaryContainer=Color(0xFF28344F),
    onPrimaryContainer=Color(0xFFE8ECFF),
    secondary=Color(0xFFB9C0D2),
    onSecondary=Color(0xFF252A35),
    secondaryContainer=Color(0xFF252A33),
    onSecondaryContainer=Color(0xFFB9C0D2),
    tertiary=Color(0xFFC5D2FF),
    onTertiary=Color(0xFF26324B),
    tertiaryContainer=Color(0xFF35415C),
    onTertiaryContainer=Color(0xFFE0E6FF),
    error=Color(0xFFFA6060),
    onError=Color(0xFF663939),
    errorContainer=Color(0xFF732323),
    onErrorContainer=Color(0xFFFFD6D6),
    outline=Color(0xFF747987),
    outlineVariant=Color(0xFF30333B),
    surface=Color(0xFF000000),
    onSurface=Color(0xFFF0F0F4),
    onSurfaceVariant=Color(0xFFC0C2C9),
    surfaceContainerHighest=Color(0xFF34363D),
    shadow=Color(0xFF000000).copy(alpha = 0.7f),
    keyboardSurface=Color(0xFF000000),
    keyboardSurfaceDim=Color(0xFF000000),
    keyboardContainer=Color(0xFF4A4A4C),
    keyboardContainerVariant=Color(0xFF292929),
    onKeyboardContainer=Color(0xFFF0F0F4),
    keyboardPress=Color(0xFF626266),
    keyboardFade0=Color(0xFF000000),
    keyboardFade1=Color(0xFF000000),
    primaryTransparent=Color(0xFFC5D2FF).copy(alpha = 0.3f),
    onSurfaceTransparent=Color(0xFFF0F0F4).copy(alpha = 0.1f)
)

private val lightScheme = extendedLightColorScheme(
    primary=Color(0xFF4E6278),
    onPrimary=Color(0xFFFFFFFF),
    primaryContainer=Color(0xFFDCE5EF),
    onPrimaryContainer=Color(0xFF18242F),
    secondary=Color(0xFF536171),
    onSecondary=Color(0xFFFFFFFF),
    secondaryContainer=Color(0xFFE4E9EF),
    onSecondaryContainer=Color(0xFF29323B),
    tertiary=Color(0xFF536A7E),
    onTertiary=Color(0xFFFFFFFF),
    tertiaryContainer=Color(0xFFD8E4EC),
    onTertiaryContainer=Color(0xFF22313D),
    error=Color(0xFF991818),
    onError=Color(0xFFFFC7C7),
    errorContainer=Color(0xFFFFD6D6),
    onErrorContainer=Color(0xFF732323),
    outline=Color(0xFF737981),
    outlineVariant=Color(0xFFD5D8DE),
    surface=Color(0xFFF7F7F8),
    onSurface=Color(0xFF202126),
    onSurfaceVariant=Color(0xFF52545B),
    surfaceContainerHighest=Color(0xFFE0E2E6),
    shadow=Color(0xFF000000).copy(alpha = 0.7f),
    keyboardSurface=Color(0xFFE9EAED),
    keyboardSurfaceDim=Color(0xFFE1E2E5),
    keyboardContainer=Color(0xFFFFFFFF),
    keyboardContainerVariant=Color(0xFFF3F4F5),
    onKeyboardContainer=Color(0xFF202126),
    keyboardPress=Color(0xFFD7D9DD),
    keyboardFade0=Color(0xFFE9EAED),
    keyboardFade1=Color(0xFFE9EAED),
    primaryTransparent=Color(0xFF4E6278).copy(alpha = 0.3f),
    onSurfaceTransparent=Color(0xFF202126).copy(alpha = 0.1f),
)


val DefaultDarkScheme = ThemeOption(
    dynamic = false,
    key = "DefaultDarkScheme",
    name = R.string.theme_default_dark,
    available = { true }
) {
    darkScheme
}

val DefaultLightScheme = ThemeOption(
    dynamic = false,
    key = "DefaultLightScheme",
    name = R.string.theme_default_light,
    available = { true }
) {
    lightScheme
}
