package com.crowns.learningbestpracticescompose.core.ex

import androidx.navigation3.runtime.NavBackStack
import com.crowns.learningbestpracticescompose.core.navigation.Destinations

fun NavBackStack<Destinations>.navigateTo(screen: Destinations) {
    add(screen)
}

fun NavBackStack<Destinations>.back() {
    if (isEmpty()) return
    removeLastOrNull()
}

fun NavBackStack<Destinations>.backTo(targetScreen: Destinations) {
    if (isEmpty()) return
    if (targetScreen !in this) return
    while (isNotEmpty() && last() != targetScreen) {
        removeLastOrNull()
    }
}