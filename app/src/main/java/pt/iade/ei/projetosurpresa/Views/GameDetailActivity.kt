package pt.iade.ei.projetosurpresa.Views

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.*
import androidx.compose.ui.platform.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import pt.iade.ei.projetosurpresa.Models.*
import pt.iade.ei.projetosurpresa.Controllers.*
import pt.iade.ei.projetosurpresa.R
import pt.iade.ei.projetosurpresa.ui.components.*
import pt.iade.ei.projetosurpresa.ui.theme.ProjetoSurpresaTheme
import android.widget.Toast


class GameDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val name = intent.getStringExtra("game_name") ?: "The PS5 has no games"
        val desc = intent.getStringExtra("game_desc") ?: "Sure! Here's a detailed description of your life expectancies after finishing uni: lol"
        val img = intent.getIntExtra("game_img", R.drawable.anselmo_ralph_1)
        val id = intent.getIntExtra("game_id", 0)
        // recebe os valores passados da MainActivity pelo intent

        val game = GameItem(name, desc, img, id) // põe os dados do dlc num objeto para depois ser mostrado

        setContent {
            ProjetoSurpresaTheme {

                val GameDetailList = remember { mutableStateListOf<GameDetailItem>() }
                // faz uma lista para mostrar os gamedetails

                GameDetailController().GetListOfGameDetails(id) { list ->
                    if (GameDetailList.isEmpty()) {
                        GameDetailList.addAll(list)
                    }
                }
                // busca os itens do controller, genero database

                GameDetailView(game, GameDetailList)
            }
        }
    }
}

@Composable
fun GameDetailBottomSheetContent(
    item: GameDetailItem,
    onClose: () -> Unit // para fechar a sheet, o ecrã que aparece quando clicamos num item
) {
    val context = LocalContext.current
    // contexto necessário para as mensagens de compra

    Column( // trabalho mais bonito
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = item.itemname,
            fontSize = 24.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.DarkGray)
            ) {
                Image(
                    painter = painterResource(item.itemimg),
                    contentDescription = null, // se não tiver dá erro
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = item.itemdesc,
                fontSize = 18.sp,
                color = Color.Gray,
                lineHeight = 22.sp  // mais legivel
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${item.itemprice}€",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {

                    Toast.makeText(context,
                        "Acabou de comprar o item ${item.itemname} por ${item.itemprice}€",
                        Toast.LENGTH_LONG).show()
                    // mostrar a mensagem de que um jogo foi comprado

                    onClose() // fechar a sheet
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6750A4)
                )
            ) {
                Text("Buy with 1-click")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun GameChangeImageSizeFunction(game: GameItem) {
    Row( // parte de cima que mostra a imagem e descrição do jogo
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(                        // imagem do jogo
            modifier = Modifier
                .size(200.dp)
                .padding(bottom = 20.dp)
        ) {
            Image(
                painter = painterResource(id = game.gameimg),
                contentDescription = game.gamename,
                contentScale = ContentScale.Crop
            )
        }

        Column(
            modifier = Modifier
                .padding(start = 16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Description\n",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = game.gamedesc,
                fontSize = 16.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailView(
    game: GameItem,
    GameDetailList: List<GameDetailItem>
) {
    val context = LocalContext.current

    var showSheet by remember { mutableStateOf(false) }
    var selectedGameDetail by remember { mutableStateOf<GameDetailItem?>(null) }
    // mostra a sheet quando um gamedetail é clicado
    val sheetState = rememberModalBottomSheetState()

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        (context as? Activity)?.finish()
                        // voltar para a activity anterior, quando se clica na seta
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween, // Pushes elements apart
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = game.gamename,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 24.sp
                        )

                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite"
                            )
                        }
                    }
                }
            )
        },
        //não precisa de bottom bar
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()) // deixa dar scroll
        ) {
            GameChangeImageSizeFunction(game)
            // Show game info.

            Text(
                text = "Purchasable Items",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
            )

            for (GameDetail in GameDetailList) {

                GameDetailListItem(
                    item = GameDetail, // Passa os dados deste item para aparecerem no ecrã

                    onClick = {
                        selectedGameDetail = GameDetail // quando clicado, abre o gamedetail selecionado
                        showSheet = true                // e abre o sheet
                    }
                )
            }
        }

        if (showSheet && selectedGameDetail != null) {
            ModalBottomSheet(
                onDismissRequest = { showSheet = false },// código para fechar a sheet
                sheetState = sheetState
            ) {
                GameDetailBottomSheetContent(
                    item = selectedGameDetail!!,
                    onClose = { showSheet = false }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameDetailPreview() {
    ProjetoSurpresaTheme {
        val game = GameItem("Anselmo Ralph's World", "A description about the game and about things related to it.", R.drawable.nathan, 1)
        val GameDetailList = listOf(
            GameDetailItem("Sugofest Exclusive Anselmo", "Ultra Rare Delux Anselmo", 9.99, R.drawable.anselmo_ralph_2, 1),
            GameDetailItem("Golden Mic", "Used in the 2015 Tour.", 12.99, R.drawable.anselmo_ralph_2, 2)
        )
        GameDetailView(game, GameDetailList)
    }
}