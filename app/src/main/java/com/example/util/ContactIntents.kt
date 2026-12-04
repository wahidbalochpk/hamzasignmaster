package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.local.QuoteRequestEntity
import com.example.data.local.ShopContactInfo

object ContactIntents {

    fun openWhatsApp(context: Context, whatsappDigits: String, message: String) {
        val cleanDigits = whatsappDigits.filter { it.isDigit() }
        val encodedMessage = Uri.encode(message)
        val waUri = Uri.parse("https://wa.me/$cleanDigits?text=$encodedMessage")
        val intent = Intent(Intent.ACTION_VIEW, waUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "Could not open WhatsApp or browser. Please call $cleanDigits directly.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun dialShop(context: Context, phoneDisplay: String) {
        val dialUri = Uri.parse("tel:${Uri.encode(phoneDisplay)}")
        val intent = Intent(Intent.ACTION_DIAL, dialUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "Phone dialer is unavailable. Workshop number: $phoneDisplay",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun openShopInMaps(context: Context, contact: ShopContactInfo) {
        val label = Uri.encode("Hamza Sign Master, ${contact.addressShort}")
        val geoUri = Uri.parse("geo:${contact.latitude},${contact.longitude}?q=${contact.latitude},${contact.longitude}($label)")
        val mapIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(mapIntent)
        } catch (_: ActivityNotFoundException) {
            val webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=$label")
            try {
                context.startActivity(Intent(Intent.ACTION_VIEW, webUri).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                })
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(
                    context,
                    "Location: ${contact.addressFull}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    fun buildQuoteWhatsAppMessage(request: QuoteRequestEntity): String = buildString {
        appendLine("Assalam-o-Alaikum *HAMZA SIGN MASTER*!")
        appendLine("New Customer Order / Quotation Request")
        appendLine("────────────────────────")
        appendLine("Ref ID: ${request.referenceCode}")
        appendLine("Service: ${request.categoryTitle}")
        appendLine("Finish / Lighting: ${request.lightingFinish}")
        appendLine("Size: ${formatDimension(request.widthFeet)} ft × ${formatDimension(request.heightFeet)} ft")
        appendLine("Estimated Range: ${request.estimatedRangePkr}")
        if (request.businessOrSignText.isNotBlank()) {
            appendLine("Sign Text / Brand: ${request.businessOrSignText}")
        }
        appendLine("Customer Name: ${request.customerName}")
        appendLine("Customer Phone: ${request.customerPhone}")
        if (request.notes.isNotBlank()) {
            appendLine("Details: ${request.notes}")
        }
        appendLine("────────────────────────")
        append("Please share final quotation & timeline.")
    }

    fun buildProjectInquiryMessage(projectTitle: String, categoryTitle: String, typicalSize: String): String =
        "Assalam-o-Alaikum HAMZA SIGN MASTER! I saw \"$projectTitle\" ($categoryTitle, typical size: $typicalSize) in your app gallery. Please share rates and custom options."

    fun buildGeneralGreetingMessage(): String =
        "Assalam-o-Alaikum HAMZA SIGN MASTER! I would like to inquire about custom LED sign boards, 3D acrylic signage, name plates, or 3D printing."

    private fun formatDimension(value: Double): String =
        if (value % 1.0 == 0.0) value.toInt().toString() else String.format("%.1f", value)
}
