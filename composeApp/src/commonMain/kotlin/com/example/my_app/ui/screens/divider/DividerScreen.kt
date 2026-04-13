package com.example.my_app.ui.screens.divider

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.my_app.ui.theme.AppTheme

@Composable
fun DividerScreen() {
    // Головний Column екрану
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp) // Відстань між прикладами
    ) {

        // ==========================================
        // 1. HORIZONTAL DIVIDER (Горизонтальний)
        // ==========================================
        Text("1. Horizontal Divider", style = MaterialTheme.typography.titleMedium)

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("First item in list")

            // Власне сам горизонтальний розділювач
            HorizontalDivider(thickness = 2.dp)

            Text("Second item in list")
        }


        // ==========================================
        // 2. VERTICAL DIVIDER (Вертикальний)
        // ==========================================
        Text("2. Vertical Divider", style = MaterialTheme.typography.titleMedium)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                // IntrinsicSize.Min дуже важливий тут, щоб Row знав,
                // якої висоти має бути вертикальна лінія
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("First item in row")

            // Власне сам вертикальний розділювач
            VerticalDivider(color = MaterialTheme.colorScheme.secondary)

            Text("Second item in row")
        }
    }
}

// ==========================================
// PREVIEW
// ==========================================
@Preview
@Composable
fun DividerScreenPreview() {
    AppTheme {
        Scaffold {
            DividerScreen()
        }
    }
}