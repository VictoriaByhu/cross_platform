package com.example.my_app.ui.screens.datepickerDialog

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup

import com.example.my_app.ui.theme.AppTheme

fun convertMillisToSafeString(millis: Long?): String {
    if (millis == null) return ""
    return "Date Millis: $millis"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatepickerDialogScreen(
    onDateAction: (text: String) -> Unit,
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        Text("1. Docked Date Picker", style = MaterialTheme.typography.titleMedium)
        var showDockedPicker by remember { mutableStateOf(false) }
        val dockedPickerState = rememberDatePickerState()
        val dockedSelectedDate = convertMillisToSafeString(dockedPickerState.selectedDateMillis)

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = dockedSelectedDate,
                onValueChange = { },
                label = { Text("DOB (Docked)") },
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDockedPicker = !showDockedPicker }) {
                        Icon(imageVector = Icons.Default.DateRange, contentDescription = "Select date")
                    }
                },
                modifier = Modifier.fillMaxWidth().height(64.dp)
            )
            if (showDockedPicker) {
                Popup(
                    onDismissRequest = { showDockedPicker = false },
                    alignment = Alignment.TopStart
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = 64.dp)
                            .shadow(elevation = 4.dp)
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(16.dp)
                    ) {
                        DatePicker(
                            state = dockedPickerState,
                            showModeToggle = false
                        )
                    }
                }
            }
        }


        Text("2. Modal via TextField", style = MaterialTheme.typography.titleMedium)
        var modalSelectedDateMillis by remember { mutableStateOf<Long?>(null) }
        var showModal by remember { mutableStateOf(false) }

        OutlinedTextField(
            value = convertMillisToSafeString(modalSelectedDateMillis),
            onValueChange = { },
            label = { Text("DOB (Modal)") },
            placeholder = { Text("MM/DD/YYYY") },
            readOnly = true,
            trailingIcon = {
                Icon(Icons.Default.DateRange, contentDescription = "Select date")
            },
            modifier = Modifier
                .fillMaxWidth()
                .pointerInput(modalSelectedDateMillis) {
                    awaitEachGesture {
                        awaitFirstDown(pass = PointerEventPass.Initial)
                        val upEvent = waitForUpOrCancellation(pass = PointerEventPass.Initial)
                        if (upEvent != null) {
                            showModal = true
                        }
                    }
                }
        )

        if (showModal) {
            val modalState = rememberDatePickerState(initialSelectedDateMillis = modalSelectedDateMillis)
            DatePickerDialog(
                onDismissRequest = { showModal = false },
                confirmButton = {
                    TextButton(onClick = {
                        modalSelectedDateMillis = modalState.selectedDateMillis
                        showModal = false
                        onDateAction("Modal Date Selected")
                    }) { Text("OK") }
                },
                dismissButton = {
                    TextButton(onClick = { showModal = false }) { Text("Cancel") }
                }
            ) {
                DatePicker(state = modalState)
            }
        }


        Text("3. Input Mode Date Picker", style = MaterialTheme.typography.titleMedium)
        var showInputModal by remember { mutableStateOf(false) }

        Button(onClick = { showInputModal = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Open Input Date Picker")
        }

        if (showInputModal) {
            val inputState = rememberDatePickerState(initialDisplayMode = DisplayMode.Input)
            DatePickerDialog(
                onDismissRequest = { showInputModal = false },
                confirmButton = {
                    TextButton(onClick = {
                        showInputModal = false
                        onDateAction("Input Date Selected")
                    }) { Text("OK") }
                },
                dismissButton = {
                    TextButton(onClick = { showInputModal = false }) { Text("Cancel") }
                }
            ) {
                DatePicker(state = inputState)
            }
        }


        Text("4. Date Range Picker", style = MaterialTheme.typography.titleMedium)
        var showRangeModal by remember { mutableStateOf(false) }

        Button(onClick = { showRangeModal = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Open Date Range Picker")
        }

        if (showRangeModal) {
            val rangeState = rememberDateRangePickerState()
            DatePickerDialog(
                onDismissRequest = { showRangeModal = false },
                confirmButton = {
                    TextButton(onClick = {
                        showRangeModal = false
                        onDateAction("Date Range Selected")
                    }) { Text("OK") }
                },
                dismissButton = {
                    TextButton(onClick = { showRangeModal = false }) { Text("Cancel") }
                }
            ) {
                DateRangePicker(
                    state = rangeState,
                    title = { Text(text = "Select date range", modifier = Modifier.padding(16.dp)) },
                    showModeToggle = false,
                    modifier = Modifier.fillMaxWidth().height(500.dp).padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Preview
@Composable
fun DatepickerDialogScreenPreview() {
    AppTheme {
        Scaffold {
            DatepickerDialogScreen(
                onDateAction = { text -> }
            )
        }
    }
}