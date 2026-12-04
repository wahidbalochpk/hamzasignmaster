package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ShopContactInfo
import com.example.ui.components.BrandLogoEmblem
import com.example.ui.components.LuminousPillBadge
import com.example.ui.components.QuickContactActionRow
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AtelierSlate
import com.example.ui.theme.ElevatedGraphite
import com.example.ui.theme.IlluminatedGold
import com.example.ui.theme.NeonCyanAccent
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SubtleBorder

@Composable
fun ContactScreen(
    shopContact: ShopContactInfo,
    showEditNumberDialog: Boolean,
    onWhatsAppClick: () -> Unit,
    onCallClick: () -> Unit,
    onOpenMapsClick: () -> Unit,
    onStartQuoteClick: () -> Unit,
    onOpenEditNumber: () -> Unit,
    onDismissEditNumber: () -> Unit,
    onSaveShopNumber: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item(key = "contact_header") {
                SectionHeader(
                    eyebrow = "Workshop & Contact",
                    title = "Visit Hamza Sign Master"
                )
            }

            item(key = "map_card") {
                ArchitecturalLocationCard(
                    shopContact = shopContact,
                    onOpenMapsClick = onOpenMapsClick
                )
            }

            item(key = "contact_buttons") {
                QuickContactActionRow(
                    onWhatsAppClick = onWhatsAppClick,
                    onCallClick = onCallClick,
                    whatsappTag = "contact_whatsapp_button",
                    callTag = "contact_call_button"
                )
            }

            item(key = "workshop_details") {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            BrandLogoEmblem(size = 48.dp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = shopContact.shopName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = stringResource(R.string.tagline),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        ContactInfoRow(
                            icon = Icons.Filled.LocationOn,
                            label = "Workshop Address",
                            value = shopContact.addressFull
                        )

                        ContactInfoRow(
                            icon = Icons.Filled.Schedule,
                            label = "Opening Hours",
                            value = "${shopContact.hours}\n${shopContact.sundayNote}"
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Phone,
                                    contentDescription = "Workshop Phone",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(20.dp)
                                )
                                Column {
                                    Text(
                                        text = "Call & WhatsApp Hotline",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = shopContact.phoneDisplay,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            IconButton(
                                onClick = onOpenEditNumber,
                                modifier = Modifier.testTag("edit_shop_number_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Edit,
                                    contentDescription = "Update workshop phone number",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        ContactInfoRow(
                            icon = Icons.Filled.Storefront,
                            label = "Services Offered",
                            value = "LED Sign Boards · 3D Acrylic Signage · Decorative Name Plates · Office Logos · 3D Printing"
                        )
                    }
                }
            }

            item(key = "quote_cta_banner") {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    border = BorderStroke(1.dp, IlluminatedGold.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Need a Custom Board Rate?",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "Calculate size & send specs in seconds.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(
                            onClick = onStartQuoteClick,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("contact_quote_cta")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.RequestQuote,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "Quote")
                        }
                    }
                }
            }

            item(key = "contact_bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showEditNumberDialog) {
        EditShopNumberDialog(
            currentNumber = shopContact.phoneDisplay,
            onDismiss = onDismissEditNumber,
            onConfirm = onSaveShopNumber
        )
    }
}

@Composable
private fun ArchitecturalLocationCard(
    shopContact: ShopContactInfo,
    onOpenMapsClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, IlluminatedGold.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Blueprint dark backdrop
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(ObsidianVoid, AtelierSlate, ElevatedGraphite)
                        )
                    )

                    // Subtle architectural city grid
                    val gridStep = size.width / 8f
                    for (i in 1..7) {
                        val x = gridStep * i
                        drawLine(
                            color = SubtleBorder.copy(alpha = 0.4f),
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1.5f
                        )
                    }
                    val rowStep = size.height / 5f
                    for (j in 1..4) {
                        val y = rowStep * j
                        drawLine(
                            color = SubtleBorder.copy(alpha = 0.4f),
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = 1.5f
                        )
                    }

                    // Railway track dashed corridor (top-left to right)
                    drawLine(
                        color = NeonCyanAccent.copy(alpha = 0.45f),
                        start = Offset(0f, size.height * 0.28f),
                        end = Offset(size.width, size.height * 0.18f),
                        strokeWidth = 4f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(16f, 12f))
                    )

                    // Main Station Road avenue
                    drawLine(
                        color = IlluminatedGold.copy(alpha = 0.35f),
                        start = Offset(0f, size.height * 0.68f),
                        end = Offset(size.width, size.height * 0.42f),
                        strokeWidth = 22f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = IlluminatedGold.copy(alpha = 0.85f),
                        start = Offset(0f, size.height * 0.68f),
                        end = Offset(size.width, size.height * 0.42f),
                        strokeWidth = 4f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f))
                    )

                    // Cross-road near Railway Station
                    drawLine(
                        color = SubtleBorder.copy(alpha = 0.85f),
                        start = Offset(size.width * 0.56f, 0f),
                        end = Offset(size.width * 0.48f, size.height),
                        strokeWidth = 14f
                    )

                    // Glowing location beacon for Hamza Sign Master
                    val pinCenter = Offset(size.width * 0.52f, size.height * 0.54f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                IlluminatedGold.copy(alpha = 0.45f),
                                Color.Transparent
                            ),
                            center = pinCenter,
                            radius = size.minDimension * 0.28f
                        ),
                        center = pinCenter,
                        radius = size.minDimension * 0.28f
                    )
                    drawCircle(
                        color = IlluminatedGold,
                        radius = 15f,
                        center = pinCenter
                    )
                    drawCircle(
                        color = ObsidianVoid,
                        radius = 6f,
                        center = pinCenter
                    )
                }

                LuminousPillBadge(
                    text = "MIRPURKHAS · SINDH",
                    containerColor = ObsidianVoid.copy(alpha = 0.82f),
                    contentColor = NeonCyanAccent,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(14.dp)
                )

                Surface(
                    color = ObsidianVoid.copy(alpha = 0.88f),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, IlluminatedGold.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocationOn,
                            contentDescription = null,
                            tint = IlluminatedGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Column {
                            Text(
                                text = "HAMZA SIGN MASTER",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = shopContact.addressShort,
                                style = MaterialTheme.typography.labelSmall,
                                color = IlluminatedGold
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Located right on Main Station Road, Mirpurkhas — easy drop-in for live acrylic, brass & LED illumination samples.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Button(
                    onClick = onOpenMapsClick,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("contact_open_maps_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Directions,
                        contentDescription = stringResource(R.string.cd_maps_button),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Get Directions on Google Maps",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(20.dp)
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun EditShopNumberDialog(
    currentNumber: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var phoneInput by remember(currentNumber) { mutableStateOf(currentNumber) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Workshop Call & WhatsApp Number",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Update the active phone & WhatsApp number used by Call and WhatsApp buttons across the app.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = phoneInput,
                    onValueChange = { phoneInput = it },
                    label = { Text("Phone / WhatsApp Number") },
                    placeholder = { Text("+92 300 2345678") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_shop_number_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(phoneInput) },
                modifier = Modifier.testTag("save_shop_number_button")
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
