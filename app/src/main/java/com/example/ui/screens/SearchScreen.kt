package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.GenderFilter
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GenderFilterChips
import com.example.ui.components.GoldFiligreeTitle
import com.example.ui.components.GradientActionButton
import com.example.ui.components.MarriageCategoryTabs
import com.example.ui.components.NakshatraTopBar
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.RoyalBlueHeader
import com.example.ui.theme.RoyalBluePrimary
import com.example.ui.theme.SkyBackground
import com.example.ui.theme.SkyFieldBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryMuted

@Composable
fun SearchScreen(
    language: AppLanguage,
    marriageType: Int,
    genderFilter: GenderFilter,
    communityFilter: String,
    districtFilter: String,
    ageMin: Float,
    ageMax: Float,
    keywordFilter: String,
    resultCount: Int,
    onSelectMarriageType: (Int) -> Unit,
    onSelectGender: (GenderFilter) -> Unit,
    onSelectCommunity: (String) -> Unit,
    onSelectDistrict: (String) -> Unit,
    onAgeRangeChange: (Float, Float) -> Unit,
    onKeywordChange: (String) -> Unit,
    onApplySearch: () -> Unit,
    onReset: () -> Unit
) {
    var showMoreFilters by remember { mutableStateOf(keywordFilter.isNotBlank()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(SkyBackground, SurfaceWhite))
            )
    ) {
        NakshatraTopBar(
            title = NakshatraStrings.appName(language),
            startColor = RoyalBluePrimary,
            endColor = RoyalBlueHeader
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                GoldFiligreeTitle(
                    title = NakshatraStrings.titleSearch(language),
                    icon = Icons.Rounded.Search,
                    textColor = RoyalBlueHeader,
                    accentColor = GoldPrimary
                )

                MarriageCategoryTabs(
                    selectedType = marriageType,
                    language = language,
                    activeColor = RoyalBluePrimary,
                    onSelect = onSelectMarriageType
                )

                GenderFilterChips(
                    selected = genderFilter,
                    language = language,
                    onSelect = onSelectGender
                )

                LocalizedDropdownField(
                    label = NakshatraStrings.community(language),
                    selectedKey = communityFilter,
                    items = NakshatraStrings.communities,
                    language = language,
                    leadingIcon = Icons.Rounded.Groups,
                    onSelect = onSelectCommunity,
                    testTag = "search_community_dropdown"
                )

                LocalizedDropdownField(
                    label = NakshatraStrings.district(language),
                    selectedKey = districtFilter,
                    items = NakshatraStrings.districts,
                    language = language,
                    leadingIcon = Icons.Rounded.LocationOn,
                    onSelect = onSelectDistrict,
                    testTag = "search_district_dropdown"
                )

                // Age Range Slider Card
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.2.dp, SkyFieldBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
                        Text(
                            text = "${NakshatraStrings.age(language)} : ${ageMin.toInt()} – ${ageMax.toInt()} ${NakshatraStrings.years(language)}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = RoyalBlueHeader
                        )
                        Spacer(Modifier.height(6.dp))
                        RangeSlider(
                            value = ageMin..ageMax,
                            onValueChange = { range ->
                                onAgeRangeChange(range.start, range.endInclusive)
                            },
                            valueRange = 21f..80f,
                            steps = 58,
                            colors = SliderDefaults.colors(
                                thumbColor = GoldPrimary,
                                activeTrackColor = RoyalBluePrimary,
                                inactiveTrackColor = SkyFieldBorder.copy(alpha = 0.45f)
                            ),
                            modifier = Modifier.testTag("search_age_slider")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${ageMin.toInt()}",
                                style = MaterialTheme.typography.labelMedium,
                                color = RoyalBluePrimary
                            )
                            Text(
                                text = "${ageMax.toInt()}",
                                style = MaterialTheme.typography.labelMedium,
                                color = RoyalBluePrimary
                            )
                        }
                    }
                }

                // Expandable "More Details" filter card
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.2.dp, SkyFieldBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showMoreFilters = !showMoreFilters }
                                .padding(horizontal = 16.dp, vertical = 14.dp)
                                .testTag("more_details_toggle"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.FilterList,
                                contentDescription = null,
                                tint = RoyalBluePrimary
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = NakshatraStrings.moreDetails(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlueHeader,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (showMoreFilters) Icons.Rounded.KeyboardArrowUp else Icons.Rounded.KeyboardArrowDown,
                                contentDescription = null,
                                tint = RoyalBluePrimary
                            )
                        }
                        AnimatedVisibility(visible = showMoreFilters) {
                            OutlinedTextField(
                                value = keywordFilter,
                                onValueChange = onKeywordChange,
                                label = { Text(NakshatraStrings.keywordHint(language)) },
                                singleLine = true,
                                leadingIcon = {
                                    Icon(Icons.Rounded.Search, contentDescription = null, tint = RoyalBluePrimary)
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = RoyalBluePrimary,
                                    unfocusedBorderColor = SkyFieldBorder
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 14.dp, end = 14.dp, bottom = 14.dp)
                                    .testTag("search_keyword_input")
                            )
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))

                GradientActionButton(
                    text = "${NakshatraStrings.searchButton(language)} ($resultCount)",
                    icon = Icons.Rounded.Search,
                    startColor = RoyalBlueHeader,
                    endColor = RoyalBluePrimary,
                    borderColor = GoldBright,
                    onClick = onApplySearch,
                    testTag = "search_apply_button"
                )

                TextButton(
                    onClick = onReset,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .height(48.dp)
                        .testTag("search_reset_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null,
                        tint = RoyalBluePrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = NakshatraStrings.resetFilters(language),
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBluePrimary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocalizedDropdownField(
    label: String,
    selectedKey: String,
    items: Map<String, List<String>>,
    language: AppLanguage,
    leadingIcon: ImageVector,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    darkTheme: Boolean = false,
    testTag: String = "dropdown_field"
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedText = items[selectedKey]?.getOrNull(language.ordinal) ?: selectedKey

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selectedText,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = if (darkTheme) GoldBright else RoyalBluePrimary
                )
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = RoundedCornerShape(16.dp),
            colors = if (darkTheme) {
                OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = com.example.ui.theme.NavyFieldBg,
                    unfocusedContainerColor = com.example.ui.theme.NavyFieldBg,
                    focusedBorderColor = com.example.ui.theme.CyanGlow,
                    unfocusedBorderColor = com.example.ui.theme.NavyFieldBorder,
                    focusedTextColor = SurfaceWhite,
                    unfocusedTextColor = SurfaceWhite,
                    focusedLabelColor = com.example.ui.theme.CyanGlow,
                    unfocusedLabelColor = SurfaceWhite.copy(alpha = 0.78f),
                    focusedTrailingIconColor = com.example.ui.theme.CyanGlow,
                    unfocusedTrailingIconColor = SurfaceWhite.copy(alpha = 0.75f)
                )
            } else {
                OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceWhite,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedBorderColor = RoyalBluePrimary,
                    unfocusedBorderColor = SkyFieldBorder,
                    focusedTextColor = TextPrimaryDark,
                    unfocusedTextColor = TextPrimaryDark,
                    focusedLabelColor = RoyalBluePrimary,
                    unfocusedLabelColor = TextSecondaryMuted
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .testTag(testTag)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { (key, labels) ->
                DropdownMenuItem(
                    text = { Text(labels.getOrNull(language.ordinal) ?: key) },
                    onClick = {
                        onSelect(key)
                        expanded = false
                    }
                )
            }
        }
    }
}
