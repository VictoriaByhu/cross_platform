package com.example.my_app.ui.screens.timepickerDialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.my_app.ui.theme.AppTheme


fun formatTime(hour: Int, minute: Int): String {
    val h = hour.toString().padStart(2, '0')
    val m = minute.toString().padStart(2, '0')
    return "$h:$m"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimepickerDialogScreen(
    onTimeAction: (String) -> Unit, // Наш стандартний колбек
) {
    var showDialDialog by remember { mutableStateOf(false) }
    var showInputDialog by remember { mutableStateOf(false) }

    var selectedDialTime by remember { mutableStateOf<String?>(null) }
    var selectedInputTime by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // ==========================================
        // 1. TIME PICKER (DIAL MODE)
        // ==========================================
        Text("1. Time Picker (Dial)", style = MaterialTheme.typography.titleMedium)

        Button(onClick = { showDialDialog = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Open Dial Picker")
        }

        Text(
            text = if (selectedDialTime != null) "Selected time: $selectedDialTime" else "No time selected",
            style = MaterialTheme.typography.bodyLarge
        )

        // ==========================================
        // 2. TIME INPUT (TEXT MODE)
        // ==========================================
        Spacer(modifier = Modifier.height(16.dp))
        Text("2. Time Input (Keyboard)", style = MaterialTheme.typography.titleMedium)

        Button(onClick = { showInputDialog = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Open Time Input")
        }

        Text(
            text = if (selectedInputTime != null) "Selected time: $selectedInputTime" else "No time selected",
            style = MaterialTheme.typography.bodyLarge
        )
    }

    // ==========================================
    // ЛОГІКА ВІДОБРАЖЕННЯ ДІАЛОГІВ
    // ==========================================

    if (showDialDialog) {
        TimePickerModal(
            isInput = false,
            onDismiss = { showDialDialog = false },
            onConfirm = { timeState ->
                val formattedTime = formatTime(timeState.hour, timeState.minute)
                selectedDialTime = formattedTime
                showDialDialog = false
                onTimeAction("Dial Time Selected: $formattedTime")
            }
        )
    }

    if (showInputDialog) {
        TimePickerModal(
            isInput = true,
            onDismiss = { showInputDialog = false },
            onConfirm = { timeState ->
                val formattedTime = formatTime(timeState.hour, timeState.minute)
                selectedInputTime = formattedTime
                showInputDialog = false
                onTimeAction("Input Time Selected: $formattedTime")
            }
        )
    }
}

// ==========================================
// УНІВЕРСАЛЬНИЙ КОМПОНЕНТ ДЛЯ ДІАЛОГУ
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerModal(
    isInput: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (TimePickerState) -> Unit
) {
    // В реальному додатку ви б брали поточний час системи,
    // але для KMP ми використовуємо жорстко заданий дефолтний час (10:30)
    val timePickerState = rememberTimePickerState(
        initialHour = 10,
        initialMinute = 30,
        is24Hour = true, // 24-годинний формат (без AM/PM)
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Вибираємо, що показувати: циферблат чи поле вводу
                if (isInput) {
                    TimeInput(state = timePickerState)
                } else {
                    TimePicker(state = timePickerState)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Кнопки управління
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Dismiss")
                    }
                    TextButton(onClick = { onConfirm(timePickerState) }) {
                        Text("Confirm")
                    }
                }
            }
        }
    }
}

// ==========================================
// PREVIEW
// ==========================================
@Preview
@Composable
fun TimepickerDialogScreenPreview() {
    AppTheme {
        Scaffold {
            TimepickerDialogScreen(
                onTimeAction = { text -> }
            )
        }
    }
}