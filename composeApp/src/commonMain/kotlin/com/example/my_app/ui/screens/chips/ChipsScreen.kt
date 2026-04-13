package com.example.my_app.ui.screens.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.my_app.ui.theme.AppTheme


@Composable
fun ChipsScreen(
    onChipClicked: (text: String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // --- Filter Chip ---
        var filterSelected by remember { mutableStateOf(false) }
        FilterChip(
            onClick = {
                filterSelected = !filterSelected
                onChipClicked("Filter chip") // Відправляємо подію, як у Buttons
            },
            label = {
                Text("Filter chip")
            },
            selected = filterSelected,
            leadingIcon = if (filterSelected) {
                {
                    Icon(
                        imageVector = Icons.Filled.Done,
                        contentDescription = "Done icon",
                        modifier = Modifier.size(FilterChipDefaults.IconSize)
                    )
                }
            } else {
                null
            },
        )

        // --- Input Chip ---
        var inputEnabled by remember { mutableStateOf(true) }
        if (inputEnabled) {
            InputChip(
                onClick = {
                    inputEnabled = !inputEnabled // Ховаємо чіп при натисканні
                    onChipClicked("Input chip")
                },
                label = { Text("Input chip") },
                selected = inputEnabled,
                avatar = {
                    Icon(
                        Icons.Filled.Person,
                        contentDescription = "Localized description",
                        Modifier.size(InputChipDefaults.AvatarSize)
                    )
                },
                trailingIcon = {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Localized description",
                        Modifier.size(InputChipDefaults.AvatarSize)
                    )
                },
            )
        }

        // --- Suggestion Chip ---
        SuggestionChip(
            onClick = {
                onChipClicked("Suggestion chip")
            },
            label = { Text("Suggestion chip") }
        )
    }
}

@Preview
@Composable
fun ChipsScreenPreview() {
    AppTheme {
        Scaffold {
            ChipsScreen(
                onChipClicked = { text -> }
            )
        }
    }
}