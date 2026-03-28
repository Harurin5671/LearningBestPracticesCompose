package com.crowns.learningbestpracticescompose.core.navigation

sealed class ActiveSheet {
    data object None : ActiveSheet()
    data object AddTransaction : ActiveSheet()
    data object AddVault : ActiveSheet()
}