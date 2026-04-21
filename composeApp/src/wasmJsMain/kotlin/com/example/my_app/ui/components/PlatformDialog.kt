package com.example.my_app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.window.Dialog

@Composable
actual fun PlatformDialog(
    onDismissRequest: () -> Unit,
    title: String,
    content: @Composable () -> Unit
) {
    Dialog(
        onDismissRequest = onDismissRequest
    ) {
        content()
    }
}