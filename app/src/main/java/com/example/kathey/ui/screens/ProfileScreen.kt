package com.example.kathey.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.kathey.models.Hero

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    earnedBadges: Set<String>,
    allHeroes: List<Hero>,
    isEnglish: Boolean,
    onBack: () -> Unit
) {
    val badges = allHeroes.filter { it.id in earnedBadges }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEnglish) "Your Heritage Badges" else "ನಿಮ್ಮ ಬ್ಯಾಡ್ಜ್‌ಗಳು") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (badges.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (isEnglish) "No badges yet. Start reading stories!" else "ಇನ್ನೂ ಯಾವುದೇ ಬ್ಯಾಡ್ಜ್‌ಗಳಿಲ್ಲ. ಕಥೆಗಳನ್ನು ಓದಲು ಪ್ರಾರಂಭಿಸಿ!",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(badges) { hero ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD700)) // Gold color
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                modifier = Modifier.size(48.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isEnglish) hero.nameEn else hero.nameKn,
                                style = MaterialTheme.typography.titleSmall,
                                textAlign = TextAlign.Center,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}
