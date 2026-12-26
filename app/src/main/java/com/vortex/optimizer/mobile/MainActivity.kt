package com.vortex.optimizer.mobile

import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import rikka.shizuku.Shizuku

private const val REQ_CODE = 1000

class MainActivity : ComponentActivity() {

    private var available by mutableStateOf(false)
    private var granted by mutableStateOf(false)

    private val permListener = Shizuku.OnRequestPermissionResultListener { requestCode, grantResult ->
        if (requestCode == REQ_CODE) {
            granted = grantResult == PackageManager.PERMISSION_GRANTED
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Shizuku.addRequestPermissionResultListener(permListener)
        refreshState()
        setContent {
            AppRoot(
                available = available,
                granted = granted,
                onRequestPermission = { requestPermission() },
                onRefresh = { refreshState() }
            )
        }
    }

    override fun onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permListener)
        super.onDestroy()
    }

    private fun refreshState() {
        available = ShizukuExec.isAvailable()
        granted = if (available) ShizukuExec.hasPermission() else false
    }

    private fun requestPermission() {
        if (!available) return
        if (ShizukuExec.hasPermission()) {
            granted = true
        } else {
            Shizuku.requestPermission(REQ_CODE)
        }
    }
}

private val Black = Color(0xFF000000)
private val Panel = Color(0xFF101010)
private val Panel2 = Color(0xFF1A1A1A)
private val Line = Color(0xFF2C2C2C)
private val White = Color(0xFFFFFFFF)
private val Muted = Color(0xFF8C8C8C)
private val Warn = Color(0xFFD26A6A)

@Composable
fun AppRoot(
    available: Boolean,
    granted: Boolean,
    onRequestPermission: () -> Unit,
    onRefresh: () -> Unit
) {
    MaterialTheme(colorScheme = darkColorScheme(background = Black, surface = Panel, primary = White)) {
        Surface(color = Black, modifier = Modifier.fillMaxSize()) {
            if (!granted) {
                GateScreen(available, onRequestPermission, onRefresh)
            } else {
                Panel(onRefresh = onRefresh)
            }
        }
    }
}

@Composable
fun GateScreen(available: Boolean, onRequest: () -> Unit, onRefresh: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("VORTEX OPTIMIZER", color = White, fontSize = 28.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(8.dp))
        Text("Painel otimizador nível hacker.", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(32.dp))
        if (!available) {
            Text(
                "Shizuku não encontrado ou não está rodando.\nInstale o app Shizuku, pareie e inicie o serviço, depois volte aqui.",
                color = Warn,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onRefresh) { Text("Verificar de novo") }
        } else {
            Text(
                "O app precisa da permissão do Shizuku para aplicar os ajustes.",
                color = Muted,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onRequest) { Text("Pedir permissão") }
        }
    }
}

@Composable
fun Panel(onRefresh: () -> Unit) {
    val ctx = LocalContext.current
    val prefs = remember { ctx.getSharedPreferences("vortex_state", Context.MODE_PRIVATE) }
    var cat by remember { mutableStateOf(CAT_SISTEMA) }
    val log = remember { mutableStateListOf("Painel iniciado.") }
    val states = remember {
        mutableStateMapOf<String, Boolean>().apply {
            TWEAKS.forEach { put(it.id, prefs.getBoolean(it.id, false)) }
        }
    }

    fun applyTweak(t: MobileTweak, on: Boolean) {
        val cmd = if (on) t.onCmd else t.offCmd
        ShizukuExec.run(cmd)
            .onSuccess {
                states[t.id] = on
                prefs.edit().putBoolean(t.id, on).apply()
                log.add(0, "${t.title}: OK (${if (on) "ligado" else "desligado"})")
            }
            .onFailure {
                log.add(0, "${t.title}: FALHA — ${it.message}")
            }
    }

    Row(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .width(120.dp)
                .fillMaxHeight()
                .background(Panel)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp)
        ) {
            Text("VORTEX", color = White, fontWeight = FontWeight.Black, fontSize = 16.sp, modifier = Modifier.padding(horizontal = 12.dp))
            Text("OPTIMIZER", color = White, fontWeight = FontWeight.Black, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 12.dp))
            Spacer(Modifier.height(16.dp))
            CATEGORIES.forEach { c ->
                val on = c == cat
                Text(
                    c,
                    color = if (on) Black else Muted,
                    fontSize = 12.sp,
                    fontWeight = if (on) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (on) White else Color.Transparent)
                        .clickable { cat = c }
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
        }
        Spacer(Modifier.width(1.dp).fillMaxHeight().background(Line))
        Column(Modifier.weight(1f).fillMaxHeight().padding(16.dp)) {
            if (cat == CAT_SOBRE) {
                AboutContent()
            } else {
                Text(cat, color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Ligue a chave para aplicar e desligue para desfazer.", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                LazyColumn(Modifier.weight(1f)) {
                    items(TWEAKS.filter { it.cat == cat }) { t ->
                        TweakRow(t, states[t.id] == true) { on -> applyTweak(t, on) }
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Column(
                Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Panel)
                    .verticalScroll(rememberScrollState())
                    .padding(8.dp)
            ) {
                log.forEach { Text(it, color = Muted, fontSize = 11.sp) }
            }
        }
    }
}

@Composable
fun AboutContent() {
    Column(Modifier.verticalScroll(rememberScrollState())) {
        Text("VORTEX OPTIMIZER", color = White, fontSize = 24.sp, fontWeight = FontWeight.Black)
        Text("Painel otimizador nível hacker.", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(16.dp))
        listOf(
            "O que é" to "Painel de otimização para Android via Shizuku, com ajustes de sistema, energia, memória, rede, entrada e privacidade.",
            "Como usar" to "Instale e abra o Shizuku, dê permissão a este app e ligue a chave de um ajuste para aplicar. Desligue para desfazer.",
            "Atenção" to "Itens AVANÇADO podem reduzir a segurança ou o multitarefa. Leia a descrição antes de ligar."
        ).forEach { (title, text) ->
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .background(Panel)
                    .padding(12.dp)
            ) {
                Text(title, color = White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(text, color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun TweakRow(t: MobileTweak, on: Boolean, onToggle: (Boolean) -> Unit) {
    Column {
        Row(
            Modifier
                .fillMaxWidth()
                .background(Panel2)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Row {
                    Text(t.title, color = White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    if (t.tag != null) {
                        Spacer(Modifier.width(6.dp))
                        Text(t.tag, color = Warn, fontSize = 10.sp)
                    }
                }
                Text(t.desc, color = Muted, fontSize = 12.sp)
            }
            Switch(checked = on, onCheckedChange = onToggle)
        }
        Spacer(Modifier.height(6.dp))
    }
}
