package com.example.lootgamer

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lootgamer.data.SampleData
import com.example.lootgamer.ui.components.GameCard
import com.example.lootgamer.ui.theme.LootGamerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        val games = SampleData.games

        setContent {
            LootGamerTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { Text(text = "Name of the company", modifier = Modifier.padding(16.dp)) }

                ) { innerPadding ->

                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        items(games) { game ->
                            GameCard(game = game, onClick = { gameClicked ->

                                val intent = Intent(this@MainActivity, GameDetailActivity::class.java).apply {
                                    putExtra("GAME_OBJECT_KEY", gameClicked)
                                }
                                startActivity(intent)
                            })
                        }
                    }
                }
            }
        }
    }
}
