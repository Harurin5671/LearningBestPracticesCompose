package com.crowns.learningbestpracticescompose.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Destinations: NavKey {
    @Serializable
    data object Dashboard : Destinations
    @Serializable
    data object Ledger : Destinations
    @Serializable
    data object Budget : Destinations
    @Serializable
    data object Vault : Destinations
    @Serializable
    data object Trends : Destinations
}