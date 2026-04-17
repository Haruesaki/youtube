package com.example.utpmobile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utpmobile.model.youtubeSource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(videoIndex: Int, onNavigateBack: () -> Unit) {
    val video = youtubeSource.video.getOrNull(videoIndex) ?: return

    // State Interaksi User
    var isLiked by remember { mutableStateOf(false) }
    var isSubscribed by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Thumbnail Video & Tombol Back
        Box {
            Image(
                painter = painterResource(id = video.ImageRes),
                contentDescription = "Video Player",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier.padding(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Color.White
                )
            }
        }

        // Info Video
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = video.judul, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = "1.2M x ditonton", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(16.dp))

            // Baris Tombol Like & Share
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(onClick = { isLiked = !isLiked }) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Suka",
                            tint = if (isLiked) Color.Red else Color.Gray
                        )
                    }
                    Text("Suka")
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(onClick = { /* Share action */ }) {
                        Icon(Icons.Default.Share, contentDescription = "Bagikan")
                    }
                    Text("Bagikan")
                }
            }

            Divider(modifier = Modifier.padding(vertical = 16.dp))

            // Info Channel & Subscribe
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = video.keterangan.split("•").firstOrNull() ?: "Channel", fontWeight = FontWeight.Bold)
                    Text(text = "1.5M Subscriber", fontSize = 12.sp, color = Color.Gray)
                }

                Button(
                    onClick = { isSubscribed = !isSubscribed },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSubscribed) Color.DarkGray else Color.Red
                    )
                ) {
                    Text(if (isSubscribed) "Disubscribe" else "Subscribe")
                }
            }
        }
    }
}