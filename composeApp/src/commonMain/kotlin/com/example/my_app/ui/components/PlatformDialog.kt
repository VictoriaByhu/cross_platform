package com.example.my_app.ui.components
import androidx.compose.runtime.Composable


@Composable
expect fun PlatformDialog(
    onDismissRequest: () -> Unit,
    title: String,
    content: @Composable () -> Unit
)