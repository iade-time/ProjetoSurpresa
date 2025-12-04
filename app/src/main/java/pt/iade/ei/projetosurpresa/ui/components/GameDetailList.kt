package pt.iade.ei.projetosurpresa.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable // Import this
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import pt.iade.ei.projetosurpresa.Models.*
import pt.iade.ei.projetosurpresa.ui.theme.ProjetoSurpresaTheme
import pt.iade.ei.projetosurpresa.R

@Composable
fun GameDetailListItem(
    itemname: String,
    itemdesc: String,
    itemprice: Double,
    @DrawableRes itemimg : Int,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
    ) {

        Image(
            painter = painterResource(itemimg),
            contentDescription = "$itemname",
            modifier = Modifier
                .padding(end = 16.dp)
                .height(120.dp)
        )

        Column(
            modifier = Modifier
                .height(100.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            )
            { // o texto ocupa o espaço possivel todo até ao preço, neste caso, para o preço não desaparecer

                Text(
                    text = "$itemname",
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 16.sp
                )

                Text("$itemdesc",
                    color = Color.Gray,
                    maxLines = 2, //se a descrição for maior que 2 linhas, corta e adiciona reticencias (não 3 pontos, os ellipsis mesmo)
                    overflow = TextOverflow.Ellipsis,
                    softWrap = true                     // better safe than sushi
                )
            }

            Column {
                Text(
                    text = "${itemprice}€",
                )
            }
        }
    }
}

@Composable
fun GameDetailListItem(
    item: GameDetailItem,
    onClick: () -> Unit
) {
    GameDetailListItem( // função intermediária vai para o gamedetail
        itemname = item.itemname,
        itemdesc = item.itemdesc,
        itemprice = item.itemprice,
        itemimg = item.itemimg,
        onClick = onClick
    )
}

@Preview(showBackground = true)
@Composable
fun GameDetailListItemPreview() {
    val item = GameDetailItem(
        itemname = "Anselmo Raph's World GameDetail",
        itemdesc = "Mini Anselmo for all your Anselmo needs. Mini Anselmo for all your Anselmo needs.",
        itemprice = 19.99,
        itemimg = R.drawable.anselmo_ralph_3
    )

    ProjetoSurpresaTheme {
        GameDetailListItem(item, onClick = {})
    }
}