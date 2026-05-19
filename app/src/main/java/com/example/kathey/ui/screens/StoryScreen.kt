package com.example.kathey.ui.screens

import android.content.Intent
import android.net.Uri
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.clickable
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
import kotlinx.coroutines.launch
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
                    .fillMaxWidth(),
                userScrollEnabled = true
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

                    // Story Text
                    Text(
                        text = storyPages[page],
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    )
                }
            }

            // Navigation Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val scope = rememberCoroutineScope()

                // Previous Button
                if (pagerState.currentPage > 0) {
                    Button(onClick = {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                    }) {
                        Text(if (isEnglish) "Previous" else "ಹಿಂದಿನ")
                    }
                } else {
                    Spacer(modifier = Modifier.width(100.dp))
                }

                // Page Indicator
                Text(
                    text = "${pagerState.currentPage + 1} / ${storyPages.size}",
                    style = MaterialTheme.typography.bodyLarge
                )

                // Next or Quiz Button
                if (pagerState.currentPage < storyPages.size - 1) {
                    Button(
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        },
                        modifier = Modifier.widthIn(min = 100.dp)
                    ) {
                        Text(if (isEnglish) "Next" else "ಮುಂದಿನ")
                    }
                } else {
                    Button(
                        onClick = {
                            onQuizStart()
                        },
                        modifier = Modifier.widthIn(min = 100.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text(if (isEnglish) "Take Quiz" else "ರಸಪ್ರಶ್ನೆ")
                    }
                }
            }
            
            Text(
                text = if (isEnglish) "📍 View Memorial: ${hero.statueLocation}" else "📍 ಸ್ಮಾರಕ ವೀಕ್ಷಿಸಿ: ${hero.statueLocation}",
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp)
                    .clickable {
                        val gmmIntentUri = Uri.parse("geo:0,0?q=${hero.statueLocation}")
                        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                        mapIntent.setPackage("com.google.android.apps.maps")
                        context.startActivity(mapIntent)
                    },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
