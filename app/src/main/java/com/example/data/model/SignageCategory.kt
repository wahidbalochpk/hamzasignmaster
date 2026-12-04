package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.R

enum class SignageCategory(
    val id: String,
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val ratePerSqFtMinPkr: Int,
    val ratePerSqFtMaxPkr: Int,
    val typicalTurnaround: String,
    @DrawableRes val coverImageRes: Int
) {
    LED_SIGN_BOARDS(
        id = "led_sign_boards",
        title = "LED Sign Boards",
        shortTitle = "LED Boards",
        subtitle = "Weatherproof backlit channel letters & glowing shopfront fascias",
        ratePerSqFtMinPkr = 1800,
        ratePerSqFtMaxPkr = 3200,
        typicalTurnaround = "3–5 Days",
        coverImageRes = R.drawable.img_led_signboard_1796373022919
    ),
    ACRYLIC_3D(
        id = "acrylic_3d",
        title = "3D Acrylic Sign Boards",
        shortTitle = "3D Acrylic",
        subtitle = "Laser-cut mirror gold, glossy black & multi-layer raised acrylic lettering",
        ratePerSqFtMinPkr = 1400,
        ratePerSqFtMaxPkr = 2600,
        typicalTurnaround = "2–4 Days",
        coverImageRes = R.drawable.img_acrylic_3d_1796373023181
    ),
    NAME_PLATES(
        id = "name_plates",
        title = "Decorative Name Plates",
        shortTitle = "Name Plates",
        subtitle = "Engraved brass, walnut wood & illuminated luxury home and office plates",
        ratePerSqFtMinPkr = 2200,
        ratePerSqFtMaxPkr = 4200,
        typicalTurnaround = "1–3 Days",
        coverImageRes = R.drawable.img_name_plates_1796373023480
    ),
    OFFICE_3D_PRINTING(
        id = "office_3d_printing",
        title = "Office Logos & 3D Printing",
        shortTitle = "Office & 3D Print",
        subtitle = "Backlit corporate reception walls, 3D emblems & custom FDM/resin prints",
        ratePerSqFtMinPkr = 2000,
        ratePerSqFtMaxPkr = 3800,
        typicalTurnaround = "2–5 Days",
        coverImageRes = R.drawable.img_office_3d_printing_1796373024123
    );

    companion object {
        fun fromTitle(title: String): SignageCategory =
            entries.firstOrNull { it.title == title || it.shortTitle == title } ?: LED_SIGN_BOARDS
    }
}

enum class LightingFinish(val label: String, val priceMultiplier: Double) {
    WARM_WHITE_LED("Warm Gold LED Halo", 1.15),
    COOL_WHITE_LED("Crisp Daylight LED", 1.10),
    RGB_NEON_LED("RGB / Neon Glow", 1.28),
    MIRROR_GOLD_NON_LIT("Mirror Gold Acrylic (Non-Lit)", 0.90),
    MATTE_3D_PRINT("Precision 3D Printed Finish", 1.05)
}
