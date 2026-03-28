package com.crowns.learningbestpracticescompose.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.core.navigation.Destinations
import com.crowns.learningbestpracticescompose.core.ui.scaffold.NavItem
import com.crowns.learningbestpracticescompose.core.ui.scaffold.navItems
import com.crowns.learningbestpracticescompose.core.ui.theme.SecondaryEmerald

@Composable
fun BottomNavBar(
    selectedDestinations: Destinations,
    onTabSelected: (Destinations) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        navItems.forEach { item ->
            val selected = selectedDestinations == item.destination
            NavItemApp(
                modifier = Modifier.weight(1f),
                item = item,
                selected = selected,
                onClick = { onTabSelected(item.destination) }
            )
        }
    }
}

@Composable
private fun NavItemApp(
    modifier: Modifier = Modifier,
    item: NavItem,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(
                    bounded = true,
                    color = Color.Transparent
                ),
                onClick = onClick
            )
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = null,
            tint = if (selected) SecondaryEmerald
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
        AppText(
            textResId = item.labelRes,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) SecondaryEmerald
            else MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
        Box(
            modifier = Modifier
                .size(4.dp)
                .clip(CircleShape)
                .background(
                    if (selected) SecondaryEmerald
                    else Color.Transparent
                )
        )
    }
}
