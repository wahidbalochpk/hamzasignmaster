package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.RequestQuote
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuoteScreen
import com.example.ui.theme.HamzaSignMasterTheme
import com.example.ui.viewmodel.AppDestination
import com.example.ui.viewmodel.SignMasterViewModel
import com.example.util.ContactIntents

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            HamzaSignMasterTheme(darkTheme = true) {
                HamzaSignMasterApp()
            }
        }
    }
}

private data class NavTabItem(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val appNavTabs = listOf(
    NavTabItem(
        destination = AppDestination.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    NavTabItem(
        destination = AppDestination.GALLERY,
        labelRes = R.string.nav_gallery,
        selectedIcon = Icons.Filled.Collections,
        unselectedIcon = Icons.Outlined.Collections
    ),
    NavTabItem(
        destination = AppDestination.QUOTE,
        labelRes = R.string.nav_quote,
        selectedIcon = Icons.Filled.RequestQuote,
        unselectedIcon = Icons.Outlined.RequestQuote
    ),
    NavTabItem(
        destination = AppDestination.CONTACT,
        labelRes = R.string.nav_contact,
        selectedIcon = Icons.Filled.LocationOn,
        unselectedIcon = Icons.Outlined.LocationOn
    )
)

@Composable
fun HamzaSignMasterApp(
    viewModel: SignMasterViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val savedQuotes by viewModel.savedQuoteRequests.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(uiState.snackbarMessage) {
        val message = uiState.snackbarMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearSnackbar()
        }
    }

    BackHandler(enabled = uiState.inspectedProject != null) {
        viewModel.inspectProject(null)
    }

    BackHandler(enabled = uiState.inspectedProject == null && uiState.currentTab != AppDestination.HOME) {
        viewModel.selectTab(AppDestination.HOME)
    }

    val openGeneralWhatsApp = {
        ContactIntents.openWhatsApp(
            context = context,
            whatsappDigits = uiState.shopContact.whatsappDigits,
            message = ContactIntents.buildGeneralGreetingMessage()
        )
    }

    val dialShop = {
        ContactIntents.dialShop(
            context = context,
            phoneDisplay = uiState.shopContact.phoneDisplay
        )
    }

    val openMaps = {
        ContactIntents.openShopInMaps(
            context = context,
            contact = uiState.shopContact
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp
                    ) {
                        appNavTabs.forEach { tab ->
                            val selected = uiState.currentTab == tab.destination
                            val label = stringResource(tab.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab.destination) },
                                icon = {
                                    NavTabIcon(
                                        tab = tab,
                                        selected = selected,
                                        savedCount = savedQuotes.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_${tab.destination.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        appNavTabs.forEach { tab ->
                            val selected = uiState.currentTab == tab.destination
                            val label = stringResource(tab.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab.destination) },
                                icon = {
                                    NavTabIcon(
                                        tab = tab,
                                        selected = selected,
                                        savedCount = savedQuotes.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("rail_${tab.destination.route}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    when (uiState.currentTab) {
                        AppDestination.HOME -> {
                            HomeScreen(
                                shopContact = uiState.shopContact,
                                onOpenGalleryCategory = { category ->
                                    viewModel.openGalleryForCategory(category)
                                },
                                onOpenQuoteForCategory = { category ->
                                    viewModel.prefillQuoteFromCategory(category)
                                },
                                onOpenLocationTab = {
                                    viewModel.selectTab(AppDestination.CONTACT)
                                },
                                onWhatsAppClick = openGeneralWhatsApp,
                                onCallClick = dialShop,
                                onOpenMapsClick = openMaps
                            )
                        }

                        AppDestination.GALLERY -> {
                            GalleryScreen(
                                allProjects = viewModel.portfolioProjects,
                                selectedCategory = uiState.selectedGalleryFilter,
                                inspectedProject = uiState.inspectedProject,
                                onSelectCategory = { viewModel.setGalleryFilter(it) },
                                onInspectProject = { viewModel.inspectProject(it) },
                                onRequestQuoteForProject = { project ->
                                    viewModel.prefillQuoteFromCategory(
                                        category = project.category,
                                        referenceTitle = project.title
                                    )
                                },
                                onWhatsAppProject = { project ->
                                    ContactIntents.openWhatsApp(
                                        context = context,
                                        whatsappDigits = uiState.shopContact.whatsappDigits,
                                        message = ContactIntents.buildProjectInquiryMessage(
                                            projectTitle = project.title,
                                            categoryTitle = project.category.title,
                                            typicalSize = project.typicalSize
                                        )
                                    )
                                }
                            )
                        }

                        AppDestination.QUOTE -> {
                            QuoteScreen(
                                subTabIndex = uiState.quoteSubTabIndex,
                                formState = uiState.quoteForm,
                                savedRequests = savedQuotes,
                                onSelectSubTab = { viewModel.setQuoteSubTab(it) },
                                onUpdateForm = { viewModel.updateQuoteForm(it) },
                                onSubmitAndSendWhatsApp = {
                                    viewModel.submitQuoteRequest(sendViaWhatsApp = true) { saved ->
                                        ContactIntents.openWhatsApp(
                                            context = context,
                                            whatsappDigits = uiState.shopContact.whatsappDigits,
                                            message = ContactIntents.buildQuoteWhatsAppMessage(saved)
                                        )
                                    }
                                },
                                onSaveRequestLocally = {
                                    viewModel.submitQuoteRequest(sendViaWhatsApp = false)
                                },
                                onSendExistingOnWhatsApp = { request ->
                                    viewModel.markRequestSentViaWhatsApp(request.id)
                                    ContactIntents.openWhatsApp(
                                        context = context,
                                        whatsappDigits = uiState.shopContact.whatsappDigits,
                                        message = ContactIntents.buildQuoteWhatsAppMessage(request)
                                    )
                                },
                                onCallShop = dialShop,
                                onDeleteRequest = { viewModel.deleteQuoteRequest(it) }
                            )
                        }

                        AppDestination.CONTACT -> {
                            ContactScreen(
                                shopContact = uiState.shopContact,
                                showEditNumberDialog = uiState.showEditNumberDialog,
                                onWhatsAppClick = openGeneralWhatsApp,
                                onCallClick = dialShop,
                                onOpenMapsClick = openMaps,
                                onStartQuoteClick = { viewModel.selectTab(AppDestination.QUOTE) },
                                onOpenEditNumber = { viewModel.setEditNumberDialogVisible(true) },
                                onDismissEditNumber = { viewModel.setEditNumberDialogVisible(false) },
                                onSaveShopNumber = { viewModel.updateShopContactNumber(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NavTabIcon(
    tab: NavTabItem,
    selected: Boolean,
    savedCount: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    val description = stringResource(tab.labelRes)
    if (tab.destination == AppDestination.QUOTE && savedCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ) {
                    Text(text = savedCount.coerceAtMost(99).toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = description)
        }
    } else {
        Icon(imageVector = icon, contentDescription = description)
    }
}
