package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.QuoteRequestEntity
import com.example.data.model.LightingFinish
import com.example.data.model.SignageCategory
import com.example.ui.components.LuminousPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.IlluminatedGold
import com.example.ui.theme.NeonCyanAccent
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.theme.WhatsAppGreenDark
import com.example.ui.viewmodel.QuoteFormState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuoteScreen(
    subTabIndex: Int,
    formState: QuoteFormState,
    savedRequests: List<QuoteRequestEntity>,
    onSelectSubTab: (Int) -> Unit,
    onUpdateForm: ((QuoteFormState) -> QuoteFormState) -> Unit,
    onSubmitAndSendWhatsApp: () -> Unit,
    onSaveRequestLocally: () -> Unit,
    onSendExistingOnWhatsApp: (QuoteRequestEntity) -> Unit,
    onCallShop: () -> Unit,
    onDeleteRequest: (Int) -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "quote_header") {
                SectionHeader(
                    eyebrow = "Customer Orders",
                    title = "Order & Quotation Request"
                )
            }

            item(key = "quote_mode_toggle") {
                QuoteSubTabToggle(
                    selectedIndex = subTabIndex,
                    savedCount = savedRequests.size,
                    onSelect = onSelectSubTab
                )
            }

            if (subTabIndex == 0) {
                item(key = "category_picker") {
                    FormSectionCard(title = "1. Select Sign Board / Service") {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SignageCategory.entries.forEach { category ->
                                FilterChip(
                                    selected = formState.selectedCategory == category,
                                    onClick = {
                                        onUpdateForm { it.copy(selectedCategory = category) }
                                    },
                                    label = {
                                        Text(
                                            text = category.shortTitle,
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("quote_cat_${category.id}")
                                )
                            }
                        }
                    }
                }

                item(key = "finish_picker") {
                    FormSectionCard(title = "2. Lighting & Finish Style") {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            LightingFinish.entries.forEach { finish ->
                                FilterChip(
                                    selected = formState.selectedFinish == finish,
                                    onClick = {
                                        onUpdateForm { it.copy(selectedFinish = finish) }
                                    },
                                    label = {
                                        Text(
                                            text = finish.label,
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Medium
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("quote_finish_${finish.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                item(key = "size_and_estimate") {
                    FormSectionCard(title = "3. Approximate Size & Rough Estimate") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AtelierTextField(
                                value = formState.widthFeetText,
                                onValueChange = { input ->
                                    onUpdateForm { it.copy(widthFeetText = input.filter { ch -> ch.isDigit() || ch == '.' }) }
                                },
                                label = "Width (ft)",
                                placeholder = "e.g. 6",
                                keyboardType = KeyboardType.Decimal,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quote_width_input")
                            )
                            AtelierTextField(
                                value = formState.heightFeetText,
                                onValueChange = { input ->
                                    onUpdateForm { it.copy(heightFeetText = input.filter { ch -> ch.isDigit() || ch == '.' }) }
                                },
                                label = "Height (ft)",
                                placeholder = "e.g. 2",
                                keyboardType = KeyboardType.Decimal,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quote_height_input")
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primaryContainer,
                                            MaterialTheme.colorScheme.secondaryContainer
                                        )
                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .padding(14.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "ESTIMATED WORKSHOP RANGE",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = IlluminatedGold
                                    )
                                    Text(
                                        text = String.format(Locale.US, "%.1f sq.ft", formState.areaSqFt),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = NeonCyanAccent
                                    )
                                }
                                Text(
                                    text = formState.estimatedRangePkr,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Indicative estimate · Final quote confirmed after design & site check.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                item(key = "customer_details") {
                    FormSectionCard(title = "4. Your Contact & Board Details") {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            AtelierTextField(
                                value = formState.customerName,
                                onValueChange = { value ->
                                    onUpdateForm { it.copy(customerName = value) }
                                },
                                label = "Your Full Name *",
                                placeholder = "e.g. Bilal Ahmed",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quote_name_input")
                            )

                            AtelierTextField(
                                value = formState.customerPhone,
                                onValueChange = { value ->
                                    onUpdateForm { it.copy(customerPhone = value) }
                                },
                                label = "Phone / WhatsApp Number *",
                                placeholder = "e.g. 0300-1234567",
                                keyboardType = KeyboardType.Phone,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quote_phone_input")
                            )

                            AtelierTextField(
                                value = formState.businessOrSignText,
                                onValueChange = { value ->
                                    onUpdateForm { it.copy(businessOrSignText = value) }
                                },
                                label = "Shop / Name Plate / Logo Text",
                                placeholder = "e.g. Al-Madina Pharmacy or Dr. Sana Clinic",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quote_sign_text_input")
                            )

                            AtelierTextField(
                                value = formState.notes,
                                onValueChange = { value ->
                                    onUpdateForm { it.copy(notes = value) }
                                },
                                label = "Colors, Location or Installation Notes",
                                placeholder = "Share color theme, Urdu/English text, or installation address...",
                                singleLine = false,
                                minLines = 3,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quote_notes_input")
                            )
                        }
                    }
                }

                if (formState.validationError != null) {
                    item(key = "validation_error") {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ErrorOutline,
                                    contentDescription = "Validation error",
                                    tint = MaterialTheme.colorScheme.error
                                )
                                Text(
                                    text = formState.validationError,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }

                item(key = "submit_buttons") {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onSubmitAndSendWhatsApp,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = WhatsAppGreen,
                                contentColor = WhatsAppGreenDark
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("submit_whatsapp_quote_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Save & Send Quotation on WhatsApp",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedButton(
                            onClick = onSaveRequestLocally,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("save_local_quote_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.BookmarkAdd,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Save Request to My Quotes",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            } else {
                if (savedRequests.isEmpty()) {
                    item(key = "empty_requests") {
                        EmptyRequestsCard(onStartNew = { onSelectSubTab(0) })
                    }
                } else {
                    items(savedRequests, key = { it.id }) { request ->
                        SavedQuoteRequestCard(
                            request = request,
                            onSendWhatsApp = { onSendExistingOnWhatsApp(request) },
                            onCallShop = onCallShop,
                            onDelete = { onDeleteRequest(request.id) }
                        )
                    }
                }
            }

            item(key = "quote_bottom_space") {
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}

@Composable
private fun QuoteSubTabToggle(
    selectedIndex: Int,
    savedCount: Int,
    onSelect: (Int) -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            SubTabButton(
                label = "New Request",
                selected = selectedIndex == 0,
                onClick = { onSelect(0) },
                tag = "quote_tab_new",
                modifier = Modifier.weight(1f)
            )
            SubTabButton(
                label = "My Requests ($savedCount)",
                selected = selectedIndex == 1,
                onClick = { onSelect(1) },
                tag = "quote_tab_saved",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun SubTabButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        modifier = modifier
            .height(48.dp)
            .testTag(tag)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
private fun FormSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            content()
        }
    }
}

@Composable
private fun AtelierTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = {
            Text(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)
            )
        },
        singleLine = singleLine,
        minLines = minLines,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            cursorColor = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier
    )
}

@Composable
private fun SavedQuoteRequestCard(
    request: QuoteRequestEntity,
    onSendWhatsApp: () -> Unit,
    onCallShop: () -> Unit,
    onDelete: () -> Unit
) {
    val dateFormatted = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
        .format(Date(request.createdAt))

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_quote_card_${request.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LuminousPillBadge(text = request.referenceCode)
                    LuminousPillBadge(
                        text = if (request.sentViaWhatsApp) "SENT VIA WHATSAPP" else "SAVED DRAFT",
                        containerColor = if (request.sentViaWhatsApp) {
                            WhatsAppGreen.copy(alpha = 0.16f)
                        } else {
                            MaterialTheme.colorScheme.secondaryContainer
                        },
                        contentColor = if (request.sentViaWhatsApp) WhatsAppGreen else NeonCyanAccent
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_quote_${request.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Delete quotation request",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = request.categoryTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (request.businessOrSignText.isNotBlank()) {
                Text(
                    text = "Sign Text: \"${request.businessOrSignText}\"",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                text = "${request.lightingFinish} · ${request.widthFeet} ft × ${request.heightFeet} ft",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = request.estimatedRangePkr,
                    style = MaterialTheme.typography.labelMedium,
                    color = NeonCyanAccent,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = dateFormatted,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onSendWhatsApp,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppGreen,
                        contentColor = WhatsAppGreenDark
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("resend_whatsapp_${request.id}")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (request.sentViaWhatsApp) "Resend WA" else "Send on WA",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                OutlinedButton(
                    onClick = onCallShop,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, IlluminatedGold.copy(alpha = 0.6f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = IlluminatedGold),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("saved_call_${request.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Call,
                        contentDescription = "Call Workshop",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Call",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyRequestsCard(onStartNew: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Description,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = "No Quotation Requests Yet",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Create your custom LED sign board, 3D acrylic, name plate, or 3D printing quotation to get an instant range and send it directly to Hamza Sign Master.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(
                onClick = onStartNew,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("empty_create_quote_button")
            ) {
                Text(text = "Create First Quotation")
            }
        }
    }
}
