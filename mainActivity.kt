package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.delay

// Updated Place data class to hold a list of images
data class Place(
    val name: String,
    val images: List<ImageVector>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var currentScreen by remember { mutableStateOf("splash") }

                if (currentScreen == "splash") {
                    Splash(onTimeout = { currentScreen = "app" })
                } else {
                    App()
                }
            }
        }
    }
}

@Composable
fun Splash(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000)
        onTimeout()
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Travel Guide",
                    style = MaterialTheme.typography.displayMedium
                )
                Text(
                    text = "Explore the world",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    var places by remember { mutableStateOf<List<Place>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(1000)

        // Updated Mock data with places as categories
        val mockData = listOf(
            Place("Singapore", listOf(Icons.Default.Place, Icons.Default.Place, Icons.Default.Place)),
            Place("Tokyo", listOf(Icons.Default.Place, Icons.Default.Place)),
            Place("London", listOf(Icons.Default.Place, Icons.Default.Place, Icons.Default.Place)),
            Place("Paris", listOf(Icons.Default.Place, Icons.Default.Place)),
            Place("New York", listOf(Icons.Default.Place, Icons.Default.Place, Icons.Default.Place)),
            Place("Dubai", listOf(Icons.Default.Place, Icons.Default.Place))
        )
        places = mockData
        isLoading = false
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Destinations") })
        }
    ) { innerPadding ->
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            // Use a vertical list where each item is a Place section
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                items(places) { place ->
                    Column {
                        // Place name as a header above its images
                        Text(
                            text = place.name,
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        // Horizontal row for images belonging to this place
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(place.images) { image ->
                                PlaceImage(image)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlaceImage(image: ImageVector) {
    Card(
        modifier = Modifier.size(160.dp, 120.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = image,
                contentDescription = null,
                modifier = Modifier.size(60.dp),
                tint = MaterialTheme.colorScheme.secondary
            )
        }
    }
}
