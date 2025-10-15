//package com.example.justanotherottapplication.systems.keyvalue.workshop.inhouseott.checkpoints
//
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import org.jetbrains.compose.ui.tooling.preview.Preview
//
///**
// * CHECKPOINT 2: Data Models and Content Display
// *
// * At this checkpoint, we have:
// * - Created data models for our content (ImageData)
// * - Added sample data to work with
// * - Implemented a simple list to display content
// * - Basic card-based UI for content items
// *
// * WHAT YOU'LL LEARN:
// * - How to create data classes in Kotlin
// * - Working with lists in Compose
// * - Basic Material3 Card components
// * - LazyColumn for efficient scrolling
// *
// * NEXT CHECKPOINT GOALS:
// * - Add image loading capabilities
// * - Implement click interactions
// * - Create navigation between screens
// */
//
//// Data class to hold image information
//data class ImageData(
//    val id: Int,
//    val url: String,
//    val title: String,
//    val description: String
//)
//
//// Sample data - replace with your actual data source
//val sampleImages = listOf(
//    ImageData(1, "https://picsum.photos/seed/picsum1/300/200", "Mountain View", "A beautiful mountain landscape."),
//    ImageData(2, "https://picsum.photos/seed/picsum2/300/200", "Train Station", "A lonely train station in the city."),
//    ImageData(3, "https://picsum.photos/seed/picsum3/300/200", "Grasslands", "A peaceful countryside landscape."),
//    ImageData(4, "https://picsum.photos/seed/picsum4/300/200", "Evening Horizon", "A tranquil evening."),
//    ImageData(5, "https://picsum.photos/seed/picsum5/300/200", "Man on the Beach", "A sunny day on the beach."),
//    ImageData(6, "https://picsum.photos/seed/picsum6/300/200", "Forest River", "A tranquil river through a lush forest."),
//)
//
//@Composable
//@Preview
//fun App() {
//    MaterialTheme {
//        Scaffold(
//            topBar = {
//                TopAppBar(
//                    title = { Text("Just Another OTT App") }
//                )
//            }
//        ) { paddingValues ->
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(paddingValues)
//                    .padding(16.dp)
//            ) {
//                Text(
//                    text = "Featured Content",
//                    style = MaterialTheme.typography.headlineMedium,
//                    fontWeight = FontWeight.Bold
//                )
//                Spacer(modifier = Modifier.height(16.dp))
//
//                LazyColumn(
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(sampleImages) { image ->
//                        ContentCard(image = image)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun ContentCard(image: ImageData) {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
//    ) {
//        Column(
//            modifier = Modifier.padding(16.dp)
//        ) {
//            Text(
//                text = image.title,
//                fontWeight = FontWeight.Bold,
//                fontSize = 18.sp
//            )
//            Spacer(modifier = Modifier.height(4.dp))
//            Text(
//                text = image.description,
//                fontSize = 14.sp,
//                color = MaterialTheme.colorScheme.onSurfaceVariant
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = "Image URL: ${image.url}",
//                fontSize = 12.sp,
//                color = MaterialTheme.colorScheme.outline
//            )
//        }
//    }
//}
