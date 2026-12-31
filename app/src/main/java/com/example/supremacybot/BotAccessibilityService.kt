package com.example.supremacybot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class BotAccessibilityService : AccessibilityService() {
    
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Aquí irá la interacción con el juego
    }

    override fun onInterrupt() {}
}
