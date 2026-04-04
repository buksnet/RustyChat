package com.buksnet.rustychat.interfaces

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buksnet.rustychat.models.ChatOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


object ApiClient {
    private lateinit var retrofit_handler: Retrofit // Создаём Retrofit с возможностью runtime-замены baseURL

    private fun checkURL(url: String): String {
        var validURL = url

        if (!url.endsWith('/')){
            validURL += '/'
        }
        return validURL
    }

    fun init(baseUrl: String = "http://url.ru/") {
        val json = Json { ignoreUnknownKeys = true }
        val url = checkURL(baseUrl)
        retrofit_handler = Retrofit.Builder()
            .baseUrl(url)
            .addConverterFactory(json.asConverterFactory(MediaType.parse("application/json")!!))
            .build()
    }

    fun <T> create(service: Class<T>): T = retrofit_handler.create(service)
}

interface ChatApi {
    @GET("api/chats")
    suspend fun getChats(@Query("id") userId: Int): List<ChatOption>
}

class ChatViewModel : ViewModel() {
    private val _chats = MutableStateFlow<List<ChatOption>>(emptyList())
    val chats: StateFlow<List<ChatOption>> = _chats

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _connected = MutableStateFlow(false)
    val connected: StateFlow<Boolean> = _connected

    private var api = ApiClient.create(ChatApi::class.java)

    fun updateApi() {
        api = ApiClient.create(ChatApi::class.java)
    }

    fun loadChats(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _connected.value = false
            try {
                val result = api.getChats(userId)
                _chats.value = result
                _connected.value = true  // успешный ответ
            } catch (e: Exception) {
                _error.value = e.message
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}