package com.example.my_app.ui.screens.switches

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
fun SwitchScreen(
    onSwitchAction: (String) -> Unit, // Наш колбек для подій
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        Text(
            text = "Settings",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // ==========================================
        // 1. MINIMAL SWITCH
        // ==========================================
        var minimalChecked by remember { mutableStateOf(true) }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween // Розносить текст і світч по краях
        ) {
            Text("Minimal Switch", style = MaterialTheme.typography.bodyLarge)
            Switch(
                checked = minimalChecked,
                onCheckedChange = {
                    minimalChecked = it
                    onSwitchAction("Minimal Switch is now $it")
                }
            )
        }

        // ==========================================
        // 2. SWITCH WITH ICON
        // ==========================================
        var iconChecked by remember { mutableStateOf(true) }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Switch with Icon", style = MaterialTheme.typography.bodyLarge)
            Switch(
                checked = iconChecked,
                onCheckedChange = {
                    iconChecked = it
                    onSwitchAction("Icon Switch is now $it")
                },
                thumbContent = if (iconChecked) {
                    {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                        )
                    }
                } else {
                    null
                }
            )
        }

        // ==========================================
        // 3. SWITCH WITH CUSTOM COLORS
        // ==========================================
        var customChecked by remember { mutableStateOf(true) }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Custom Colors", style = MaterialTheme.typography.bodyLarge)
            Switch(
                checked = customChecked,
                onCheckedChange = {
                    customChecked = it
                    onSwitchAction("Custom Colors Switch is now $it")
                },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.primary,
                    checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                    uncheckedThumbColor = MaterialTheme.colorScheme.secondary,
                    uncheckedTrackColor = MaterialTheme.colorScheme.secondaryContainer,
                )
            )
        }
    }
}

// ==========================================
// PREVIEW
// ==========================================
@Preview
@Composable
fun SwitchScreenPreview() {
    AppTheme {
        Scaffold {
            SwitchScreen(
                onSwitchAction = { text -> }
            )
        }
    }
}