package com.crowns.learningbestpracticescompose.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.core.ui.theme.LocalSpacing
import com.crowns.learningbestpracticescompose.core.ui.theme.PrimaryLight
import com.crowns.learningbestpracticescompose.core.ui.theme.PrimaryMain

/**
 * ObsidianCard: Implementation of "Tonal Layering".
 * No borders. Uses SurfaceContainerLow (surfaceVariant) for grouping.
 */
@Composable
fun ObsidianCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    content: @Composable ColumnScope.() -> Unit
) {
    val spacing = LocalSpacing.current
    Surface(
        modifier = modifier,
        color = containerColor,
        shape = RoundedCornerShape(24.dp) // rounded-xl
    ) {
        Column(
            modifier = Modifier.padding(spacing.medium),
            content = content
        )
    }
}

/**
 * ObsidianButton: Jewel-toned gradient button.
 * Uses linear gradient from 135 degrees.
 */
@Composable
fun ObsidianButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val gradient = Brush.linearGradient(
        colors = listOf(PrimaryLight, PrimaryMain),
        // Approximate 135 degrees
        start = androidx.compose.ui.geometry.Offset(0f, 0f),
        end = androidx.compose.ui.geometry.Offset(1000f, 1000f)
    )

    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        shape = RoundedCornerShape(50), // rounded-full
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = Modifier
                .background(gradient)
                .padding(vertical = 16.dp, horizontal = 24.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
        }
    }
}
