//package com.example.justanotherottapplication.systems.keyvalue.workshop.inhouseott // You might want to change this package name
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.grid.GridCells
//import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
//import androidx.compose.foundation.lazy.grid.items
//// import androidx.compose.material.* // Remove if not used elsewhere, or keep for other Material components
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowBack
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//// import androidx.compose.ui.graphics.drawscope.DrawScope // No longer needed for EmptyPainter
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import org.jetbrains.compose.ui.tooling.preview.Preview
//import coil3.compose.AsyncImage
//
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
//    ImageData(2, "https://picsum.photos/seed/picsum2/300/200", "Ocean Breeze", "Calm waves on a sunny beach."),
//    ImageData(3, "https://picsum.photos/seed/picsum3/300/200", "Forest Trail", "A serene path through a lush forest."),
//    ImageData(4, "https://picsum.photos/seed/picsum4/300/200", "City Lights", "Bright lights of a city at night."),
//    ImageData(5, "https://picsum.photos/seed/picsum5/300/200", "Desert Dunes", "Golden sand dunes under a clear sky."),
//    ImageData(6, "https://picsum.photos/seed/picsum6/300/200", "Cute Kitten", "An adorable kitten playing."),
//)
//
//// Main App Composable
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//@Preview
//fun App() {
//    var currentScreen by remember { mutableStateOf<Screen>(Screen.Grid) }
//    var selectedImage by remember { mutableStateOf<ImageData?>(null) }
//
//    MaterialTheme {
//        Scaffold { paddingValues ->
//            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
//                when (currentScreen) {
//                    is Screen.Grid -> GridScreen(
//                        images = sampleImages,
//                        onImageClick = { image ->
//                            selectedImage = image
//                            currentScreen = Screen.Detail
//                        }
//                    )
//                    is Screen.Detail -> DetailScreen(
//                        image = selectedImage,
//                        onBackClick = {
//                            currentScreen = Screen.Grid
//                            selectedImage = null
//                        }
//                    )
//                }
//            }
//        }
//    }
//}
//
//// Sealed class for navigation
//sealed class Screen {
//    object Grid : Screen()
//    object Detail : Screen()
//}
//
//// Grid Screen Composable
//@Composable
//fun GridScreen(images: List<ImageData>, onImageClick: (ImageData) -> Unit) {
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(2), // Adjust column count as needed
//        contentPadding = PaddingValues(8.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp),
//        horizontalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        items(images) { image ->
//            ImageCard(image = image, onClick = { onImageClick(image) })
//        }
//    }
//}
//
//@Composable
//fun ImageCard(image: ImageData, onClick: () -> Unit) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .clickable(onClick = onClick),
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
//
//// Detail Screen Composable
//@ExperimentalMaterial3Api
//@Composable
//fun DetailScreen(image: ImageData?, onBackClick: () -> Unit) {
//    if (image == null) {
//        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//            Text("Error: Image not found.")
//        }
//        return
//    }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text(image.title) },
//                navigationIcon = {
//                    IconButton(onClick = onBackClick) {
//                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
//                    }
//                }
//            )
//        }
//    ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            AsyncImage(
//                model = image.url,
//                contentDescription = image.title,
//                modifier = Modifier
//                    .height(300.dp)
//                    .fillMaxWidth(),
//                contentScale = ContentScale.Fit
//            )
//            Spacer(modifier = Modifier.height(16.dp))
//            Text(
//                text = image.title,
//                fontWeight = FontWeight.Bold,
//                fontSize = 24.sp
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = image.url,
//                fontSize = 14.sp,
//                color = Color.Gray
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = image.description,
//                fontSize = 16.sp
//            )
//        }
//    }
//}
//
//
