package com.example.kathey.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.kathey.models.Hero
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryScreen(
    hero: Hero,
    isEnglish: Boolean,
    onBack: () -> Unit,
    onQuizStart: () -> Unit
) {
    val storyPages = if (isEnglish) hero.storyEn else hero.storyKn
    val pagerState = rememberPagerState(pageCount = { storyPages.size })
    val context = LocalContext.current
    
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    
    DisposableEffect(Unit) {
        val ttsInstance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                // Initialized
            }
        }
        tts = ttsInstance
        onDispose {
            ttsInstance.stop()
            ttsInstance.shutdown()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEnglish) hero.nameEn else hero.nameKn) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val text = storyPages[pagerState.currentPage]
                        tts?.language = if (isEnglish) Locale.US else Locale("kn", "IN")
                        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
                    }) {
                        Icon(Icons.Default.PlayArrow, contentDescription = "Read Aloud")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Placeholder for Hero Image
                    Card(
                        modifier = Modifier.size(200.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Image: ${hero.imageResName}", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = storyPages[page],
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )
                }
            }
            
            if (pagerState.currentPage == storyPages.size - 1) {
                Button(
                    onClick = onQuizStart,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(16.dp)
                ) {
                    Text(if (isEnglish) "Take Quiz" else "ರಸಪ್ರಶ್ನೆ ಪ್ರಾರಂಭಿಸಿ")
                }
            }
            
            Text(
                text = "${pagerState.currentPage + 1} / ${storyPages.size}",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(8.dp)
            )
            
            Text(
                text = if (isEnglish) "Location: ${hero.statueLocation}" else "ಸ್ಥಳ: ${hero.statueLocation}",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
