package com.example.my_app

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.my_app.ui.screens.AppNavigation
import com.example.my_app.ui.screens.timePlanner.TimePlannerScreen
import com.example.my_app.ui.theme.AppTheme

@Composable
@Preview
fun App() {
    var showNavigationHub by remember { mutableStateOf(false) }
    AppTheme {
        if (!showNavigationHub) {
            // Показуємо ваш новий екран як головний
            TimePlannerScreen(
                onOpenMainNavigation = { showNavigationHub = true }
            )
        } else {
            // Коли натиснули кнопку — показуємо старий хаб навігації
            AppNavigation(
                onBack = { showNavigationHub = false } // Закрити меню і повернутися назад
            )
        }
    }
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    TODO("Not yet implemented")
}