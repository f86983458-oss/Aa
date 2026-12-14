package com.xit.companion.data

import androidx.compose.runtime.mutableStateMapOf

// Guarda o estado atual de todos os switches e sliders.
// "mutableStateMapOf" avisa a tela quando algo muda.
class ConfigState {
    val enabled = mutableStateMapOf<String, Boolean>()
    val values = mutableStateMapOf<String, Int>()

    init {
        // Começa com os valores padrão de cada módulo.
        XitModules.all.forEach { m ->
            enabled[m.key] = (m.key == "hud")   // só o HUD começa ligado
            m.sliders.forEach { s -> values[s.key] = s.default }
        }
    }
}
