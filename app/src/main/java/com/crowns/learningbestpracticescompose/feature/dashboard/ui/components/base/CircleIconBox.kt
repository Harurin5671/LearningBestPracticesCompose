package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun CircleIconBox(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    iconTint: Color = Color.White,  // 👈 hereda el color del contexto
    backgroundAlpha: Float? = null,               // 👈 null = sin alpha, lo mandas si lo necesitas
    backgroundColor: Color = iconTint,            // 👈 por defecto usa el color del icono
    boxSize: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    contentDescription: String? = null
) {
    // Si mandan alpha → aplica al backgroundColor
    // Si no           → usa el backgroundColor tal cual
    val resolvedBackground = backgroundAlpha
        ?.let { backgroundColor.copy(alpha = it) }
        ?: backgroundColor

    Box(
        modifier = modifier
            .size(boxSize)
            .clip(CircleShape)
            .background(resolvedBackground),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = iconTint,
            modifier = Modifier.size(iconSize)
        )
    }
}