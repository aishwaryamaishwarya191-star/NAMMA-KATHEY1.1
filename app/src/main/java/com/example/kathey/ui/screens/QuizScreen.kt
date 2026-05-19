package com.example.kathey.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kathey.data.Repository
import com.example.kathey.models.Hero
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    hero: Hero,
    isEnglish: Boolean,
    onQuizComplete: () -> Unit,
    repository: Repository
) {
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()
    val questions = hero.quiz

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (isEnglish) "Hero Quiz" else "ರಸಪ್ರಶ್ನೆ") })
        }
    ) { padding ->
        if (currentQuestionIndex < questions.size) {
            val question = questions[currentQuestionIndex]
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = if (isEnglish) question.questionEn else question.questionKn,
                    style = MaterialTheme.typography.headlineSmall
                )

                val options = if (isEnglish) question.optionsEn else question.optionsKn
                options.forEachIndexed { index, option ->
                    Button(
                        onClick = {
                            if (index == question.correctIndex) {
                                score++
                            }
                            currentQuestionIndex++
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(option)
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                val passed = score == questions.size
                Text(
                    text = if (isEnglish) "Score: $score / ${questions.size}" else "ಅಂಕಗಳು: $score / ${questions.size}",
                    style = MaterialTheme.typography.displayMedium
                )
                
                if (passed) {
                    Text(
                        text = if (isEnglish) "Congratulations! You earned a Heritage Badge!" else "ಅಭಿನಂದನೆಗಳು! ನೀವು ಹೆರಿಟೇಜ್ ಬ್ಯಾಡ್ಜ್ ಗೆದ್ದಿದ್ದೀರಿ!",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    LaunchedEffect(Unit) {
                        repository.saveBadge(hero.id)
                    }
                } else {
                    Text(
                        text = if (isEnglish) "Try again to earn the badge!" else "ಬ್ಯಾಡ್ಜ್ ಪಡೆಯಲು ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ!",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                Button(
                    onClick = onQuizComplete,
                    modifier = Modifier.padding(top = 24.dp)
                ) {
                    Text(if (isEnglish) "Finish" else "ಮುಕ್ತಾಯ")
                }
            }
        }
    }
}
