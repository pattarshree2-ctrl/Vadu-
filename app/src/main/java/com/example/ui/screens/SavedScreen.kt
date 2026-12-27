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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LocationOn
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
import com.example.R
import com.example.data.local.ProfileEntity
import com.example.data.model.AppLanguage
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GoldFiligreeTitle
import com.example.ui.components.GradientActionButton
import com.example.ui.components.NakshatraTopBar
import com.example.ui.components.ProfilePhoto
import com.example.ui.theme.BlushBackground
import com.example.ui.theme.CrimsonHeader
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HeartPink
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryMuted

@Composable
fun SavedScreen(
    language: AppLanguage,
    savedProfiles: List<ProfileEntity>,
    onToggleFavorite: (ProfileEntity) -> Unit,
    onOpenProfile: (String) -> Unit,
    onBrowseClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(BlushBackground, SurfaceWhite))
            )
    ) {
        NakshatraTopBar(
            title = NakshatraStrings.appName(language),
            startColor = CrimsonPrimary,
            endColor = CrimsonHeader
        )

        if (savedProfiles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.widthIn(max = 360.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        shape = CircleShape,
                        color = SurfaceWhite,
                        border = BorderStroke(1.5.dp, CrimsonPrimary.copy(alpha = 0.25f)),
                        modifier = Modifier.size(88.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.FavoriteBorder,
                                contentDescription = null,
                                tint = CrimsonPrimary,
                                modifier = Modifier.size(44.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(
                        text = NakshatraStrings.noSavedProfiles(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = CrimsonHeader,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = NakshatraStrings.noSavedTip(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondaryMuted,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(22.dp))
                    GradientActionButton(
                        text = NakshatraStrings.browseMatches(language),
                        icon = Icons.Rounded.Explore,
                        startColor = CrimsonPrimary,
                        endColor = CrimsonHeader,
                        borderColor = GoldBright,
                        onClick = onBrowseClick,
                        testTag = "saved_browse_button"
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Box(modifier = Modifier.padding(bottom = 6.dp)) {
                        GoldFiligreeTitle(
                            title = NakshatraStrings.titleSaved(language),
                            icon = Icons.Rounded.FavoriteBorder,
                            textColor = CrimsonHeader,
                            accentColor = GoldPrimary
                        )
                    }
                }

                items(savedProfiles, key = { it.id }) { profile ->
                    SavedProfileCard(
                        profile = profile,
                        language = language,
                        onClick = { onOpenProfile(profile.id) },
                        onRemove = { onToggleFavorite(profile) }
                    )
                }
            }
        }
    }
}

@Composable
private fun SavedProfileCard(
    profile: ProfileEntity,
    language: AppLanguage,
    onClick: () -> Unit,
    onRemove: () -> Unit
) {
    val displayName = if (language == AppLanguage.ENGLISH && profile.nameEn.isNotBlank()) {
        profile.nameEn
    } else {
        profile.name
    }

    Card(
        modifier = Modifier
            .widthIn(max = 600.dp)
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("saved_card_${profile.id}"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, CrimsonPrimary.copy(alpha = 0.2f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .clip(CircleShape)
                    .background(BlushBackground)
            ) {
                ProfilePhoto(
                    photoPath = profile.photoPath,
                    gender = profile.gender,
                    contentDescription = "$displayName ${stringResource(R.string.cd_profile_photo)}",
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(Modifier.width(14.dp))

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
                    style = MaterialTheme.typography.bodyMedium,
                    color = CrimsonHeader
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(15.dp)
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

            IconButton(
                onClick = onRemove,
                modifier = Modifier.testTag("saved_remove_${profile.id}")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = stringResource(R.string.cd_favorite_remove),
                    tint = HeartPink,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
