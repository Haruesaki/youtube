package com.example.utpmobile

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utpmobile.model.youtube
import com.example.utpmobile.model.youtubeSource

@Composable
fun CollectionScreen(historyList: List<youtube>, onVideoClick: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header Profil
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.size(60.dp)
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.padding(12.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Ucup", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("@ucup_12345678 • Lihat channel", color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section Riwayat
        item {
            Text("Riwayat", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))

            if (historyList.isEmpty()) {
                Text("Belum ada riwayat video", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(historyList) { video ->
                        // Cari index asli dari youtubeSource.video untuk keperluan navigasi
                        val originalIndex = youtubeSource.video.indexOf(video)

                        Column(
                            modifier = Modifier
                                .width(160.dp)
                                .clickable { if (originalIndex != -1) onVideoClick(originalIndex) }
                        ) {
                            Image(
                                painter = painterResource(id = video.ImageRes),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(90.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = video.judul,
                                fontSize = 14.sp,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
            Divider(modifier = Modifier.padding(vertical = 16.dp))
        }

        // Section Playlist (Dummy Data untuk UI)
        item {
            Text("Daftar Putar (Playlist)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(5) { index ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.size(50.dp)
                ) {
                    Icon(Icons.Default.List, contentDescription = null, modifier = Modifier.padding(12.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Playlist Kuliah ${index + 1}", fontWeight = FontWeight.Bold)
                    Text("${(index + 1) * 3} video", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}