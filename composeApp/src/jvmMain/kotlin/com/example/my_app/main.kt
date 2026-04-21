package com.example.my_app

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyShortcut
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    val windowStates = remember { mutableStateListOf(false) }

    if (windowStates.isEmpty()) {
        exitApplication()
    }

    windowStates.forEachIndexed { index, isNavigation ->
        Window(
            onCloseRequest = { windowStates.removeAt(index) },
            title = if (isNavigation) "Меню модулів" else "Світовий час",
        ) {

            MenuBar {
                Menu("") {
                    Item(
                        text = "Відкрити UI examples",
                        shortcut = KeyShortcut(Key.U, ctrl = true),
                        onClick = { windowStates.add(true) }
                    )
                    Separator()
                    Item(
                        text = "Вихід",
                        shortcut = KeyShortcut(Key.Q, ctrl = true),
                        onClick = { exitApplication() }
                    )
                }
            }


            App(
                startWithNavigation = isNavigation,
                onOpenNewWindow = { openNavigation -> windowStates.add(openNavigation) }
            )
        }
    }
}