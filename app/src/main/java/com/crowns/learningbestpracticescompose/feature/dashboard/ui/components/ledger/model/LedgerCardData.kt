package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.ledger.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.LeftBorder

data class LedgerCardData(
    @param:StringRes val labelRes: Int,
    val amount: String,
    val amountColor: Color,
    val subtitle: String,
    val cardColor: Color,
    val leftBorder: LeftBorder? = null
)
