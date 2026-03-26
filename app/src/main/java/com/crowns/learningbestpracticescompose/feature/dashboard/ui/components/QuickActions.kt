package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.theme.TextMetadata
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardCard
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.states.ActionButton

data class QuickAction(
    @StringRes val titleRes: Int,
    val icon: ImageVector,
    val iconTint: Color,
    val onClick: () -> Unit
)

@Composable
fun QuickActions(
    actions: List<QuickAction>,
    modifier: Modifier = Modifier,
) {
    DashboardCard(
        color = Color(0xFF181C22),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            AppText(
                textResId = R.string.dashboard_quick_actions_title, // "QUICK ACTIONS"
                fontWeight = FontWeight.Bold,
                color = TextMetadata
            )
            Spacer(Modifier.height(24.dp))
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                actions.forEach { action ->
                    QuickActionItem(action = action)
                }
            }
        }
    }
}

@Composable
fun QuickActionItem(
    action: QuickAction,
    modifier: Modifier = Modifier
) {
    DashboardCard(
        color = Color(0xFF1C2026),
        alignment = Alignment.TopStart,
        modifier = modifier
    ) {
        ActionButton(
            text = stringResource(id = action.titleRes),
            icon = action.icon,
            iconTint = action.iconTint,
            onClick = action.onClick
        )
    }
}