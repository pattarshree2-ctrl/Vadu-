package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PersonSearch
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.ProfileEntity
import com.example.data.model.AppLanguage
import com.example.data.model.GenderFilter
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GenderFilterChips
import com.example.ui.components.MarriageCategoryTabs
import com.example.ui.components.NakshatraTopBar
import com.example.ui.components.ProfilePhoto
import com.example.ui.theme.GoldCream
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HeartPink
import com.example.ui.theme.MintBackground
import com.example.ui.theme.MintBackgroundBottom
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TealAccent
import com.example.ui.theme.TealHeader
import com.example.ui.theme.TealHeaderDeep
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryMuted
import com.example.ui.theme.UmberSubtitle

@Composable
fun HomeScreen(
    language: AppLanguage,
    marriageType: Int,
    genderFilter: GenderFilter,
    hasActiveFilters: Boolean,
    profiles: List<ProfileEntity>,
    onSelectMarriageType: (Int) -> Unit,
    onSelectGender: (GenderFilter) -> Unit,
    onClearFilters: () -> Unit,
    onToggleFavorite: (ProfileEntity) -> Unit,
    onOpenProfile: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(MintBackground, MintBackgroundBottom))
            )
    ) {
        NakshatraTopBar(
            title = NakshatraStrings.appName(language),
            startColor = TealHeader,
            endColor = TealHeaderDeep,
            showFreeBadge = true,
            language = language
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            MarriageCategoryTabs(
                selectedType = marriageType,
                language = language,
                activeColor = TealAccent,
                onSelect = onSelectMarriageType
            )

            GenderFilterChips(
                selected = genderFilter,
                language = language,
                onSelect = onSelectGender
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${profiles.size} ${NakshatraStrings.profilesCountSuffix(language)}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = TealHeaderDeep
                )
                if (hasActiveFilters) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = GoldCream,
                        border = BorderStroke(1.dp, GoldPrimary),
                        onClick = onClearFilters,
                        modifier = Modifier.testTag("clear_filters_chip")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = NakshatraStrings.activeFiltersNotice(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = UmberSubtitle
                            )
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = NakshatraStrings.resetFilters(language),
                                tint = UmberSubtitle,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }
        }

        if (profiles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        shape = CircleShape,
                        color = SurfaceWhite,
                        border = BorderStroke(1.5.dp, TealAccent.copy(alpha = 0.25f)),
                        modifier = Modifier.size(84.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.PersonSearch,
                                contentDescription = null,
                                tint = TealAccent,
                                modifier = Modifier.size(44.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = NakshatraStrings.noProfilesFound(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = TealHeaderDeep,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = NakshatraStrings.noProfilesTip(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondaryMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 156.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 2.dp, bottom = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(profiles, key = { it.id }) { profile ->
                    ProfileGridCard(
                        profile = profile,
                        language = language,
                        onClick = { onOpenProfile(profile.id) },
                        onToggleFavorite = { onToggleFavorite(profile) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileGridCard(
    profile: ProfileEntity,
    language: AppLanguage,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    val displayName = if (language == AppLanguage.ENGLISH && profile.nameEn.isNotBlank()) {
        profile.nameEn
    } else {
        profile.name
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("profile_card_${profile.id}"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(1.dp, TealAccent.copy(alpha = 0.22f))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(176.dp)
                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            ) {
                ProfilePhoto(
                    photoPath = profile.photoPath,
                    gender = profile.gender,
                    contentDescription = "$displayName ${stringResource(R.string.cd_profile_photo)}",
                    modifier = Modifier.fillMaxSize()
                )

                if (profile.isDemo) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = TealHeaderDeep.copy(alpha = 0.82f)
                    ) {
                        Text(
                            text = NakshatraStrings.sampleBadge(language),
                            color = SurfaceWhite,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 2.dp, top = 8.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayName,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimaryDark,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "${profile.age} ${NakshatraStrings.years(language)}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = TealAccent
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = TextSecondaryMuted,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(Modifier.width(2.dp))
                        Text(
                            text = NakshatraStrings.districtLabel(profile.district, language),
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondaryMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Minimum 48dp touch target preserved by not sizing IconButton
                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier.testTag("fav_button_${profile.id}")
                ) {
                    Icon(
                        imageVector = if (profile.isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = stringResource(
                            if (profile.isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                        ),
                        tint = HeartPink,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}
