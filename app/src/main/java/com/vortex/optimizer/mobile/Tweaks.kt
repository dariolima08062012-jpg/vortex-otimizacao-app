package com.vortex.optimizer.mobile

data class MobileTweak(
    val id: String,
    val cat: String,
    val title: String,
    val desc: String,
    val tag: String? = null,
    val onCmd: String,
    val offCmd: String
)

const val CAT_SISTEMA = "Sistema"
const val CAT_ENERGIA = "Energia e CPU"
const val CAT_MEMORIA = "Memória e disco"
const val CAT_REDE = "Rede"
const val CAT_ENTRADA = "Entrada"
const val CAT_PRIVACIDADE = "Privacidade"
const val CAT_SOBRE = "Sobre"

val CATEGORIES = listOf(
    CAT_SISTEMA, CAT_ENERGIA, CAT_MEMORIA, CAT_REDE, CAT_ENTRADA, CAT_PRIVACIDADE, CAT_SOBRE
)

val TWEAKS = listOf(
    MobileTweak(
        "anim_window", CAT_SISTEMA, "Desativar animação de janelas",
        "Fecha e abre apps na hora, sem efeito de transição.",
        null, "settings put global window_animation_scale 0", "settings put global window_animation_scale 1"
    ),
    MobileTweak(
        "anim_transition", CAT_SISTEMA, "Desativar animação de transição",
        "Troca de tela instantânea entre apps.",
        null, "settings put global transition_animation_scale 0", "settings put global transition_animation_scale 1"
    ),
    MobileTweak(
        "anim_animator", CAT_SISTEMA, "Desativar duração de animador",
        "Acelera as animações internas dos apps (barras de progresso, listas, etc.).",
        null, "settings put global animator_duration_scale 0", "settings put global animator_duration_scale 1"
    ),
    MobileTweak(
        "finish_activities", CAT_SISTEMA, "Não manter atividades",
        "Fecha cada tela ao sair dela. Libera RAM, mas os apps perdem o estado em segundo plano.",
        "AVANÇADO", "settings put global always_finish_activities 1", "settings put global always_finish_activities 0"
    ),
    MobileTweak(
        "gpu_render", CAT_SISTEMA, "Forçar renderização por GPU",
        "Usa a GPU para desenhar a interface em apps 2D mais antigos. Pode não ter efeito em todo aparelho.",
        "OPCIONAL", "settings put global force_gpu_rendering 1", "settings put global force_gpu_rendering 0"
    ),

    MobileTweak(
        "app_standby", CAT_ENERGIA, "Desativar App Standby",
        "Impede o Android de hibernar apps parados por pouco uso.",
        null, "settings put global app_standby_enabled 0", "settings put global app_standby_enabled 1"
    ),
    MobileTweak(
        "adaptive_battery", CAT_ENERGIA, "Desativar Bateria Adaptável",
        "Para de restringir apps que o sistema acha que você usa pouco.",
        null,
        "settings put global adaptive_battery_management_enabled 0",
        "settings put global adaptive_battery_management_enabled 1"
    ),

    MobileTweak(
        "trim_cache", CAT_MEMORIA, "Limpar cache dos apps",
        "Libera espaço apagando o cache de todos os apps. Ação única, não tem 'desligar'.",
        null, "pm trim-caches 1G", "echo 'essa ação não tem desfazer'"
    ),

    MobileTweak(
        "wifi_scan", CAT_REDE, "Desativar varredura Wi-Fi em 2º plano",
        "Para de procurar redes com a tela apagada. Economiza bateria.",
        null, "settings put global wifi_scan_always_enabled 0", "settings put global wifi_scan_always_enabled 1"
    ),
    MobileTweak(
        "mobile_data_always", CAT_REDE, "Dados móveis sempre ativos: desligar",
        "Reduz o rádio ligado em 2º plano quando você está no Wi-Fi.",
        null, "settings put global mobile_data_always_on 0", "settings put global mobile_data_always_on 1"
    ),

    MobileTweak(
        "pointer_speed", CAT_ENTRADA, "Mouse/touchpad mais rápido",
        "Só faz diferença com mouse ou touchpad Bluetooth/USB conectado ao celular.",
        "OPCIONAL", "settings put system pointer_speed 5", "settings put system pointer_speed 0"
    ),

    MobileTweak(
        "package_verifier", CAT_PRIVACIDADE, "Desativar verificação de apps (Play Protect)",
        "Instala apps mais rápido. Reduz a proteção contra apps maliciosos.",
        "AVANÇADO", "settings put global package_verifier_enable 0", "settings put global package_verifier_enable 1"
    ),
    MobileTweak(
        "master_sync", CAT_PRIVACIDADE, "Desativar sincronização automática de contas",
        "Para o Android de sincronizar e-mail, contatos e apps sozinho.",
        "OPCIONAL", "settings put global master_sync 0", "settings put global master_sync 1"
    ),
)
