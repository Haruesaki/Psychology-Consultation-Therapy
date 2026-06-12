package com.example.psikolog.viewmodel

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// 1. Data Class dipusatkan di sini
data class Message(
    val id: Int,
    val text: String,
    val time: String,
    val isFromUser: Boolean,
    val isSystemMessage: Boolean = false
)

// 2. Inisialisasi DataStore
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "chat_preferences")

class ChatViewModel(private val dataStore: DataStore<Preferences>) : ViewModel() {

    private val gson = Gson()
    private val CHAT_HISTORY_KEY = stringPreferencesKey("chat_history")

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    init {
        loadMessages()
    }

    private fun loadMessages() {
        viewModelScope.launch(Dispatchers.IO) { // Gunakan Dispatchers.IO untuk membaca file
            val preferences = dataStore.data.first()
            val jsonString = preferences[CHAT_HISTORY_KEY]

            if (!jsonString.isNullOrEmpty()) {
                val type = object : TypeToken<List<Message>>() {}.type
                val savedMessages: List<Message> = gson.fromJson(jsonString, type)
                _messages.value = savedMessages
            } else {
                val initialMessages = listOf(
                    Message(1, "Sesi konsultasi dimulai. Pesan ini diamankan dengan DataStore.", "", isFromUser = false, isSystemMessage = true),
                    Message(2, "Halo. Ada yang bisa saya bantu hari ini?", "14:02", isFromUser = false)
                )
                _messages.value = initialMessages
                saveMessages(initialMessages)
            }
        }
    }

    fun sendMessage(text: String) {
        if (text.isNotBlank()) {
            val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            val newMessage = Message(
                id = _messages.value.size + 1,
                text = text,
                time = currentTime,
                isFromUser = true
            )

            val updatedList = _messages.value + newMessage
            _messages.value = updatedList

            saveMessages(updatedList)
        }
    }

    private fun saveMessages(list: List<Message>) {
        viewModelScope.launch(Dispatchers.IO) { // Gunakan Dispatchers.IO agar UI tidak lag saat menyimpan banyak teks
            val jsonString = gson.toJson(list)
            dataStore.edit { preferences ->
                preferences[CHAT_HISTORY_KEY] = jsonString
            }
        }
    }
}

// 3. Factory untuk membuat ViewModel yang membutuhkan parameter DataStore
class ChatViewModelFactory(private val dataStore: DataStore<Preferences>) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChatViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ChatViewModel(dataStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}