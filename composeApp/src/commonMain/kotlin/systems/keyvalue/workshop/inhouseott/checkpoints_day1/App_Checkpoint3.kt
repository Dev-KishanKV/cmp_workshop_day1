//package com.example.justanotherottapplication.systems.keyvalue.workshop.inhouseott.checkpoints
//
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.grid.GridCells
//import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
//import androidx.compose.foundation.lazy.grid.items
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import org.jetbrains.compose.ui.tooling.preview.Preview
//import coil3.compose.AsyncImage
//
///**
// * CHECKPOINT 3: Image Loading and Grid Layout
// *
// * At this checkpoint, we have:
// * - Integrated Coil library for image loading
// * - Changed from list to grid layout for better visual appeal
// * - Added actual image display using AsyncImage
// * - Improved card design with proper image sizing
// *
// * WHAT YOU'LL LEARN:
// * - How to integrate third-party libraries (Coil) in Compose Multiplatform
// * - Working with LazyVerticalGrid for grid layouts
// * - Image loading and caching with AsyncImage
// * - Content scaling and proper image sizing
// *
// * NEXT CHECKPOINT GOALS:
// * - Add click interactions to navigate to detail screen
// * - Implement navigation between screens
// * - Create a detail view for individual content items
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
//                LazyVerticalGrid(
//                    columns = GridCells.Fixed(2), // 2 columns
//                    contentPadding = PaddingValues(0.dp),
//                    verticalArrangement = Arrangement.spacedBy(8.dp),
//                    horizontalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(sampleImages) { image ->
//                        ImageCard(image = image)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun ImageCard(image: ImageData) {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
//    ) {
//        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//            AsyncImage(
//                model = image.url,
//                contentDescription = image.title,
//                modifier = Modifier
//                    .height(120.dp)
//                    .fillMaxWidth(),
//                contentScale = ContentScale.Crop
//            )
//            Spacer(modifier = Modifier.height(4.dp))
//            Text(
//                text = image.title,
//                fontWeight = FontWeight.Bold,
//                fontSize = 16.sp,
//                modifier = Modifier.padding(horizontal = 8.dp)
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//        }
//    }
//}
