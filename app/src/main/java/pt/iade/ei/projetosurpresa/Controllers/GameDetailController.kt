package pt.iade.ei.projetosurpresa.Controllers

import pt.iade.ei.projetosurpresa.Models.GameDetailItem
import pt.iade.ei.projetosurpresa.R

class GameDetailController {

    fun GetListOfGameDetails(gameId: Int, onResult: (List<GameDetailItem>) -> Unit) {
        val list = ArrayList<GameDetailItem>()

        if (gameId == 1) { // vê que jogo foi selecionado para mostrar os gamedetails associados
            list.add(
                GameDetailItem(
                    itemname = "Super Sugofest Exclusive Anselmo Ralph",
                    itemdesc = "Very beautiful, very powerful. \nThe peak of music, no other media is needed. Praise be! \n" +
                            "⭐⭐⭐⭐⭐+ Rarity", // o sinal de mais não é simétrico, é tipo uma cruz ao contrário
                    itemprice = 79.99,
                    itemimg = R.drawable.anselmo_ralph_4,
                    id = 1
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Anselmo Stare",
                    itemdesc = "Restores 120 AH \n(Anselmo Health). \n" +
                            "⭐⭐⭐ Rarity",
                    itemprice = 1.99,
                    itemimg = R.drawable.anselmo_ralph_2,
                    id = 2
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Thinking Anselmo",
                    itemdesc = "Who knows what he's thinking? Maybe about his new platinum album on the works. God, what a guy. \n" +
                            "⭐⭐⭐⭐ Rarity",
                    itemprice = 14.99,
                    itemimg = R.drawable.anselmo_ralph_3,
                    id = 3
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Hype Anselmo Box",
                    itemdesc = "Let's Get This Party Started!!!! \n" +
                            "⭐⭐⭐⭐⭐ Rarity",
                    itemprice = 55.99,
                    itemimg = R.drawable.anselmo_ralph_5,
                    id = 4
                )
            )


            list.add(
                GameDetailItem(
                    itemname = "Vontade de Vencer",
                    itemdesc = "Super Sugofest exclusive Item. \n" +
                            "Powers up your active Anselmo Ralph's stats by 250% for 60 seconds, and fully restores their HP. \nInfinite uses." +
                            "\n⭐⭐⭐⭐⭐+ Rarity",
                    itemprice = 39.99,
                    itemimg = R.drawable.anselmo_ralph_v,
                    id = 5
                )
            )
        }

        else if (gameId == 2) {
            list.add(
                GameDetailItem(
                    itemname = "Base Set Nathaniel",
                    itemdesc =  "The basic and traditional, a stapple for a reason." +
                            "If crew's HP is 70% or above, adds +1 Intellect to all INTJ teammates.\n" +
                            "Unique Move: Linux Lashout \n(22 sec. Cooldown) \n" +
                            "Targets all enemies for 3x attack, LLM and AI-based enemies for 100% chance of Lvl 4 Defense Reduction, additional 3.5x damage.\n" +
                            "HP:    1991\n" +
                            "ATK:   1255\n" +
                            "DEF:    324\n" +
                            "INT:    500\n",
                    itemprice = 9.99,
                    itemimg = R.drawable.nathan,
                    id = 6
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Wholesome Wedding",
                    itemdesc = "(Event Card) Joyful memories that heal teammates over time. What a wonderful ceremony! \n" +
                            "Heals 500 HP per interval to all INTJ crewmates for 30 seconds",
                    itemprice = 2.99,
                    itemimg = R.drawable.nathan_2,
                    id = 7
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "The Demonightlx17 Crew ",
                    itemdesc = "(Super Sugofest Exclusive) The ones that started it all. Pirate King Nathaniel, First-Mate Luiza, Second-in-Command Nelson, Ship-Doctor Stewart and new comers Z Damiao and Rafael Ernesto. \n" +
                            "Adds +3 HP, Intellect and Fear Factor to all INTJ teammates, +8 Attack to self \n" +
                            "Unique Move: July 3rd (35 sec. Cooldown) \n" +
                            "Targets all enemies for 2x attack ignoring defense, targets all crewmates for Lvl 6 Defense, Attack and Speed boost for 30 seconds, 30% Special Cooldown Reduction.\n" +
                            "HP:    3250\n" +
                            "ATK:   1790\n" +
                            "DEF:    315\n" +
                            "INT:    780\n",
                    itemprice = 29.99,
                    itemimg = R.drawable.nathan_3,
                    id = 8
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Pre-Time Skip Nathaniel",
                    itemdesc = "From better times. His purity helps him and his teammates from certain negative effects. \n" +
                            "Adds +3 HP, Intellect and Fear Factor to all INTJ teammates, +8 Attack to self \n" +
                            "Unique Move: Honesty Impact (16 sec. Cooldown) \n" +
                            "Targets all teammates for 2x Intellect Healing, Bind, Despair and ATK Down for 20 seconds.\n" +
                            "HP:    1520\n" +
                            "ATK:   1001\n" +
                            "DEF:    205\n" +
                            "INT:    350\n",
                    itemprice = 7.99,
                    itemimg = R.drawable.nathan_4,
                    id = 9
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Arm-Linux",
                    itemdesc = "(Tool Item) Unlocks Onboard Compiling abilities.\n" +
                            "IADE and Brazil based allies get +3 Intellect and +1 Defense.",
                    itemprice = 5.99,
                    itemimg = R.drawable.nathan_5,
                    id = 10
                )
            )

        }
        else if (gameId == 3) {
            list.add(
                GameDetailItem(
                    itemname = "Iron Pickaxe",
                    itemdesc = "Breaks blocks, hearts and relationships apart, beyond repair.",
                    itemprice = 3.99,
                    itemimg = R.drawable.mildcraft_pickaxe,
                    id = 11
                )
            )


            list.add(
                GameDetailItem(
                    itemname = "Zombie",
                    itemdesc = "Zombie Zombie -e -e -e whats in your heaaaad, in your heeeeaaaad.",
                    itemprice = 8.99,
                    itemimg = R.drawable.mildcraft_zombie,
                    id = 12
                )
            )


            list.add(
                GameDetailItem(
                    itemname = "Totem",
                    itemdesc = "One last resort to save things, but is it really worth it to hold on? Maybe letting and starting things over is better than having an occupied inventory. 50% off until December 14th",
                    itemprice = 49.99,
                    itemimg = R.drawable.mildcraft_totem,
                    id = 13
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Villager",
                    itemdesc = "A friend. You can trade with him. He won't love you otherwise. Just like your real friends. You're only as loved as useful as you are.",
                    itemprice = 9.99,
                    itemimg = R.drawable.mildcraft_villager,
                    id = 14
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Mending Book",
                    itemdesc = "You can fix things, at the price of EXP. But if you don't have the experience, are you really living? Are you learning if you take your experience and diverge it into material things, and not you sense of self? Perhaps it's okay if that item gets broken. There's more of them around, but there's only one of you.",
                    itemprice = 3.99,
                    itemimg = R.drawable.mildcraft_mending_book,
                    id = 15
                )
            )

        }


        else if (gameId == 4) {

            list.add(
                GameDetailItem(
                    itemname = "Network connection lost. Attempting to reconnect…",
                    itemdesc = "Network error. I lost connection and couldn’t finish generating the response. Please try again.",
                    itemprice = 0.00,
                    itemimg = R.drawable.chatgpt,
                    id = 16
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "Seahorse Emoji Expansion Pack",
                    itemdesc = "\uD83E\uDEB8 Seahorse: \uD83D\uDC1F … actually no, that’s wrong too — the real one is → \uD83D\uDC1F?\n" +
                            "\n" +
                            "Hold on. The actual seahorse emoji is:\n" +
                            "\n" +
                            "\uD83E\uDD84? No.\n" +
                            "\uD83E\uDD90? No.\n" +
                            "Here: \uD83E\uDD84? Still wrong.\n" +
                            "\n" +
                            "Let’s settle it cleanly:\n" +
                            "\n" +
                            "✅ The real seahorse emoji is: \uD83D\uDC20? No.\n" +
                            "Actual answer: \uD83E\uDD84? No.\n" +
                            "\n" +
                            "Alright, enough guessing — here is the correct seahorse emoji:\n" +
                            "\n" +
                            "\uD83E\uDDA6? No.\n" +
                            "\n" +
                            "Final, actual correct seahorse emoji:",
                    itemprice = 0.00,
                    itemimg = R.drawable.seahorse_emoji,
                    id = 17
                )
            )

            list.add(
                GameDetailItem(
                    itemname = "You are receiving this email because we have identified suspicious activity on your account. In order to protect our platform, we have refunded and canceled your subscription. You will no longer have access to ChatGPT Plus service.",
                    itemdesc = "We take fraud prevention very seriously, and we want to ensure that our platform remains a safe and secure place for all our customers. If you believe that this action has been taken in error, we invite you to submit an appeal to have your account reinstated. Please visit help.openai.com.\n" +
                            "\n" +
                            "Thanks for your understanding.\n" +
                            "\n" +
                            "Best,\n" +
                            "The OpenAI Team",
                    itemprice = 0.00,
                    itemimg = R.drawable.chatgpt,
                    id = 18
                )
            )


        }

        onResult(list)
        // Manda a lista para o GameDetailActivity
    }
}