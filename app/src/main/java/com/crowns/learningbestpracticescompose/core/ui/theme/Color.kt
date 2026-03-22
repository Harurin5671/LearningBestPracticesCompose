package com.crowns.learningbestpracticescompose.core.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Obsidian Ledger Design System - Color Palette
 */

// Foundation & Surfaces (Tonal Layering)
val ObsidianBackground = Color(0xFF10141A) // surface
val SurfaceContainerLow = Color(0xFF181C22) // sectioning
val SurfaceContainer = Color(0xFF1C2026) // hero / cards
val SurfaceContainerHigh = Color(0xFF262A31) // inner nested cards
val SurfaceContainerHighest = Color(0xFF32363D) 

// Accents
val PrimaryLight = Color(0xFFD2BBFF) // Gradient start
val PrimaryMain = Color(0xFF7C3AED)  // Gradient end
val SecondaryEmerald = Color(0xFF10B981) // Income
val SecondaryEmeraldGlow = Color(0xFF6FFBBE) // Accent glow
val TertiaryCoral = Color(0xFFEF4444) // Expense

// Text & Content
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFF8B949E)
val TextMetadata = Color(0xFFCCC3D8) // label-sm / on_surface_variant

// Utility
val OutlineVariant = Color(0xFF4A4455).copy(alpha = 0.15f) // Ghost border
