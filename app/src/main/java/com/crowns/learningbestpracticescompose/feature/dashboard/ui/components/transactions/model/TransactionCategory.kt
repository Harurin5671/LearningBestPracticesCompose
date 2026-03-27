package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.transactions.model

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Flight
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Subscriptions
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.ui.graphics.vector.ImageVector
import com.crowns.learningbestpracticescompose.R

enum class TransactionCategory(
    val icon: ImageVector,
    @param:StringRes val labelRes: Int,
) {
    // 🛍️ Compras
    SHOPPING(
        icon = Icons.Outlined.ShoppingBag,
        labelRes = R.string.transaction_category_shopping
    ),
    // 💼 Ingresos
    INCOME(
        icon = Icons.Outlined.WorkOutline,
        labelRes = R.string.transaction_category_income
    ),
    // 🍽️ Comida
    DINING(
        icon = Icons.Default.Restaurant,
        labelRes = R.string.transaction_category_dining
    ),
    // 🚗 Transporte
    TRANSPORT(
        icon = Icons.Outlined.DirectionsCar,
        labelRes = R.string.transaction_category_transport
    ),
    // 🎬 Entretenimiento
    ENTERTAINMENT(
        icon = Icons.Outlined.Subscriptions,
        labelRes = R.string.transaction_category_entertainment
    ),
    // 🏠 Hogar
    HOME(
        icon = Icons.Outlined.Home,
        labelRes = R.string.transaction_category_home
    ),
    // 💊 Salud
    HEALTH(
        icon = Icons.Outlined.HealthAndSafety,
        labelRes = R.string.transaction_category_health
    ),
    // 📚 Educación
    EDUCATION(
        icon = Icons.Outlined.School,
        labelRes = R.string.transaction_category_education
    ),
    // ✈️ Viajes
    TRAVEL(
        icon = Icons.Outlined.Flight,
        labelRes = R.string.transaction_category_travel
    ),
    // 💡 Servicios
    UTILITIES(
        icon = Icons.Outlined.Bolt,
        labelRes = R.string.transaction_category_utilities
    ),
    // ❓ Otros
    OTHER(
        icon = Icons.Outlined.MoreHoriz,
        labelRes = R.string.transaction_category_other
    )
}