package com.example.kathey.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kathey.models.Hero

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DistrictListScreen(
    heroes: List<Hero>,
    isEnglish: Boolean,
    onLanguageToggle: () -> Unit,
    onDistrictClick: (String) -> Unit,
    onProfileClick: () -> Unit
) {
    val districts = if (isEnglish) {
        heroes.map { it.districtEn }.distinct().sorted()
    } else {
        heroes.map { it.districtKn }.distinct().sorted()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEnglish) "Select District" else "ಜಿಲ್ಲೆಯನ್ನು ಆರಿಸಿ") },
                actions = {
                    Button(onClick = onLanguageToggle) {
                        Text(if (isEnglish) "ಕನ್ನಡ" else "English")
                    }
                    IconButton(onClick = onProfileClick) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(districts) { district ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onDistrictClick(district) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Text(
                        text = district,
                        modifier = Modifier.padding(24.dp),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
