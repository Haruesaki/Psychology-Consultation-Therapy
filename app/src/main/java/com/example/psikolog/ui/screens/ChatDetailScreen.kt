package com.example.psikolog.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.psikolog.R
import com.example.psikolog.ui.theme.CardGray
import com.example.psikolog.ui.theme.CyanAccent
import com.example.psikolog.ui.theme.DarkGray
import com.example.psikolog.ui.theme.DeepBlack
import com.example.psikolog.ui.theme.PrimaryGradient

// Import ViewModel, Factory, Model Message, dan DataStore
import com.example.psikolog.viewmodel.ChatViewModel
import com.example.psikolog.viewmodel.ChatViewModelFactory
import com.example.psikolog.viewmodel.Message
import com.example.psikolog.viewmodel.dataStore

val LightGrayBubble = Color(0xFFE5E5E5)

@Composable
fun ChatDetailScreen(
    psikologName: String = "Psikolog",
    psikologPoto: String = "",
    onNavigateBack: () -> Unit = {}
) {
    // 1. Ambil Context aplikasi
    val context = LocalContext.current

    // 2. Inisialisasi ViewModel menggunakan Factory dan DataStore
    val viewModel: ChatViewModel = viewModel(
        factory = ChatViewModelFactory(context.dataStore)
    )

    val poppinsRegular = FontFamily(Font(R.font.poppins_regular))
    val poppinsBold = FontFamily(Font(R.font.poppins_bold))
    var messageText by remember { mutableStateOf("") }

    // Membaca (Observe) daftar pesan secara real-time dari ViewModel (DataStore)
    val messages by viewModel.messages.collectAsState()

    Scaffold(
        containerColor = DarkGray,
        topBar = {
            ChatTopBar(poppinsRegular, poppinsBold, psikologName, psikologPoto, onNavigateBack)
        },
        bottomBar = {
            ChatInputBar(
                messageText = messageText,
                onMessageChange = { messageText = it },
                poppinsRegular = poppinsRegular,
                onSend = {
                    if (messageText.isNotBlank()) {
                        // Menyimpan pesan baru ke ViewModel & DataStore
                        viewModel.sendMessage(messageText)
                        messageText = "" // Kosongkan kolom input setelah dikirim
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(messages) { message ->
                if (message.isSystemMessage) {
                    SystemMessageBubble(message = message, fontFamily = poppinsRegular)
                } else if (message.isFromUser) {
                    UserMessageBubble(message = message, regularFont = poppinsRegular)
                } else {
                    PsychologistMessageBubble(message = message, potoUrl = psikologPoto, regularFont = poppinsRegular)
                }
            }
        }
    }
}

@Composable
fun ChatTopBar(regularFont: FontFamily, boldFont: FontFamily, name: String, potoUrl: String, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DeepBlack)
            .statusBarsPadding() // Jarak aman Status Bar
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
        }

        AsyncImage(
            model = potoUrl,
            contentDescription = "Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(PrimaryGradient)
        )

        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = name, color = Color.White, fontFamily = boldFont, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(text = "Psikolog Klinis", color = CyanAccent, fontFamily = regularFont, fontSize = 12.sp)
        }
    }
}

@Composable
fun SystemMessageBubble(message: Message, fontFamily: FontFamily) {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Surface(color = if (message.text.contains("Sesi")) CardGray else Color.Transparent, shape = RoundedCornerShape(16.dp)) {
            Text(
                text = message.text,
                color = Color(0xFFAAAAAA),
                fontFamily = fontFamily,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun PsychologistMessageBubble(message: Message, potoUrl: String, regularFont: FontFamily) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Bottom) {
        AsyncImage(
            model = potoUrl,
            contentDescription = "Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(PrimaryGradient)
        )

        Spacer(modifier = Modifier.width(8.dp))
        Surface(
            color = CardGray,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 4.dp, bottomEnd = 16.dp),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = message.text, color = Color.White, fontFamily = regularFont, fontSize = 14.sp, lineHeight = 20.sp)
                Text(text = message.time, color = Color(0xFFAAAAAA), fontFamily = regularFont, fontSize = 10.sp, modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 4.dp))
            }
        }
    }
}

@Composable
fun UserMessageBubble(message: Message, regularFont: FontFamily) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
        Surface(
            color = LightGrayBubble,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp, bottomEnd = 4.dp),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = message.text, color = Color.Black, fontFamily = regularFont, fontSize = 14.sp, lineHeight = 20.sp)
                Text(text = message.time, color = Color(0xFF555555), fontFamily = regularFont, fontSize = 10.sp, modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 4.dp))
            }
        }
    }
}

@Composable
fun ChatInputBar(messageText: String, onMessageChange: (String) -> Unit, poppinsRegular: FontFamily, onSend: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DarkGray)
            .navigationBarsPadding() // Jarak aman Navigasi Bawah
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { /* TODO: Aksi tambah lampiran */ }) {
            Icon(imageVector = Icons.Default.Add, contentDescription = "Tambah Lampiran", tint = Color.White)
        }

        TextField(
            value = messageText,
            onValueChange = onMessageChange,
            placeholder = { Text("Ketik pesan...", color = Color(0xFFAAAAAA), fontFamily = poppinsRegular) },
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp),
            shape = RoundedCornerShape(24.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = CardGray,
                unfocusedContainerColor = CardGray,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            textStyle = LocalTextStyle.current.copy(fontFamily = poppinsRegular)
        )

        Box(modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(PrimaryGradient), contentAlignment = Alignment.Center) {
            IconButton(onClick = onSend) {
                Icon(imageVector = Icons.AutoMirrored.Filled.Send, contentDescription = "Kirim", tint = Color.Black)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatDetailScreenPreview() {
    ChatDetailScreen()
}