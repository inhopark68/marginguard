package com.marginguard.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val label: String,
    val route: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem("홈", AppRoute.Main.route, Icons.Default.Home),
    BottomNavItem("전략", AppRoute.StrategyList.route, Icons.Default.List),
    BottomNavItem("히스토리", AppRoute.AlertHistory.route, Icons.Default.History),
    BottomNavItem("설정", AppRoute.Settings.route, Icons.Default.Settings)
)
