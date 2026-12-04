package com.example.data.local

import android.content.Context

data class ShopContactInfo(
    val shopName: String = "HAMZA SIGN MASTER",
    val phoneDisplay: String = "+92 300 2345678",
    val whatsappDigits: String = "923002345678",
    val addressShort: String = "Main Station Road, Mirpurkhas",
    val addressFull: String = "Main Station Road, Near Railway Station, Mirpurkhas, Sindh, Pakistan",
    val hours: String = "Mon – Sat · 10:00 AM – 9:00 PM",
    val sundayNote: String = "Sunday · By Appointment / WhatsApp Support",
    val latitude: Double = 25.5276,
    val longitude: Double = 69.0159
)

class ShopContactPreferences(context: Context) {
    private val prefs = context.getSharedPreferences("hsm_shop_prefs", Context.MODE_PRIVATE)

    fun loadContactInfo(): ShopContactInfo {
        val defaultInfo = ShopContactInfo()
        val savedDisplay = prefs.getString(KEY_PHONE_DISPLAY, defaultInfo.phoneDisplay)
            ?.takeIf { it.isNotBlank() } ?: defaultInfo.phoneDisplay
        val savedDigits = prefs.getString(KEY_WHATSAPP_DIGITS, defaultInfo.whatsappDigits)
            ?.takeIf { it.isNotBlank() } ?: defaultInfo.whatsappDigits
        return defaultInfo.copy(
            phoneDisplay = savedDisplay,
            whatsappDigits = savedDigits
        )
    }

    fun updateShopNumber(rawInput: String): ShopContactInfo {
        val trimmed = rawInput.trim()
        val digitsOnly = trimmed.filter { it.isDigit() }
        val normalizedWhatsApp = when {
            digitsOnly.startsWith("0") && digitsOnly.length >= 10 -> "92" + digitsOnly.drop(1)
            digitsOnly.startsWith("92") -> digitsOnly
            digitsOnly.isNotEmpty() -> digitsOnly
            else -> ShopContactInfo().whatsappDigits
        }
        val formattedDisplay = if (trimmed.isNotBlank()) trimmed else ShopContactInfo().phoneDisplay
        prefs.edit()
            .putString(KEY_PHONE_DISPLAY, formattedDisplay)
            .putString(KEY_WHATSAPP_DIGITS, normalizedWhatsApp)
            .apply()
        return loadContactInfo()
    }

    private companion object {
        const val KEY_PHONE_DISPLAY = "shop_phone_display"
        const val KEY_WHATSAPP_DIGITS = "shop_whatsapp_digits"
    }
}
