package pt.iade.ei.projetosurpresa.Models

class GameDetailItem (
    val itemname: String,
    val itemdesc: String,
    val itemprice: Double,
    val itemimg: Int,
    val id: Int = 0 // não tem nenhum uso agora, mas pode ter no futuro, caso queira chamar um gamedetail especifico
)
