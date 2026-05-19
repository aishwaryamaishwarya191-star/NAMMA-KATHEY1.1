package com.example.kathey.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kathey.data.Repository
import com.example.kathey.ui.screens.*

@Composable
fun NammaKatheyApp() {
    val context = LocalContext.current
    val repository = remember { Repository(context) }
    val appData = remember { repository.loadData() }
    val navController = rememberNavController()
    var isEnglish by remember { mutableStateOf(true) }
    val earnedBadges by repository.earnedBadges.collectAsState(initial = emptySet())

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "districts",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("districts") {
                DistrictListScreen(
                    heroes = appData.heroes,
                    isEnglish = isEnglish,
                    onLanguageToggle = { isEnglish = !isEnglish },
                    onDistrictClick = { district ->
                        navController.navigate("heroes/$district")
                    },
                    onProfileClick = { navController.navigate("profile") }
                )
            }
            composable("heroes/{district}") { backStackEntry ->
                val district = backStackEntry.arguments?.getString("district") ?: ""
                HeroListScreen(
                    district = district,
                    heroes = appData.heroes.filter { it.districtEn == district || it.districtKn == district },
                    isEnglish = isEnglish,
                    onHeroClick = { heroId ->
                        navController.navigate("story/$heroId")
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable("story/{heroId}") { backStackEntry ->
                val heroId = backStackEntry.arguments?.getString("heroId") ?: ""
                val hero = appData.heroes.find { it.id == heroId }
                if (hero != null) {
                    StoryScreen(
                        hero = hero,
                        isEnglish = isEnglish,
                        onBack = { navController.popBackStack() },
                        onQuizStart = { navController.navigate("quiz/$heroId") }
                    )
                }
            }
            composable("quiz/{heroId}") { backStackEntry ->
                val heroId = backStackEntry.arguments?.getString("heroId") ?: ""
                val hero = appData.heroes.find { it.id == heroId }
                if (hero != null) {
                    QuizScreen(
                        hero = hero,
                        isEnglish = isEnglish,
                        onQuizComplete = {
                            // Badge is saved in QuizScreen logic or passed here
                            navController.popBackStack("districts", inclusive = false)
                        },
                        repository = repository
                    )
                }
            }
            composable("profile") {
                ProfileScreen(
                    earnedBadges = earnedBadges,
                    allHeroes = appData.heroes,
                    isEnglish = isEnglish,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
