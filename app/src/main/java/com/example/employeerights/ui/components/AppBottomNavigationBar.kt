package com.example.employeerights.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
private val BottomNavItemTouchWidth = 96.dp
private val BottomNavItemTouchHeight = 52.dp

sealed class BottomNavRoute(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val activeIcon: ImageVector
) {
    object Home : BottomNavRoute(
        "home",
        "الرئيسية",
        Icons.Outlined.Home,
        Icons.Filled.Home
    )

    object Details : BottomNavRoute(
        "details",
        "الدليل",
        Icons.Outlined.MenuBook,
        Icons.Filled.MenuBook
    )

    object Calculator : BottomNavRoute(
        "calculator",
        "الحاسبة",
        Icons.Outlined.Calculate,
        Icons.Filled.Calculate
    )
}

@Composable
fun AppBottomNavigationBar(
    navController: NavController,
    currentRoute: String?
) {
    val tabs = listOf(
        BottomNavRoute.Home,
        BottomNavRoute.Details,
        BottomNavRoute.Calculator
    )


    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = com.example.employeerights.ui.AppColors.surface,
        shadowElevation = 12.dp,
        shape = RoundedCornerShape(
            topStart = 12.dp,
            topEnd = 12.dp
        )
    ) {
        CompositionLocalProvider(
            LocalLayoutDirection provides LayoutDirection.Ltr
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                tabs.forEach { screen ->

                    val isActive = currentRoute == screen.route

                    BottomNavItem(
                        icon = if (isActive) screen.activeIcon else screen.icon,
                        label = screen.title,
                        isActive = isActive,
                        onClick = {

                            if (currentRoute == screen.route) return@BottomNavItem

                            navController.navigate(screen.route) {

                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }

                                launchSingleTop = true

                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    icon: ImageVector,
    label: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor =
        if (isActive)
            com.example.employeerights.ui.AppColors.secondaryContainer.copy(alpha = 0.15f)
        else
            Color.Transparent

    val contentColor =
        if (isActive)
            com.example.employeerights.ui.AppColors.secondary
        else
            com.example.employeerights.ui.AppColors.onSurfaceVariant

    Column(
        modifier = Modifier
            .width(BottomNavItemTouchWidth)
            .height(BottomNavItemTouchHeight)
            .background(
                backgroundColor,
                RoundedCornerShape(12.dp)
            )
            .clickable(
                interactionSource = remember {
                    MutableInteractionSource()
                },
                indication = ripple(
                    color = Color.LightGray
                ),
                onClick = onClick
            )
            .padding(
                horizontal = 8.dp,
                vertical = 4.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor
        )
    }
}