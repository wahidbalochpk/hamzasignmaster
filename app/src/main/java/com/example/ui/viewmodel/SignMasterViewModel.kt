package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.QuoteRequestEntity
import com.example.data.local.ShopContactInfo
import com.example.data.local.ShopContactPreferences
import com.example.data.model.LightingFinish
import com.example.data.model.PortfolioProject
import com.example.data.model.SignageCategory
import com.example.data.repository.SignMasterRepository
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.max
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AppDestination(val route: String) {
    HOME("studio_home"),
    GALLERY("signage_gallery"),
    QUOTE("order_quote"),
    CONTACT("shop_location")
}

data class QuoteFormState(
    val selectedCategory: SignageCategory = SignageCategory.LED_SIGN_BOARDS,
    val selectedFinish: LightingFinish = LightingFinish.WARM_WHITE_LED,
    val widthFeetText: String = "6",
    val heightFeetText: String = "2",
    val customerName: String = "",
    val customerPhone: String = "",
    val businessOrSignText: String = "",
    val notes: String = "",
    val validationError: String? = null
) {
    val widthFeet: Double
        get() = widthFeetText.toDoubleOrNull()?.coerceIn(0.5, 100.0) ?: 0.0

    val heightFeet: Double
        get() = heightFeetText.toDoubleOrNull()?.coerceIn(0.5, 50.0) ?: 0.0

    val areaSqFt: Double
        get() = widthFeet * heightFeet

    val estimatedRangePkr: String
        get() {
            val effectiveArea = max(areaSqFt, 1.5)
            val minRaw = effectiveArea * selectedCategory.ratePerSqFtMinPkr * selectedFinish.priceMultiplier
            val maxRaw = effectiveArea * selectedCategory.ratePerSqFtMaxPkr * selectedFinish.priceMultiplier
            val minRounded = ((minRaw / 500.0).roundToInt() * 500).coerceAtLeast(2500)
            val maxRounded = ((maxRaw / 500.0).roundToInt() * 500).coerceAtLeast(minRounded + 1500)
            val formatter = NumberFormat.getIntegerInstance(Locale.US)
            return "PKR ${formatter.format(minRounded)} – ${formatter.format(maxRounded)}"
        }
}

data class SignMasterUiState(
    val currentTab: AppDestination = AppDestination.HOME,
    val selectedGalleryFilter: SignageCategory? = null,
    val inspectedProject: PortfolioProject? = null,
    val quoteSubTabIndex: Int = 0, // 0 = New Request, 1 = My Requests
    val quoteForm: QuoteFormState = QuoteFormState(),
    val shopContact: ShopContactInfo = ShopContactInfo(),
    val showEditNumberDialog: Boolean = false,
    val snackbarMessage: String? = null
)

class SignMasterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SignMasterRepository

    val portfolioProjects: List<PortfolioProject>

    val savedQuoteRequests: StateFlow<List<QuoteRequestEntity>>

    private val _uiState = MutableStateFlow(SignMasterUiState())
    val uiState: StateFlow<SignMasterUiState> = _uiState.asStateFlow()

    init {
        val db = AppDatabase.getInstance(application)
        val prefs = ShopContactPreferences(application)
        repository = SignMasterRepository(db.quoteRequestDao(), prefs)
        portfolioProjects = repository.portfolioProjects
        savedQuoteRequests = repository.savedQuoteRequests.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
        _uiState.update { it.copy(shopContact = repository.getShopContactInfo()) }
    }

    fun selectTab(destination: AppDestination) {
        _uiState.update { it.copy(currentTab = destination) }
    }

    fun openGalleryForCategory(category: SignageCategory?) {
        _uiState.update {
            it.copy(
                currentTab = AppDestination.GALLERY,
                selectedGalleryFilter = category
            )
        }
    }

    fun setGalleryFilter(category: SignageCategory?) {
        _uiState.update { it.copy(selectedGalleryFilter = category) }
    }

    fun inspectProject(project: PortfolioProject?) {
        _uiState.update { it.copy(inspectedProject = project) }
    }

    fun prefillQuoteFromCategory(category: SignageCategory, referenceTitle: String? = null) {
        val defaultFinish = when (category) {
            SignageCategory.LED_SIGN_BOARDS -> LightingFinish.WARM_WHITE_LED
            SignageCategory.ACRYLIC_3D -> LightingFinish.MIRROR_GOLD_NON_LIT
            SignageCategory.NAME_PLATES -> LightingFinish.WARM_WHITE_LED
            SignageCategory.OFFICE_3D_PRINTING -> LightingFinish.MATTE_3D_PRINT
        }
        val defaultWidth = if (category == SignageCategory.NAME_PLATES) "1.5" else "6"
        val defaultHeight = if (category == SignageCategory.NAME_PLATES) "0.8" else "2"
        _uiState.update { state ->
            state.copy(
                currentTab = AppDestination.QUOTE,
                inspectedProject = null,
                quoteSubTabIndex = 0,
                quoteForm = state.quoteForm.copy(
                    selectedCategory = category,
                    selectedFinish = defaultFinish,
                    widthFeetText = defaultWidth,
                    heightFeetText = defaultHeight,
                    notes = referenceTitle?.let { "Interested in design similar to: $it" } ?: state.quoteForm.notes,
                    validationError = null
                )
            )
        }
    }

    fun setQuoteSubTab(index: Int) {
        _uiState.update { it.copy(quoteSubTabIndex = index) }
    }

    fun updateQuoteForm(transform: (QuoteFormState) -> QuoteFormState) {
        _uiState.update { state ->
            state.copy(quoteForm = transform(state.quoteForm).copy(validationError = null))
        }
    }

    fun submitQuoteRequest(
        sendViaWhatsApp: Boolean,
        onSavedAndReadyForWhatsApp: (QuoteRequestEntity) -> Unit = {}
    ) {
        val form = _uiState.value.quoteForm
        val trimmedName = form.customerName.trim()
        val trimmedPhone = form.customerPhone.trim()
        val width = form.widthFeetText.toDoubleOrNull()
        val height = form.heightFeetText.toDoubleOrNull()

        val error = when {
            trimmedName.length < 2 -> "Please enter your name."
            trimmedPhone.filter { it.isDigit() }.length < 7 -> "Please enter a valid phone or WhatsApp number."
            width == null || width <= 0.0 -> "Please enter a valid width in feet."
            height == null || height <= 0.0 -> "Please enter a valid height in feet."
            else -> null
        }

        if (error != null) {
            _uiState.update { it.copy(quoteForm = it.quoteForm.copy(validationError = error)) }
            return
        }

        val refSuffix = (System.currentTimeMillis() % 9000 + 1000).toInt()
        val entity = QuoteRequestEntity(
            referenceCode = "HSM-$refSuffix",
            customerName = trimmedName,
            customerPhone = trimmedPhone,
            businessOrSignText = form.businessOrSignText.trim(),
            categoryTitle = form.selectedCategory.title,
            lightingFinish = form.selectedFinish.label,
            widthFeet = width!!,
            heightFeet = height!!,
            estimatedRangePkr = form.estimatedRangePkr,
            notes = form.notes.trim(),
            sentViaWhatsApp = sendViaWhatsApp
        )

        viewModelScope.launch {
            val insertedId = repository.saveQuoteRequest(entity)
            val savedEntity = entity.copy(id = insertedId.toInt())
            _uiState.update { state ->
                state.copy(
                    quoteSubTabIndex = 1,
                    quoteForm = QuoteFormState(
                        selectedCategory = state.quoteForm.selectedCategory,
                        selectedFinish = state.quoteForm.selectedFinish
                    ),
                    snackbarMessage = if (sendViaWhatsApp) {
                        "Quotation ${savedEntity.referenceCode} saved & opening WhatsApp"
                    } else {
                        "Quotation ${savedEntity.referenceCode} saved in My Requests"
                    }
                )
            }
            if (sendViaWhatsApp) {
                onSavedAndReadyForWhatsApp(savedEntity)
            }
        }
    }

    fun markRequestSentViaWhatsApp(id: Int) {
        viewModelScope.launch {
            repository.markSentViaWhatsApp(id)
        }
    }

    fun deleteQuoteRequest(id: Int) {
        viewModelScope.launch {
            repository.deleteQuoteRequest(id)
            _uiState.update { it.copy(snackbarMessage = "Quotation request removed") }
        }
    }

    fun setEditNumberDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showEditNumberDialog = visible) }
    }

    fun updateShopContactNumber(rawPhone: String) {
        val updated = repository.updateShopNumber(rawPhone)
        _uiState.update {
            it.copy(
                shopContact = updated,
                showEditNumberDialog = false,
                snackbarMessage = "Workshop number updated to ${updated.phoneDisplay}"
            )
        }
    }

    fun clearSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
