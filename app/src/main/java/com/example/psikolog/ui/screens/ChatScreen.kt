package com.example.psikolog.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.psikolog.R
import com.example.psikolog.model.Psikolog
import com.example.psikolog.ui.components.CustomBottomNavigationBar
import com.example.psikolog.viewmodel.PsikologUiState
import com.example.psikolog.viewmodel.PsikologViewModel
import java.net.URLEncoder

val DeepBlack = Color(0xFF121212)
val CyanAccent = Color(0xFF00E5FF)

@Composable
fun ChatScreen(
    viewModel: PsikologViewModel = viewModel(),
    onNavigateToBottomBar: (Int) -> Unit = {},
    // Mengubah parameter untuk membawa data
    onNavigateToChatDetail: (String, String) -> Unit = { _, _ -> }
) {
    val uiState by viewModel.uiState.collectAsState()
    val poppinsRegular = FontFamily(Font(R.font.poppins_regular))
    val poppinsBold = FontFamily(Font(R.font.poppins_bold))
    val gradientCyanBlue = Brush.linearGradient(colors = listOf(CyanAccent, Color(0xFF2979FF)))

    Scaffold(
        containerColor = DeepBlack,
        bottomBar = { CustomBottomNavigationBar(selectedIndex = 1, onItemSelected = onNavigateToBottomBar) }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            Text(
                text = "Pesan", color = Color.White, fontSize = 24.sp, fontFamily = poppinsBold, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 16.dp)
            )

            Box(modifier = Modifier.fillMaxSize()) {
                when (uiState) {
                    is PsikologUiState.Loading -> CircularProgressIndicator(color = CyanAccent, modifier = Modifier.align(Alignment.Center))
                    is PsikologUiState.Error -> Text(text = (uiState as PsikologUiState.Error).message, color = Color(0xFFFF5252), fontFamily = poppinsRegular, textAlign = TextAlign.Center, modifier = Modifier.align(Alignment.Center).padding(16.dp))
                    is PsikologUiState.Success -> {
                        val listPsikolog = (uiState as PsikologUiState.Success).list
                        LazyColumn(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(listPsikolog) { psikolog ->
                                ChatItemCard(
                                    psikolog = psikolog,
                                    regularFont = poppinsRegular,
                                    boldFont = poppinsBold,
                                    gradientBrush = gradientCyanBlue,
                                    onClick = {
                                        // Encode URL foto agar tidak error saat menyebrang lewat navigasi route
                                        val encodedUrl = URLEncoder.encode(psikolog.potoProfil, "UTF-8")
                                        onNavigateToChatDetail(psikolog.nama, encodedUrl)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatItemCard(psikolog: Psikolog, regularFont: FontFamily, boldFont: FontFamily, gradientBrush: Brush, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
    ) {
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = psikolog.potoProfil, contentDescription = "Foto ${psikolog.nama}", contentScale = ContentScale.Crop,
                modifier = Modifier.size(54.dp).clip(CircleShape).background(gradientBrush)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Text(text = psikolog.nama, color = Color.White, fontFamily = boldFont, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Baru saja", color = Color(0xFFAAAAAA), fontFamily = regularFont, fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Ketuk untuk memulai obrolan dengan psikolog...", color = Color(0xFFAAAAAA), fontFamily = regularFont, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() { ChatScreen() }