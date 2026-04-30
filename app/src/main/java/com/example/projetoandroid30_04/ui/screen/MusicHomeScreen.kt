package com.example.projetoandroid30_04.ui.screen

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projetoandroid30_04.ui.component.FeaturedPLaylistCard
import com.example.projetoandroid30_04.ui.component.Header
import com.example.projetoandroid30_04.ui.component.MiniPlayer
import com.example.projetoandroid30_04.ui.component.SongItem

@Composable
fun MusicHomeScreen() {
    Scaffold(
        bottomBar = {
            MiniPlayer()
        },
        topBar = {

        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(24.dp)
        ) {

            Header()

            Spacer(modifier = Modifier.height(28.dp))

            FeaturedPLaylistCard()

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Tocadas Recentemente",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            SongItem("Kotlin of hearst", "Android on rock","04:34")
            SongItem("Total Eclipse of the Kotlin", "20 seconds do java","05:06")
            SongItem("", "","")



        }

    }
}





