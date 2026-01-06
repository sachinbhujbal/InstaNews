package com.example.instanews

import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.kwabenaberko.newsapilib.models.Article

@Composable
fun HomePage(newsViewModel: NewsViewModel,navController: NavController){

    // “Whenever ViewModel updates articles, re-draw this screen.”
    val articles by newsViewModel.articles.observeAsState(emptyList())

    Column(
        modifier = Modifier.fillMaxSize()
    ){
        CategoriesBar(newsViewModel)
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(articles) { article ->
                ArticleItem(article,navController)
            }
        }
    }
}

@Composable
fun ArticleItem(article: Article,navController: NavController) {
    Card(
        modifier = Modifier.padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = {
            navController.navigate(NewsArticleScreen(url = article.url))
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = article.urlToImage?:R.drawable.ic_launcher_background,
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .aspectRatio(1f),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .padding(start = 9.dp)
                    .fillMaxSize()
            ) {
                Text(
                    text = article.title,
                    fontWeight = FontWeight.Bold,
                    maxLines = 3
                )
                Text(
                    text = article.source.name,
                    maxLines = 1,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun CategoriesBar(newsViewModel:NewsViewModel){

    var searchQuery by remember { mutableStateOf("") }
    var isSearchExpanded by remember { mutableStateOf(false) }

    val categoriesList =listOf(
        "General",
        "Business",
        "Entertainment",
        "Health",
        "Science",
        "Sports",
        "Technology"
    )

    Row(
        modifier = Modifier.fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
        verticalAlignment = Alignment.CenterVertically
    ){
        if(isSearchExpanded){
            OutlinedTextField(
                modifier = Modifier.padding(8.dp).height(58.dp)
                    .border(1.dp, color = Color.Gray, shape = CircleShape),
                value = searchQuery,
                onValueChange ={
                    searchQuery=it
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            isSearchExpanded=false
                            if(searchQuery.isNotEmpty()){
                                newsViewModel.fetchEverythingWithQuery(searchQuery)
                            }
                        }
                    ){
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }else{
            IconButton(
                onClick = {isSearchExpanded=true}
            ){
                Icon(Icons.Default.Search, contentDescription = "Search")
            }
        }
        categoriesList.forEach { category->
            Button(
                onClick = {
                    newsViewModel.fetchNewsTopHeadlines(category)
                },
                modifier = Modifier.padding(4.dp)
            ){
                Text(text = category)
            }
        }
    }
}