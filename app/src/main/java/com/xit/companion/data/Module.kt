package com.xit.companion.data

data class XitSlider(
    val key: String,
    val label: String,
    val min: Int,
    val max: Int,
    val default: Int
)

data class XitModule(
    val key: String,
    val name: String,
    val emoji: String,
    val category: String,
    val description: String,
    val sliders: List<XitSlider> = emptyList()
)

object XitModules {
    val categories = listOf("Movimento", "Combate", "Visual")

    val all = listOf(
        XitModule("fly", "Fly", "FL", "Movimento", "Voar livremente",
            listOf(XitSlider("flySpeed", "Velocidade", 1, 10, 3))),
        XitModule("speed", "Speed", "SP", "Movimento", "Corre mais rapido",
            listOf(XitSlider("speedLevel", "Nivel", 1, 10, 3))),
        XitModule("highJump", "High Jump", "HJ", "Movimento", "Pulo alto",
            listOf(XitSlider("jumpLevel", "Nivel", 1, 10, 3))),
        XitModule("noFall", "No Fall", "NF", "Movimento", "Sem dano de queda"),
        XitModule("spider", "Spider", "SD", "Movimento", "Sobe paredes"),
        XitModule("autoSprint", "Sprint automatico", "AS", "Movimento", "Aproximado com Speed I"),

        XitModule("killAura", "KillAura", "KA", "Combate", "Ataca alvos proximos",
            listOf(
                XitSlider("kaRange", "Alcance", 2, 8, 4),
                XitSlider("kaCps", "Ataques por segundo", 1, 20, 8),
                XitSlider("kaDamage", "Dano", 1, 20, 6)
            )),
        XitModule("autoTotem", "Auto Totem", "AT", "Combate", "Mantem um totem na mao secundaria"),
        XitModule("autoHeal", "Auto Heal", "AH", "Combate", "Cura quando a vida fica baixa",
            listOf(XitSlider("healBelow", "Curar abaixo de (HP)", 2, 18, 8))),
        XitModule("reach", "Reach", "RE", "Combate", "Botao direito com espada ou machado ataca longe",
            listOf(XitSlider("reachDist", "Distancia", 4, 12, 6))),
        XitModule("antiKb", "Anti-Knockback", "KB", "Combate", "Reduz o empurrao"),

        XitModule("fullbright", "Fullbright", "FB", "Visual", "Visao noturna"),
        XitModule("esp", "ESP", "ES", "Visual", "Marca mobs e jogadores proximos",
            listOf(XitSlider("espRange", "Alcance", 8, 64, 24))),
        XitModule("hud", "Coordenadas + TPS", "HD", "Visual", "Mostra XYZ e TPS na tela")
    )
}
