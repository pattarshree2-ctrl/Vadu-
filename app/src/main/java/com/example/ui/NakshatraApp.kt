package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.AppLanguage
import com.example.data.model.AppTab
import com.example.data.model.NakshatraStrings
import com.example.ui.screens.BiodataScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.RegistrationScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.MintBackground
import com.example.ui.theme.NakshatraTheme
import com.example.ui.theme.NavyHeader
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.RoyalBluePrimary
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TealAccent
import com.example.ui.theme.TextSecondaryMuted
import com.example.ui.viewmodel.NakshatraViewModel
import kotlinx.coroutines.launch

private data class NavTabSpec(
    val tab: AppTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val activeColor: Color
)

@Composable
fun NakshatraApp(viewModel: NakshatraViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(viewModel) {
        viewModel.snackbarMessage.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    NakshatraTheme(language = state.language) {
        if (state.showWelcome) {
            WelcomeScreen(
                language = state.language,
                onSelectLanguage = viewModel::selectLanguage,
                onContinue = viewModel::enterApp
            )
            return@NakshatraTheme
        }

        // Back button from secondary tabs returns to Home tab
        if (state.selectedProfile == null && state.activeTab != AppTab.HOME) {
            BackHandler {
                viewModel.selectTab(AppTab.HOME)
            }
        }

        val tabs = remember(state.language) {
            listOf(
                NavTabSpec(
                    tab = AppTab.HOME,
                    label = NakshatraStrings.navHome(state.language),
                    selectedIcon = Icons.Rounded.Home,
                    unselectedIcon = Icons.Outlined.Home,
                    activeColor = TealAccent
                ),
                NavTabSpec(
                    tab = AppTab.SEARCH,
                    label = NakshatraStrings.navSearch(state.language),
                    selectedIcon = Icons.Rounded.Search,
                    unselectedIcon = Icons.Outlined.Search,
                    activeColor = RoyalBluePrimary
                ),
                NavTabSpec(
                    tab = AppTab.ADD,
                    label = NakshatraStrings.navAdd(state.language),
                    selectedIcon = Icons.Rounded.AddCircle,
                    unselectedIcon = Icons.Outlined.AddCircleOutline,
                    activeColor = NavyHeader
                ),
                NavTabSpec(
                    tab = AppTab.SAVED,
                    label = NakshatraStrings.navSaved(state.language),
                    selectedIcon = Icons.Rounded.Favorite,
                    unselectedIcon = Icons.Outlined.FavoriteBorder,
                    activeColor = CrimsonPrimary
                ),
                NavTabSpec(
                    tab = AppTab.SETTINGS,
                    label = NakshatraStrings.navSettings(state.language),
                    selectedIcon = Icons.Rounded.Person,
                    unselectedIcon = Icons.Outlined.PersonOutline,
                    activeColor = PurplePrimary
                )
            )
        }

        val activeAccent = tabs.firstOrNull { it.tab == state.activeTab }?.activeColor ?: TealAccent

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = MintBackground,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = { SnackbarHost(snackbarHostState) },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            containerColor = SurfaceWhite,
                            tonalElevation = 8.dp
                        ) {
                            tabs.forEach { spec ->
                                val selected = state.selectedProfile == null && state.activeTab == spec.tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(spec.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) spec.selectedIcon else spec.unselectedIcon,
                                            contentDescription = spec.label,
                                            modifier = Modifier.size(if (spec.tab == AppTab.ADD) 28.dp else 24.dp)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = spec.label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = spec.activeColor,
                                        selectedTextColor = spec.activeColor,
                                        indicatorColor = spec.activeColor.copy(alpha = 0.14f),
                                        unselectedIconColor = TextSecondaryMuted,
                                        unselectedTextColor = TextSecondaryMuted
                                    ),
                                    modifier = Modifier.testTag("nav_${spec.tab.name.lowercase()}")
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
                    if (useRail) {
                        NavigationRail(
                            containerColor = SurfaceWhite,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            tabs.forEach { spec ->
                                val selected = state.selectedProfile == null && state.activeTab == spec.tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(spec.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) spec.selectedIcon else spec.unselectedIcon,
                                            contentDescription = spec.label
                                        )
                                    },
                                    label = { Text(spec.label, maxLines = 1) },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = spec.activeColor,
                                        selectedTextColor = spec.activeColor,
                                        indicatorColor = activeAccent.copy(alpha = 0.14f),
                                        unselectedIconColor = TextSecondaryMuted,
                                        unselectedTextColor = TextSecondaryMuted
                                    ),
                                    modifier = Modifier.testTag("rail_${spec.tab.name.lowercase()}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        val selectedProfile = state.selectedProfile
                        if (selectedProfile != null) {
                            BiodataScreen(
                                profile = selectedProfile,
                                language = state.language,
                                onBack = viewModel::closeProfileDetail,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onDeleteProfile = viewModel::deleteProfile,
                                onShowMessage = { message ->
                                    scope.launch { snackbarHostState.showSnackbar(message) }
                                }
                            )
                        } else {
                            Crossfade(
                                targetState = state.activeTab,
                                label = "nakshatra_tab_transition"
                            ) { tab ->
                                when (tab) {
                                    AppTab.HOME -> HomeScreen(
                                        language = state.language,
                                        marriageType = state.marriageTypeFilter,
                                        genderFilter = state.genderFilter,
                                        hasActiveFilters = state.hasActiveSearchFilters,
                                        profiles = state.filteredProfiles,
                                        onSelectMarriageType = viewModel::setMarriageTypeFilter,
                                        onSelectGender = viewModel::setGenderFilter,
                                        onClearFilters = viewModel::resetFilters,
                                        onToggleFavorite = viewModel::toggleFavorite,
                                        onOpenProfile = viewModel::openProfile
                                    )

                                    AppTab.SEARCH -> SearchScreen(
                                        language = state.language,
                                        marriageType = state.marriageTypeFilter,
                                        genderFilter = state.genderFilter,
                                        communityFilter = state.communityFilter,
                                        districtFilter = state.districtFilter,
                                        ageMin = state.ageMin,
                                        ageMax = state.ageMax,
                                        keywordFilter = state.keywordFilter,
                                        resultCount = state.filteredProfiles.size,
                                        onSelectMarriageType = viewModel::setMarriageTypeFilter,
                                        onSelectGender = viewModel::setGenderFilter,
                                        onSelectCommunity = viewModel::setCommunityFilter,
                                        onSelectDistrict = viewModel::setDistrictFilter,
                                        onAgeRangeChange = viewModel::setAgeRange,
                                        onKeywordChange = viewModel::setKeywordFilter,
                                        onApplySearch = viewModel::applySearchFilters,
                                        onReset = viewModel::resetFilters
                                    )

                                    AppTab.ADD -> RegistrationScreen(
                                        language = state.language,
                                        form = state.form,
                                        onUpdateForm = viewModel::updateForm,
                                        onPhotoPicked = viewModel::onPhotoPicked,
                                        onSubmit = viewModel::submitNewProfile
                                    )

                                    AppTab.SAVED -> SavedScreen(
                                        language = state.language,
                                        savedProfiles = state.savedProfiles,
                                        onToggleFavorite = viewModel::toggleFavorite,
                                        onOpenProfile = viewModel::openProfile,
                                        onBrowseClick = { viewModel.selectTab(AppTab.HOME) }
                                    )

                                    AppTab.SETTINGS -> SettingsScreen(
                                        language = state.language,
                                        totalCount = state.allProfiles.size,
                                        savedCount = state.savedProfiles.size,
                                        addedByYouCount = state.userAddedCount,
                                        onSelectLanguage = viewModel::selectLanguage,
                                        onOpenWelcome = viewModel::openWelcomeScreen
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
