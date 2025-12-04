package pt.iade.ei.projetosurpresa.Controllers

import pt.iade.ei.projetosurpresa.Models.*
import pt.iade.ei.projetosurpresa.R

class GameController {

    fun GetListOfGames(onResult: (List<GameItem>) -> Unit) {
        val list = ArrayList<GameItem>()

        list.add(
            GameItem(
                gamename = "Anselmo Ralph's World",
                gamedesc = "It's his world, but he lets us live in it cause he's a real nice guy.\n" +
                        "My pronouns are just he, not him, cause I'll never be Him. ",
                gameimg = R.drawable.anselmo_ralph_1,
                id = 1 // muito importante, para ligar os GameDetails àos games
            )
        )

        list.add(
            GameItem(
                gamename = "Miguel Boavida",
                gamedesc = "I'm a full-stack developer, creative technologist and an electronics engineer born in rainy Brazil and currently living in sunny Portugal. You can find me working on almost anything that involves electricity, both in terms of hardware and software.",
                gameimg = R.drawable.nathan_1,
                id = 2
            )
        )

        list.add(
            GameItem(
                gamename = "Mildcraft",
                gamedesc = "Place blocks, move around, do stuff. Man, I'm so tired of this life. I could've been a theater kid you know? But nooooo, I had a good grade in math! I can do science stuff! Lets go to computing engineering! I'll be fun! and easy! and worth it...",
                gameimg = R.drawable.mildcraft_logo,
                id = 3
            )
        )

        list.add(
            GameItem(
                gamename = "Totally Not AI Game",
                gamedesc = "Sure! Here's a college level description of your fake game for your masters degree: /n Real Human-Crafted Third-Person Shooter Adventure Simulator. Features include action, exploration, and zany comedy —the good kind— that is sure to make you LOL out loud!.",
                gameimg = R.drawable.real_game_image,
                id = 4
            )
        )

        onResult(list)
        // Manda a lista para o MainActivity
    }
}