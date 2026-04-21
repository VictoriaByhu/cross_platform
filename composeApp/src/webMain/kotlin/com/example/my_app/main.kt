package com.example.my_app

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import kotlin.js.ExperimentalWasmJsInterop
import kotlin.js.JsModule

@OptIn(ExperimentalWasmJsInterop::class)
@JsModule("@js-joda/timezone")
external object JsJodaTimeZoneModule
private val jsJodaTz = JsJodaTimeZoneModule

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(viewportContainerId = "ComposeTarget") {
        var isNavigationOpen by remember { mutableStateOf(false) }

        // Використовуємо Column, щоб кнопка була зверху, а контент під нею
        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))) {

            // Показуємо панель з кнопкою назад, тільки якщо ми всередині додатку
            if (isNavigationOpen) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { isNavigationOpen = false }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White // Або Color.Black залежно від теми
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }

            // Основний контент займає решту місця
            Box(modifier = Modifier.weight(1f)) {
                key(isNavigationOpen) {
                    App(
                        startWithNavigation = isNavigationOpen,
                        onOpenNewWindow = { isNavigationOpen = it }
                    )
                }
            }
        }
    }
}