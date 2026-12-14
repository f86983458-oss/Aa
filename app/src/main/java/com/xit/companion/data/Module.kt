package com.xit.companion.data

// Um slider de um módulo (ex.: velocidade do Fly).
// "key" é o MESMO nome usado no add-on (main.js).
data class XitSlider(
    val key: String,
    val label: String,
    val min: Int,
    val max: Int,
    val default: Int
)

// Um módulo (função) do add-on: Fly, Speed, KillAura...
data class XitModule(
    val key: String,
    val name: String,
    val emoji: String,
    val category: String,
    val description: String,
    val sliders: List<XitSlider> = emptyList()
)

// Lista central de módulos. Para adicionar uma função nova,
// inclua mais um XitModule aqui (e a mesma chave no main.js).
object XitModules {
    val categories = listOf("Movimento", "Combate", "Visual")

    val all = listOf(
        // ---- Movimento ----
        XitModule("fly", "Fly", "🕊️", "Movimento", "Voar livremente",
            listOf(XitSlider("flySpeed", "Velocidade", 1, 10, 3))),
        XitModule("speed", "Speed", "⚡", "Movimento", "Corre mais rápido",
            listOf(XitSlider("speedLevel", "Nível", 1, 10, 3))),
        XitModule("highJump", "High Jump", "🦘", "Movimento", "Pulo alto",
            listOf(XitSlider("jumpLevel", "Nível", 1, 10, 3))),
        XitModule("noFall", "No Fall", "🪂", "Movimento", "Sem dano de queda"),
        XitModule("spider", "Spider", "🕷️", "Movimento", "Sobe paredes"),
        XitModule("autoSprint", "Sprint automático", "🏃", "Movimento", "Aproximado com Speed I"),

        // ---- Combate ----
        XitModule("killAura", "KillAura", "⚔️", "Combate", "Ataca alvos próximos",
            listOf(
                XitSlider("kaRange", "Alcance", 2, 8, 4),
                XitSlider("kaCps", "Ataques por segundo", 1, 20, 8),
                XitSlider("kaDamage", "Dano", 1, 20, 6)
            )),
        XitModule("autoTotem", "Auto Totem", "🛡️", "Combate", "Mantém um totem na mão secundária"),
        XitModule("autoHeal", "Auto Heal", "❤️", "Combate", "Cura quando a vida fica baixa",
            listOf(XitSlider("healBelow", "Curar abaixo de (HP)", 2, 18, 8))),
        XitModule("reach", "Reach", "📏", "Combate", "Botão direito com espada/machado ataca longe",
            listOf(XitSlider("reachDist", "Distância", 4, 12, 6))),
        XitModule("antiKb", "Anti-Knockback", "🧱", "Combate", "Reduz o empurrão (aproximado)"),

        // ---- Visual ----
        XitModule("fullbright", "Fullbright", "💡", "Visual", "Visão noturna"),
        XitModule("esp", "ESP", "👁️", "Visual", "Marca mobs e jogadores
