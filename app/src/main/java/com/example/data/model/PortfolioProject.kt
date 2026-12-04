package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.R

data class PortfolioProject(
    val id: String,
    val title: String,
    val category: SignageCategory,
    val materialSpec: String,
    val lightingSpec: String,
    val typicalSize: String,
    val turnaround: String,
    val startingEstimate: String,
    val summary: String,
    val highlights: List<String>,
    @DrawableRes val imageRes: Int,
    val featured: Boolean = false
)

object ShopCatalog {

    val officialLogoRes: Int = R.drawable.img_hsm_icon_1796373022225
    val heroBannerRes: Int = R.drawable.img_led_signboard_1796373022919

    val portfolioItems: List<PortfolioProject> = listOf(
        PortfolioProject(
            id = "hsm-led-01",
            title = "Halo-Lit Boutique Fascia LED Board",
            category = SignageCategory.LED_SIGN_BOARDS,
            materialSpec = "ACP Matte Cladding + 3D Stainless & Acrylic Channel Letters",
            lightingSpec = "IP67 Waterproof Samsung Warm-White & Daylight LED Modules",
            typicalSize = "12 ft × 3 ft",
            turnaround = "4–5 Days",
            startingEstimate = "PKR 38,000+",
            summary = "Architectural commercial storefront signage engineered for high night-time visibility along busy market roads with weather-sealed LED backlighting.",
            highlights = listOf(
                "Weatherproof IP67 outdoor power supply",
                "Zero-flicker high-lumen halo diffusion",
                "On-site Mirpurkhas measurement & installation"
            ),
            imageRes = R.drawable.img_led_signboard_1796373022919,
            featured = true
        ),
        PortfolioProject(
            id = "hsm-acr-01",
            title = "Mirror Gold & Matte Black 3D Acrylic Sign",
            category = SignageCategory.ACRYLIC_3D,
            materialSpec = "5mm Cast Black Acrylic + 3mm Mirror Gold Laser-Cut Top Layer",
            lightingSpec = "Concealed Warm Amber Edge-Glow LED Strip",
            typicalSize = "4 ft × 1.5 ft",
            turnaround = "2–3 Days",
            startingEstimate = "PKR 12,500+",
            summary = "Precision CNC & laser-cut dual-layer acrylic letters with crisp bevelled edges and rich metallic sheen ideal for showrooms, salons, and boutiques.",
            highlights = listOf(
                "Scratch-resistant imported cast acrylic",
                "Laser-accurate kerf & seamless edge polish",
                "Available in Gold, Rose Gold, Silver & Black"
            ),
            imageRes = R.drawable.img_acrylic_3d_1796373023181,
            featured = true
        ),
        PortfolioProject(
            id = "hsm-np-01",
            title = "Illuminated Brass & Walnut Villa Name Plate",
            category = SignageCategory.NAME_PLATES,
            materialSpec = "Seasoned Walnut Wood Base + Laser-Engraved Brushed Brass Plate",
            lightingSpec = "Hidden 12V Warm Ambient Backlight Halo",
            typicalSize = "18 in × 8 in",
            turnaround = "2 Days",
            startingEstimate = "PKR 5,500+",
            summary = "Bespoke entrance and executive door name plates combining fine ornamental engraving with warm architectural backlighting for homes, clinics, and chambers.",
            highlights = listOf(
                "Custom English, Urdu & Arabic calligraphy",
                "Rust-proof lacquered brass & mirror studs",
                "Weather-coated finish for outdoor gates"
            ),
            imageRes = R.drawable.img_name_plates_1796373023480,
            featured = true
        ),
        PortfolioProject(
            id = "hsm-off-01",
            title = "Backlit Corporate Reception Logo & 3D Prints",
            category = SignageCategory.OFFICE_3D_PRINTING,
            materialSpec = "Brushed Gold Metallic Emblem + Multi-Color 3D Printed Lettering",
            lightingSpec = "3000K Soft Halo Reception Wall Backlighting",
            typicalSize = "6 ft × 2.5 ft",
            turnaround = "3–5 Days",
            startingEstimate = "PKR 24,000+",
            summary = "Executive lobby brand walls paired with custom 3D printed architectural models, emblem prototypes, and dimensional taglines crafted in-house.",
            highlights = listOf(
                "Exact Pantone/brand logo vector replication",
                "High-resolution multi-material 3D printing",
                "Concealed wall wiring for spotless finish"
            ),
            imageRes = R.drawable.img_office_3d_printing_1796373024123,
            featured = true
        ),
        PortfolioProject(
            id = "hsm-led-02",
            title = "Pharmacy & Mart Front-Lit LED Sign Board",
            category = SignageCategory.LED_SIGN_BOARDS,
            materialSpec = "Galvanized Iron Frame + Translucent Opal Acrylic Faces",
            lightingSpec = "High-Brightness 6500K Cool White LED Array",
            typicalSize = "10 ft × 3 ft",
            turnaround = "3–4 Days",
            startingEstimate = "PKR 28,000+",
            summary = "Ultra-bright front-lit LED box and channel letter signage designed for medical stores, marts, and main-road commercial shops needing maximum clarity.",
            highlights = listOf(
                "Low power consumption SMD LED modules",
                "1-year workshop service warranty",
                "Custom cross/icon illumination options"
            ),
            imageRes = R.drawable.img_led_signboard_1796373022919
        ),
        PortfolioProject(
            id = "hsm-acr-02",
            title = "Double-Layered 3D Raised Acrylic Counter Sign",
            category = SignageCategory.ACRYLIC_3D,
            materialSpec = "8mm Frosted Acrylic Backing + Glossy 3D Lettering",
            lightingSpec = "Optional Warm / Cool LED Standoff Glow",
            typicalSize = "3 ft × 1.5 ft",
            turnaround = "2 Days",
            startingEstimate = "PKR 9,000+",
            summary = "Refined indoor acrylic signage with chrome standoff bolts for checkout counters, clinics, real estate offices, and studio backdrops.",
            highlights = listOf(
                "Stainless chrome standoff mounting kit included",
                "UV-stable indoor/outdoor acrylic sheets",
                "Fast 48-hour workshop turnaround"
            ),
            imageRes = R.drawable.img_acrylic_3d_1796373023181
        ),
        PortfolioProject(
            id = "hsm-np-02",
            title = "Executive Desk & Chamber Name Plate Set",
            category = SignageCategory.NAME_PLATES,
            materialSpec = "Mirror Gold Acrylic + Solid Walnut Bevel Stand",
            lightingSpec = "Natural Metallic Reflection (Non-Lit)",
            typicalSize = "12 in × 4 in",
            turnaround = "1–2 Days",
            startingEstimate = "PKR 2,800+",
            summary = "Prestigious lawyer, doctor, and director desk plates with precision-cut borders and crisp custom typography crafted in Mirpurkhas.",
            highlights = listOf(
                "Matching door plate & desk stand bundles",
                "Clean laser engraving that never fades",
                "Gift-ready presentation packaging"
            ),
            imageRes = R.drawable.img_name_plates_1796373023480
        ),
        PortfolioProject(
            id = "hsm-off-02",
            title = "Custom 3D Printed Brand Emblems & Models",
            category = SignageCategory.OFFICE_3D_PRINTING,
            materialSpec = "Silk PLA+, PETG & Matte Metallic 3D Filaments",
            lightingSpec = "Optional Integrated Micro-LED Accent Base",
            typicalSize = "Custom (6 in – 36 in)",
            turnaround = "2–4 Days",
            startingEstimate = "PKR 4,500+",
            summary = "Bespoke 3D printed logos, architectural scale models, custom key-displays, and dimensional signage letters fabricated with tight dimensional accuracy.",
            highlights = listOf(
                "3D CAD modeling from sketches or 2D logos",
                "Multi-color & metallic silk filament finishes",
                "Ideal for offices, startups & gift trophies"
            ),
            imageRes = R.drawable.img_office_3d_printing_1796373024123
        )
    )
}
