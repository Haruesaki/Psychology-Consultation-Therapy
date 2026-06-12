package com.example.psikolog.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.psikolog.R
import com.example.psikolog.model.Psikolog
import com.example.psikolog.ui.components.CustomBottomNavigationBar
import com.example.psikolog.ui.theme.*
import com.example.psikolog.viewmodel.PsikologUiState
import com.example.psikolog.viewmodel.PsikologViewModel

@Composable
fun HomeScreen(
    viewModel: PsikologViewModel = viewModel(),
    onNavigateToBottomBar: (Int) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    HomeScreenContent(uiState = uiState, onNavigateToBottomBar = onNavigateToBottomBar)
}

@Composable
fun HomeScreenContent(uiState: PsikologUiState, onNavigateToBottomBar: (Int) -> Unit) {
    val poppinsRegular = FontFamily(Font(R.font.poppins_regular))
    val poppinsBold = FontFamily(Font(R.font.poppins_bold))

    Scaffold(
        containerColor = DeepBlack,
        topBar = {
            HomeTopBar(poppinsBold = poppinsBold)
        },
        bottomBar = {
            CustomBottomNavigationBar(
                selectedIndex = 0,
                onItemSelected = onNavigateToBottomBar
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (uiState) {
                is PsikologUiState.Loading -> {
                    CircularProgressIndicator(
                        color = CyanAccent,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is PsikologUiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = Color(0xFFFF5252),
                        fontFamily = poppinsRegular,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
                is PsikologUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.list) { psikolog ->
                            PostItemCard(
                                psikolog = psikolog,
                                regularFont = poppinsRegular,
                                boldFont = poppinsBold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeTopBar(poppinsBold: FontFamily) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DeepBlack)
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .windowInsetsPadding(WindowInsets.statusBars), // Jarak aman Status Bar dikembalikan ke sini
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(onClick = { /* TODO: Buka Drawer Menu */ }) {
            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.logo_app),
                contentDescription = "Logo Peace Path",
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Peace Path",
                color = CyanAccent,
                fontFamily = poppinsBold,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, CyanAccent, CircleShape)
                .background(CardGray),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = Icons.Default.Person, contentDescription = "Profil", tint = Color.White, modifier = Modifier.size(24.dp))
        }
    }
}

@Composable
fun PostItemCard(psikolog: Psikolog, regularFont: FontFamily, boldFont: FontFamily) {
    // State untuk fitur interaksi
    var isLiked by remember { mutableStateOf(false) }
    var showFullImage by remember { mutableStateOf(false) }

    // Simulasi Like Counter (Di real app ini di-handle ViewModel)
    val baseLikes = 120
    val currentLikes = if (isLiked) baseLikes + 1 else baseLikes

    // Dialog untuk melihat gambar full (Jika showFullImage == true)
    if (showFullImage && psikolog.potoPostingan.isNotEmpty()) {
        PostImageDetailDialog(
            psikolog = psikolog,
            regularFont = regularFont,
            boldFont = boldFont,
            onDismiss = { showFullImage = false }
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = CardGray),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            // Header Post
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = psikolog.potoProfil,
                    contentDescription = "Avatar ${psikolog.nama}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(PrimaryGradient)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = psikolog.nama, color = Color.White, fontFamily = boldFont, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Verified", tint = CyanAccent, modifier = Modifier.size(14.dp))
                    }
                    Text(
                        text = "${psikolog.nickname} • Baru saja", color = Color(0xFFAAAAAA), fontFamily = regularFont, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(onClick = { }, modifier = Modifier.size(24.dp)) {
                    Icon(imageVector = Icons.Default.MoreVert, contentDescription = "Opsi", tint = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(text = psikolog.deskripsiPostingan, color = Color.White, fontFamily = regularFont, fontSize = 14.sp, lineHeight = 22.sp)

            // Gambar Postingan
            if (psikolog.potoPostingan.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                AsyncImage(
                    model = psikolog.potoPostingan,
                    contentDescription = "Gambar Postingan",
                    contentScale = ContentScale.Crop, // Di Feed dipotong rapi (Crop)
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, Color(0xFF333333), RoundedCornerShape(12.dp))
                        .clickable { showFullImage = true } // Klik untuk melihat full
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Baris Aksi
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                // Tombol Like Interaktif
                PostActionButton(
                    icon = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    count = currentLikes.toString(),
                    fontFamily = regularFont,
                    tint = if (isLiked) Color(0xFFE91E63) else Color(0xFFAAAAAA), // Merah Pink jika di-like
                    onClick = { isLiked = !isLiked }
                )
                PostActionButton(icon = Icons.Default.Email, count = "12", fontFamily = regularFont)
                PostActionButton(icon = Icons.Default.Share, count = "4", fontFamily = regularFont)
            }
        }
    }
}

// Dialog Tampilan Gambar Full Ratio & Konteks Postingan
@Composable
fun PostImageDetailDialog(
    psikolog: Psikolog,
    regularFont: FontFamily,
    boldFont: FontFamily,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false, // Agar bisa full screen
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = DeepBlack.copy(alpha = 0.95f) // Gelap transparan elegan
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header Viewer
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Transparent)
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Tutup", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Detail Postingan", color = Color.White, fontFamily = boldFont, fontSize = 18.sp)
                }

                // Identitas Pemilik Postingan
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = psikolog.potoProfil,
                        contentDescription = "Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(40.dp).clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(psikolog.nama, color = Color.White, fontFamily = boldFont, fontSize = 15.sp)
                        Text(psikolog.nickname, color = Color.Gray, fontFamily = regularFont, fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Gambar Full (Fit Ratio)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f), // Menghabiskan sisa ruang tengah
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = psikolog.potoPostingan,
                        contentDescription = "Gambar Full",
                        contentScale = ContentScale.Fit, // FULL RATIO, tidak dipotong
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Deskripsi di bawah gambar
                Surface(
                    color = Color(0xFF101010), // Sedikit lebih terang dari latar
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = psikolog.deskripsiPostingan,
                        color = Color.White,
                        fontFamily = regularFont,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        modifier = Modifier
                            .padding(16.dp)
                            .navigationBarsPadding() // Aman dari tombol navigasi bawah
                    )
                }
            }
        }
    }
}

@Composable
fun PostActionButton(
    icon: ImageVector,
    count: String,
    fontFamily: FontFamily,
    tint: Color = Color(0xFFAAAAAA),
    onClick: () -> Unit = {}
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null, // Menghilangkan efek ripple abu-abu yang mengganggu
                onClick = onClick
            )
            .padding(end = 16.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = count, color = tint, fontFamily = fontFamily, fontSize = 12.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    TestTheme {
        HomeScreenContent(
            uiState = PsikologUiState.Success(list = emptyList()),
            onNavigateToBottomBar = {}
        )
    }
}