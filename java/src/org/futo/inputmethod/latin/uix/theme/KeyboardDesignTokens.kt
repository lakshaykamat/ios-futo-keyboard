package org.futo.inputmethod.latin.uix.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Shared presentation values for Compose surfaces around the keyboard. */
object KeyboardDesignTokens {
    val spaceXSmall = 4.dp
    val spaceSmall = 8.dp
    val spaceMedium = 16.dp
    val spaceLarge = 24.dp

    val shapeSmall = RoundedCornerShape(10.dp)
    val shapeMedium = RoundedCornerShape(16.dp)
    val shapeLarge = RoundedCornerShape(24.dp)

    const val pressDurationMillis = 70
    const val releaseDurationMillis = 150
    const val panelTransitionMillis = 190

    val shapes = Shapes(
        extraSmall = RoundedCornerShape(6.dp),
        small = shapeSmall,
        medium = shapeMedium,
        large = shapeLarge,
        extraLarge = RoundedCornerShape(28.dp)
    )
}
