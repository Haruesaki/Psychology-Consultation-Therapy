package com.example.psikolog.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.psikolog.ui.theme.*
import com.example.psikolog.ui.components.CustomBottomNavigationBar

@Composable
fun ProfilSreen(
    onNavigateToBottomBar: (Int) -> Unit = {} // Parameter Navigasi Baru
) {
    Scaffold(
        containerColor = DeepBlack,
        bottomBar = {
            CustomBottomNavigationBar(
                selectedIndex = 2,
                onItemSelected = onNavigateToBottomBar // Trigger navigasi
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(text = "Profil", style = Typography.titleMedium, color = Color.White)

            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(PrimaryGradient)
                    .padding(3.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().clip(CircleShape).background(DarkGray),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Person, contentDescription = null, modifier = Modifier.size(60.dp), tint = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Haruki", style = Typography.titleLarge, color = Color.White)
            Text(text = "@harukigengster", style = Typography.bodyMedium, color = Color.Gray)

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .border(1.dp, PrimaryGradient, RoundedCornerShape(20.dp))
                    .clickable { /* Handle Edit Profil */ }
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Edit Profil", style = TextStyle(brush = PrimaryGradient, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 14.sp))
            }

            Spacer(modifier = Modifier.height(40.dp))

            ProfileMenuItem(text = "Informasi Pribadi")
            ProfileMenuItem(text = "Metode Pembayaran Tersimpan")
            ProfileMenuItem(text = "Pusat Bantuan & Syarat Ketentuan")
            ProfileMenuItem(text = "Keluar Akun", isDestructive = true)

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ... [Kode ProfilSreenPreview dan ProfileMenuItem tetap sama persis seperti sebelumnya] ...

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun ProfilSreenPreview() {
    TestTheme {
        ProfilSreen()
    }
}

@Composable
fun ProfileMenuItem(text: String, isDestructive: Boolean = false) {
    val textColor = if (isDestructive) Color(0xFFFF5252) else Color.White

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .clickable { /* Handle Menu Click */ },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                color = textColor,
                style = Typography.labelLarge
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = if (isDestructive) Color(0xFFFF5252) else Color.White
            )
        }
    }
}