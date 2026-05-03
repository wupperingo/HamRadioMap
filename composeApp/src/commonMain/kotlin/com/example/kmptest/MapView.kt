package com.example.kmptest

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun MapLibreView(
    modifier: Modifier = Modifier,
    styleUrl: String = "https://demotiles.maplibre.org/style.json"
)
