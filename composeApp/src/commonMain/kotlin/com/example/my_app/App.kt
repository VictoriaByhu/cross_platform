package com.example.my_app

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.my_app.ui.screens.AppNavigation
import com.example.my_app.ui.screens.timePlanner.TimePlannerScreen
import com.example.my_app.ui.theme.AppTheme

@Composable
fun App(
    onOpenNewWindow: ((Boolean) -> Unit)? = null,
    startWithNavigation: Boolean = false
) {
    var showNavigationHub by remember(startWithNavigation) { mutableStateOf(startWithNavigation) }

    AppTheme {
        if (!showNavigationHub) {
            TimePlannerScreen(
                onOpenMainNavigation = {
                    if (onOpenNewWindow != null) {
                        onOpenNewWindow(true)
                    } else {
                        showNavigationHub = true
                    }
                }
            )
        } else {
            AppNavigation(
                onBack = {
                    showNavigationHub = false
                    onOpenNewWindow?.invoke(false)
                },
                showBackButton = !startWithNavigation
            )
        }
    }
}