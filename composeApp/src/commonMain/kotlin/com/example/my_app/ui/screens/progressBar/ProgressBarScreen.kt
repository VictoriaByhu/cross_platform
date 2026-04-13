package com.example.my_app.ui.screens.progressBar

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.my_app.ui.theme.AppTheme

@Composable
fun ProgressBarScreen(
    onProgressAction: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // ==========================================
        // 1. LINEAR DETERMINATE INDICATOR
        // ==========================================
        Text("1. Linear Determinate", style = MaterialTheme.typography.titleMedium)

        var currentProgress by remember { mutableFloatStateOf(0f) }
        var linearLoading by remember { mutableStateOf(false) }
        val scope = rememberCoroutineScope()

        // ДОДАНО: Анімація для плавного заповнення шкали (щоб не було "ривків" кожні 100мс)
        val animatedProgress by animateFloatAsState(
            targetValue = currentProgress,
            label = "linear_progress_animation"
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    linearLoading = true
                    onProgressAction("Linear Progress Started")
                    scope.launch {
                        currentProgress = 0f // Скидаємо прогрес перед новим запуском
                        loadProgress { progress ->
                            currentProgress = progress
                        }
                        linearLoading = false
                    }
                },
                enabled = !linearLoading
            ) {
                Text(if (linearLoading) "Loading..." else "Start linear loading")
            }

            if (linearLoading) {
                LinearProgressIndicator(
                    // Використовуємо анімоване значення замість сирого currentProgress
                    progress = { animatedProgress },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }


        // ==========================================
        // 2. CIRCULAR INDETERMINATE INDICATOR
        // ==========================================
        Text("2. Circular Indeterminate", style = MaterialTheme.typography.titleMedium)

        var circularLoading by remember { mutableStateOf(false) }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    circularLoading = !circularLoading
                    if (circularLoading) onProgressAction("Circular Progress Started")
                }
            ) {
                Text(if (circularLoading) "Stop loading" else "Start loading")
            }

            if (circularLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(64.dp),
                    color = MaterialTheme.colorScheme.secondary,
                    // ВИДАЛЕНО: trackColor. Без нього стандартна анімація Material 3
                    // виглядає набагато природніше і не створює ефекту "зламаного" кола.
                )
            }
        }
    }
}

suspend fun loadProgress(updateProgress: (Float) -> Unit) {
    for (i in 1..100) {
        updateProgress(i.toFloat() / 100)
        delay(100)
    }
}

@Preview
@Composable
fun ProgressScreenPreview() {
    AppTheme {
        Scaffold {
            ProgressBarScreen(
                onProgressAction = { text -> }
            )
        }
    }
}