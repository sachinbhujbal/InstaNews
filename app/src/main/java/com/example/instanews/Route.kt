package com.example.instanews

import kotlinx.serialization.Serializable

//🔑 Golden Rule (Memorize This)
//🔸 Navigation arguments ≠ Screen data

//Navigation arguments
//Data needed to open a screen

//Screen data
//Data shown inside the screen, usually from ViewModel

//What this REALLY means
//
//“To open HomePage, I don’t need to pass anything.”
//
//Navigation does NOT ask:
//
//What data HomePage displays
//
//How HomePage gets its data
//
//Navigation only asks:
//
//“Do I need to carry something while opening this screen?”
//
//Answer for HomePage: ❌ NO
//
//Why?
//
//Articles come from NewsViewModel
//
//ViewModel already exists
//
//No URL, ID, or parameter needed to enter HomePage
//
//So:
//
//One single route
//
//One identity
//
//No variations
//
//That’s why object is perfect here.

@Serializable
object HomePageScreen

@Serializable
data class NewsArticleScreen(
    val url: String
)
