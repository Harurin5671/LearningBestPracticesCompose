package com.crowns.learningbestpracticescompose.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class Spacing(
    val none: Dp = 0.dp,
    val extraSmall: Dp = 4.dp,    // spacing-1
    val small: Dp = 8.dp,         // spacing-2
    val medium: Dp = 16.dp,        // spacing-4 (Internal padding)
    val large: Dp = 24.dp,         // spacing-6 (Section gaps / Card gaps)
    val extraLarge: Dp = 32.dp,    // spacing-8
    val displayGap: Dp = 48.dp
)

val LocalSpacing = staticCompositionLocalOf { Spacing() }
