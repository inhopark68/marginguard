package com.marginguard.navigation

data class BottomNavItem(
    val route: String,
    val label: String
) {
    companion object {
        val items = listOf(
            BottomNavItem(AppRoute.PositionList.route, "포지션")
        )
    }
}