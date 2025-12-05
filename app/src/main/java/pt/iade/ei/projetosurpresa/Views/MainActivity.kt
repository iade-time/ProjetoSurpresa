package pt.iade.ei.projetosurpresa.Views

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.*
import androidx.activity.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.*
import androidx.compose.material.icons.*
import androidx.compose.material.icons.sharp.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material.icons.twotone.*
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.BottomAppBarDefaults.bottomAppBarFabColor
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import pt.iade.ei.projetosurpresa.Controllers.*
import pt.iade.ei.projetosurpresa.Models.*
import pt.iade.ei.projetosurpresa.ui.components.GameListItem
import pt.iade.ei.projetosurpresa.ui.theme.ProjetoSurpresaTheme
import pt.iade.ei.projetosurpresa.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val gamesList = mutableStateListOf<GameItem>()
        // faz uma lista para mostrar os jogos no activity
        setContent {
            ProjetoSurpresaTheme {

                GameController().GetListOfGames { list ->
                    gamesList.addAll(list)
                }
                // chama a lista de jogos no controller, genero database
                MainView(gamesList)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainView(
    gamesList: List<GameItem>
) {
    val context = LocalContext.current
    // variavel de context, para usar onclicks e intents
    Scaffold(
        topBar = { // barra de cima, onde tá o título e icones
            TopAppBar(
                colors = topAppBarColors(
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            fontFamily = FontFamily.Monospace,
                            text = "GamesGames℗®ⓒ©™")


                        Row {
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = "Notifications",
                                )
                            }
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                )
                            }
                        }
                    }
                }
            )
        },
        bottomBar = { // barra de baixo, onde estão os icones falsos
            BottomAppBar(
                contentColor = MaterialTheme.colorScheme.primary,
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Star, contentDescription = "Featured") },
                    label = { Text("Featured") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "History") }, // icone mais parecido que encontrei
                    label = { Text("History") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()) // deixa dar scroll, para quando houver mais jogos
        ) {
            for (game in gamesList) {
                GameListItem(item = game) {
                    val intent = Intent(context, GameDetailActivity::class.java)
                    // cria um intent para passar as informações para o gamedetail

                    intent.putExtra("game_name", game.gamename)
                    intent.putExtra("game_desc", game.gamedesc)
                    intent.putExtra("game_img", game.gameimg)
                    intent.putExtra("game_id", game.id)

                    context.startActivity(intent) // inicia a outra activity
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GamePreview() {
    ProjetoSurpresaTheme {
        val gamesList = listOf(
            GameItem("Demo Game", "Desc", R.drawable.anselmo_ralph_1, 1)
        )
        MainView(gamesList)
    }
}