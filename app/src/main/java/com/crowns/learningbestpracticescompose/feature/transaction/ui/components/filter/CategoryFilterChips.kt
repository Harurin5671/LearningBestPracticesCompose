package com.crowns.learningbestpracticescompose.feature.transaction.ui.components.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.feature.transaction.domain.model.TransactionFilter

@Composable
fun CategoryFilterChips(
    selected: TransactionFilter,
    onSelected: (TransactionFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 2.dp)
    ) {
        items(
            items = TransactionFilter.entries,
            key = { it.name }
        ) { filter ->
            TransactionFilterChip(
                filter = filter,
                isSelected = filter == selected,
                onClick = { onSelected(filter) }
            )
        }
    }
}

@Composable
private fun TransactionFilterChip(
    filter: TransactionFilter,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = {
            AppText(
                textResId = filter.labelRes,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(10.dp)
            )
        },
        modifier = modifier.height(40.dp),
        shape = CircleShape,                              // 👈 rounded-full
        colors = FilterChipDefaults.filterChipColors(
            // 🔵 Estado INACTIVO
            containerColor = Color(0xFF181C22),
            labelColor = Color(0xFFCCC3D8),

            // ✅ Estado ACTIVO (selected)
            selectedContainerColor = Color(0xFFD2BBFF),
            selectedLabelColor = Color(0xFF3F008E),

            // 🚫 sin icono de check cuando está seleccionado
            selectedLeadingIconColor = Color.Transparent
        ),
        border = null,                                   // 👈 sin borde, igual al diseño HTML
        elevation = FilterChipDefaults.filterChipElevation(
            elevation = 0.dp,
            pressedElevation = 0.dp
        )
    )
}