package com.example.supremacybot

class BotBrain(private val ocrReader: OcrReader) {

    fun decideAction(screenText: String): String {
        return when {
            screenText.contains("Alerta", ignoreCase = true) -> "Priorizar defensa"
            screenText.contains("Recursos bajos", ignoreCase = true) -> "Recolectar recursos"
            else -> "Analizar mapa"
        }
    }
}

