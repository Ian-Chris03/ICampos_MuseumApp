package com.example.iamcampos_museumapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ArtistsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ArtistsPage() }
    }
}

data class Artist(
    val name: String,
    val bornAt: String,
    val diedAt: String,
    val avatar: Int,
    val artworks: List<Int>
)

enum class TabItem {
    ARTISTS, ARTWORKS
}

@Composable
fun ArtistsPage() {
    val searchQuery = remember { mutableStateOf(TextFieldValue("")) }
    val selectedTab = remember { mutableStateOf(TabItem.ARTISTS) }

    val artists = listOf(
        Artist(
            name = "Leonardo da Vinci",
            bornAt = "1452",
            diedAt = "1519",
            avatar = R.drawable.leonardo_da_vinci,
            artworks = listOf(
                R.drawable.mona_lisa,
                R.drawable.lady_ermine,
                R.drawable.litta_madonna
            )
        ),
        Artist(
            name = "Michelangelo",
            bornAt = "1475",
            diedAt = "1564",
            avatar = R.drawable.michelangelo,
            artworks = listOf(
                R.drawable.david,
                R.drawable.torment_of_saint_anthony,
                R.drawable.delphic_sibyl
            )
        ),
        Artist(
            name = "Gustav Klimt",
            bornAt = "1862",
            diedAt = "1918",
            avatar = R.drawable.gustav_klimt,
            artworks = listOf(
                R.drawable.adele_bloch_bauer,
                R.drawable.lady_with_fan,
                R.drawable.the_kiss
            )
        )
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.backgroundss),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Soft overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xCCF8F4EA))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 25.dp)
        ) {
            // Title
            Text(
                text = "Explore the art of",
                fontSize = 22.sp,
                fontFamily = playfairdisplayregular,
                color = Color(0xFF5C5042)
            )
            Text(
                text = "Renaissance",
                fontFamily = playfairdisplayregular,
                fontSize = 34.sp,
                color = Color(0xFFD4AF37),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Search Bar (now rounded & elevated)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(25.dp))
                    .background(Color.White.copy(alpha = 0.9f))
                    .border(
                        width = 1.dp,
                        color = Color(0xFFDDD0B5),
                        shape = RoundedCornerShape(25.dp)
                    )
                    .padding(horizontal = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Type to search...",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(id = R.drawable.scanning),
                    contentDescription = "Scan",
                    modifier = Modifier
                        .size(22.dp)
                        .clickable { }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TabItem.values().forEach { tab ->
                    val isSelected = selectedTab.value == tab
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { selectedTab.value = tab }
                    ) {
                        Text(
                            text = tab.name.lowercase().replaceFirstChar { it.uppercase() },
                            color = if (isSelected) Color(0xFFD4AF37) else Color.Gray,
                            fontSize = 16.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                        if (isSelected) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .width(30.dp)
                                    .height(2.dp)
                                    .background(Color(0xFFD4AF37), RoundedCornerShape(50))
                            )
                        }
                    }
                }
            }

            Divider(color = Color(0xFFE0D5C2), thickness = 1.dp)
            Spacer(modifier = Modifier.height(16.dp))

            // Tab Content
            when (selectedTab.value) {
                TabItem.ARTISTS -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(28.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(artists) { artist ->
                            ArtistItem(artist)
                        }
                    }
                }
                TabItem.ARTWORKS -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Artworks view coming soon",
                            color = Color(0xFF5C5042),
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ArtistItem(artist: Artist) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.8f))
            .padding(16.dp)
    ) {
        // Artist Info Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = artist.avatar),
                contentDescription = artist.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .border(1.5.dp, Color(0xFFD4AF37), CircleShape),
                contentScale = ContentScale.Crop
            )

            Column {
                Text(
                    text = artist.name,
                    fontFamily = optima,
                    color = Color(0xFF3E2C1C),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${artist.bornAt} - ${artist.diedAt}",
                    fontFamily = optima,
                    color = Color(0xFF8C7C6B),
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Artwork Row
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(artist.artworks) { art ->
                Image(
                    painter = painterResource(id = art),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(width = 90.dp, height = 110.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArtistsPagePreview() {
    ArtistsPage()
}
