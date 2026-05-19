package com.example.kathey.models

import kotlinx.serialization.Serializable

@Serializable
data class Hero(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val districtEn: String,
    val districtKn: String,
    val storyEn: List<String>,
    val storyKn: List<String>,
    val imageResName: String,
    val statueLocation: String,
    val quiz: List<QuizQuestion>
)

@Serializable
data class QuizQuestion(
    val questionEn: String,
    val questionKn: String,
    val optionsEn: List<String>,
    val optionsKn: List<String>,
    val correctIndex: Int
)

@Serializable
data class AppData(
    val heroes: List<Hero>
)
