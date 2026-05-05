package com.example.kmptest

import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test

class MapViewTest {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun testMapLibreViewComposesWithoutError() = runComposeUiTest {
        // This test verifies that the MapLibreView can be added to the composition
        // using the common expect declaration.
        setContent {
            MapLibreView(
                modifier = Modifier,
                styleUrl = "https://demotiles.maplibre.org/style.json"
            )
        }
    }
}