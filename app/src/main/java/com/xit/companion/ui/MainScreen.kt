package com.xit.companion.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xit.companion.data.ConfigState
import com.xit.companion.data.XitModule
import com.xit.companion.data.XitModules
import kotlin.math.roundToInt

// Tela principal: barra no topo + abas de categoria + lista de módulos.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(state: ConfigState) {
    var tab by remember { mutableIntStateOf(0) }
    val category = XitModules.categories[tab]

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Xit Companion", fontWeight = FontWeight.Bold)
                        Text(
                            "Add-on para Bedrock 1.26.70",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            TabRow(
                selectedTabIndex = tab,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                XitModules.categories.forEachIndexed { i, name ->
                    Tab(selected = tab == i, onClick = { tab = i }, text = { Text(name) })
                }
            }
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(XitModules.all.filter { it.category == category }, key = { it.key }) { m ->
                    ModuleCard(m, state)
                }
            }
        }
    }
}

// Um card por módulo: ícone, nome, descrição, switch e sliders.
@Composable
fun ModuleCard(module: XitModule, state: ConfigState) {
    val on = state.enabled[module.key] == true

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(module.emoji, fontSize = 26.sp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(module.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        module.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(checked = on, onCheckedChange = { state.enabled[module.key] = it })
            }

            // Sliders só aparecem quando o módulo está ligado.
            AnimatedVisibility(visible = on && module.sliders.isNotEmpty()) {
                Column(Modifier.padding(top = 8.dp)) {
                    module.sliders.forEach { s ->
                        val v = state.values[s.key] ?: s.default
                        Row {
                            Text(s.label, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                            Text("$v", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        }
                        Slider(
                            value = v.toFloat(),
                            onValueChange = { state.values[s.key] = it.roundToInt() },
                            valueRange = s.min.toFloat()..s.max.toFloat(),
                            steps = s.max - s.min - 1
                        )
                    }
                }
            }
        }
    }
}
