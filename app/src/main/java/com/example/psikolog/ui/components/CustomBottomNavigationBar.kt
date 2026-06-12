package com.example.psikolog.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.psikolog.ui.theme.CyanAccent
import com.example.psikolog.ui.theme.Typography

@Composable
fun CustomBottomNavigationBar(
    selectedIndex: Int, // Parameter untuk menentukan tab mana yang aktif
    onItemSelected: (Int) -> Unit // Callback saat tab diklik
) {
    val items = listOf("Home", "Chat", "Profil")
    val icons = listOf(Icons.Default.Home, Icons.Default.Email, Icons.Default.Person)

    NavigationBar(
        containerColor = Color(0xFF101010),
        tonalElevation = 0.dp,
    ) {
        items.forEachIndexed { index, item ->
            val isSelected = selectedIndex == index
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = icons[index],
                        contentDescription = item,
                        tint = if (isSelected) CyanAccent else Color.Gray
                    )
                },
                label = {
                    Text(
                        text = item,
                        color = if (isSelected) CyanAccent else Color.Gray,
                        style = Typography.bodySmall.copy(fontSize = 10.sp)
                    )
                },
                selected = isSelected,
                onClick = { onItemSelected(index) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}