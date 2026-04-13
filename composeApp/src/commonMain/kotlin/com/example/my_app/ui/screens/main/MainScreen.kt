package com.example.my_app.ui.screens.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import my_app.composeapp.generated.resources.Res
import my_app.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@Composable
fun MainScreen(
    onButtonsClicked: () -> Unit,
    onCheckboxesClicked: () -> Unit,
    onChipsClicked: () -> Unit,
    onDatepickerClicked: () -> Unit,
    onDialogClicked: () -> Unit,
    onDividerClicked: () -> Unit,
    onProgressBarClicked: () -> Unit,
    onRadioButtonsClicked: () -> Unit,
    onSwitchClicked: () -> Unit,
    onTimepickerClicked: () -> Unit,
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState)
        ) {
            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = {
                    println("APP_LOG: Натиснуто кнопку на головному екрані!")
                    onButtonsClicked()
                }
            ) {
                Text(stringResource(Res.string.buttons))
            }

            // Інші кнопки залишаються без змін
            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onCheckboxesClicked() }
            ) {
                Text(stringResource(Res.string.checkboxes))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onChipsClicked() }
            ) {
                Text(stringResource(Res.string.chips))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onDatepickerClicked() }
            ) {
                Text(stringResource(Res.string.datepicker_dialog))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onDialogClicked() }
            ) {
                Text(stringResource(Res.string.dialog))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onDividerClicked() }
            ) {
                Text(stringResource(Res.string.divider))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onProgressBarClicked() }
            ) {
                Text(stringResource(Res.string.progress_bar))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onRadioButtonsClicked() }
            ) {
                Text(stringResource(Res.string.radio_buttons))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onSwitchClicked() }
            ) {
                Text(stringResource(Res.string.switch_component))
            }

            Button(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                onClick = { onTimepickerClicked() }
            ) {
                Text(stringResource(Res.string.timepicker_dialog))
            }
        }
    }
}

@Preview
@Composable
fun MainScreenPreview() {
    MainScreen(
        {}, {}, {}, {}, {}, {}, {}, {}, {}, {}
    )
}