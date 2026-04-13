package com.example.my_app

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.my_app.ui.screens.AppNavigation
import com.example.my_app.ui.theme.AppTheme

@Composable
@Preview
fun App() {
    AppTheme {
        AppNavigation()
    }
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    TODO("Not yet implemented")
}