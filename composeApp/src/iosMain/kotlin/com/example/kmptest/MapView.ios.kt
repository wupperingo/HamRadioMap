package com.example.kmptest

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun MapLibreView(
    modifier: Modifier,
    styleUrl: String
) {
    // Hinweis: Für iOS muss MapLibre via CocoaPods oder SPM eingebunden sein.
    // Da dies oft ein separates Setup im Xcode-Projekt oder via KMP-Plugin erfordert,
    // platzieren wir hier einen Platzhalter. Sobald das Framework via cinterop
    // verfügbar ist, kann MLNMapView genutzt werden.
    
    /* 
    UIKitView(
        factory = {
            val mapView = MLNMapView() 
            mapView.setStyleURL(NSURL(string = styleUrl))
            mapView
        },
        modifier = modifier
    )
    */
    
    // Platzhalter für den Moment, damit es kompiliert, solange cinterops nicht konfiguriert sind
    androidx.compose.foundation.layout.Box(
        modifier = modifier.androidx.compose.foundation.background(androidx.compose.ui.graphics.Color.LightGray),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        androidx.compose.material3.Text("MapLibre iOS Placeholder")
    }
}
