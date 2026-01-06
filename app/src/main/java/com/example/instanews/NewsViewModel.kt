package com.example.instanews

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kwabenaberko.newsapilib.NewsApiClient
import com.kwabenaberko.newsapilib.models.Article
import com.kwabenaberko.newsapilib.models.request.EverythingRequest
import com.kwabenaberko.newsapilib.models.request.TopHeadlinesRequest
import com.kwabenaberko.newsapilib.models.response.ArticleResponse


class NewsViewModel : ViewModel() {

    // THIS one is for preventation of update of data from UI so might app will crash
    //
    private val _articles = MutableLiveData<List<Article>>()

    // this one is for UI observe just ok AND prevent data changes or modify from the UI
    val articles: LiveData<List<Article>> = _articles

    init {
        fetchNewsTopHeadlines()
    }

     fun fetchNewsTopHeadlines(category: String = "General") {
        val newsApi = NewsApiClient(Constant.apiKey)

        val request = TopHeadlinesRequest.Builder()
            .language("en")
            .category(category)
            .build()

        newsApi.getTopHeadlines(
            request,
            object : NewsApiClient.ArticlesResponseCallback {

//                API Response
//                ↓
//                _articles.postValue(newList)
//                ↓
//                articles (read-only view)
//                ↓
//                UI observes
//                ↓
//                Recompose happens
                
                override fun onSuccess(response: ArticleResponse?) {
                    _articles.postValue(response?.articles ?: emptyList())
                }

                override fun onFailure(throwable: Throwable?) {
                    Log.e("NEWS_ERROR", "API failed", throwable)
                }
            }
        )
    }

    fun fetchEverythingWithQuery(query: String) {
        val newsApi = NewsApiClient(Constant.apiKey)

        val request = EverythingRequest.Builder()
            .language("en")
            .q(query)
            .build()

        newsApi.getEverything(
            request,
            object : NewsApiClient.ArticlesResponseCallback {

                override fun onSuccess(response: ArticleResponse?) {
                    _articles.postValue(response?.articles ?: emptyList())
                }

                override fun onFailure(throwable: Throwable?) {
                    Log.e("NEWS_ERROR", "API failed", throwable)
                }
            }
        )
    }
}
