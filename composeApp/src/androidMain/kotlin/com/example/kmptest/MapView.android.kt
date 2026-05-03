package com.example.kmptest

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import org.maplibre.android.MapLibre
import org.maplibre.android.maps.MapView

@Composable
actual fun MapLibreView(
    modifier: Modifier,
    styleUrl: String
) {
    val context = LocalContext.current
    
    // Initialisierung von MapLibre (muss einmalig erfolgen)
    remember {
        MapLibre.getInstance(context)
    }

    val mapView = remember {
        MapView(context).apply {
            getMapAsync { map ->
                map.setStyle(styleUrl)
            }
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier
    )

    // Lifecycle-Handling
    DisposableEffect(mapView) {
        mapView.onStart()
        mapView.onResume()
        onDispose {
            mapView.onPause()
            mapView.onStop()
            mapView.onDestroy()
        }
    }
}
