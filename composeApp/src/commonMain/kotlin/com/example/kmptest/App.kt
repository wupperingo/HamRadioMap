package com.example.kmptest

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                // Ein einfaches Google-Maps-artiges Suchfeld oben
                CenterAlignedTopAppBar(
                    title = {
                        Surface(
                            shape = MaterialTheme.shapes.extraLarge,
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth().height(48.dp).padding(horizontal = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                                Spacer(Modifier.width(8.dp))
                                Text("Search here", style = MaterialTheme.typography.bodyLarge)
                                Spacer(Modifier.weight(1f))
                                Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                            }
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                // Unsere neue Map-Komponente
                MapLibreView(
                    modifier = Modifier.fillMaxSize(),
                    styleUrl = "https://demotiles.maplibre.org/style.json"
                )
                
                // Hier könnten später Overlays für Amateurfunk (Repeater etc.) hin
            }
        }
    }
}
