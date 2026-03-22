package com.crowns.learningbestpracticescompose.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

/**
 * Obsidian Ledger Theme
 * 
 * Following the philosophy of "The Obsidian Ledger":
 * - Tonal Layering instead of borders.
 * - Deep nocturnal foundation.
 * - Editorial typography with Plus Jakarta Sans.
 */
private val ObsidianColorScheme = darkColorScheme(
    primary = PrimaryMain,
    onPrimary = TextPrimary,
    primaryContainer = PrimaryMain,
    onPrimaryContainer = TextPrimary,
    
    secondary = SecondaryEmerald,
    onSecondary = ObsidianBackground,
    
    tertiary = TertiaryCoral,
    onTertiary = TextPrimary,
    
    background = ObsidianBackground,
    onBackground = TextPrimary,
    
    surface = ObsidianBackground,
    onSurface = TextPrimary,
    
    surfaceVariant = SurfaceContainerLow,
    onSurfaceVariant = TextMetadata,
    
    outline = OutlineVariant,
    outlineVariant = OutlineVariant
)

@Composable
fun LearningBestPracticesComposeTheme(
    content: @Composable () -> Unit
) {
    // We provide our custom spacing through CompositionLocal
    CompositionLocalProvider(
        LocalSpacing provides Spacing()
    ) {
        MaterialTheme(
            colorScheme = ObsidianColorScheme,
            typography = Typography,
            content = content
        )
    }
}
