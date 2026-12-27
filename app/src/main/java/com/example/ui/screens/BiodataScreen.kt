package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Height
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ProfileEntity
import com.example.data.model.AppLanguage
import com.example.data.model.MarriageType
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GoldFiligreeDivider
import com.example.ui.components.GradientActionButton
import com.example.ui.components.NakshatraTopBar
import com.example.ui.components.ProfilePhoto
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldCream
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.HeartPink
import com.example.ui.theme.LavenderBackground
import com.example.ui.theme.PurpleDeepText
import com.example.ui.theme.PurpleHeader
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryMuted
import com.example.ui.theme.UmberSubtitle
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.theme.WhatsAppGreenBright

@Composable
fun BiodataScreen(
    profile: ProfileEntity,
    language: AppLanguage,
    onBack: () -> Unit,
    onToggleFavorite: (ProfileEntity) -> Unit,
    onDeleteProfile: (ProfileEntity) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var showDeleteConfirm by remember { mutableStateOf(false) }

    BackHandler(onBack = onBack)

    val displayName = if (language == AppLanguage.ENGLISH && profile.nameEn.isNotBlank()) {
        profile.nameEn
    } else {
        profile.name
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(LavenderBackground, SurfaceWhite))
            )
    ) {
        NakshatraTopBar(
            title = NakshatraStrings.appName(language),
            startColor = PurplePrimary,
            endColor = PurpleHeader,
            showBackButton = true,
            onBackClick = onBack,
            trailingContent = {
                IconButton(
                    onClick = { onToggleFavorite(profile) },
                    modifier = Modifier.testTag("biodata_favorite_button")
                ) {
                    Icon(
                        imageVector = if (profile.isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = stringResource(
                            if (profile.isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                        ),
                        tint = if (profile.isFavorite) HeartPink else SurfaceWhite
                    )
                }
            }
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 620.dp)
                    .fillMaxWidth()
            ) {
                // Full-width rounded-bottom portrait
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(330.dp)
                        .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                        .border(
                            width = 2.dp,
                            color = GoldPrimary.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                        )
                ) {
                    ProfilePhoto(
                        photoPath = profile.photoPath,
                        gender = profile.gender,
                        contentDescription = "$displayName ${stringResource(R.string.cd_profile_photo)}",
                        modifier = Modifier.fillMaxSize()
                    )

                    if (profile.isDemo) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = PurpleHeader.copy(alpha = 0.85f),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(14.dp)
                        ) {
                            Text(
                                text = NakshatraStrings.sampleBadge(language),
                                color = GoldBright,
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "$displayName, ${profile.age}",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = PurpleDeepText
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = NakshatraStrings.districtLabel(profile.district, language),
                            style = MaterialTheme.typography.titleMedium,
                            color = PurplePrimary
                        )
                    }

                    GoldFiligreeDivider(color = GoldPrimary)

                    // Biodata detail card
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        border = BorderStroke(1.dp, PurplePrimary.copy(alpha = 0.16f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            BiodataDetailRow(
                                icon = Icons.Rounded.VolunteerActivism,
                                label = NakshatraStrings.marriageCategory(language),
                                value = if (profile.marriageType == MarriageType.FIRST) {
                                    NakshatraStrings.firstMarriage(language)
                                } else {
                                    NakshatraStrings.secondMarriage(language)
                                }
                            )
                            HorizontalDivider(color = DividerSubtle, modifier = Modifier.padding(vertical = 8.dp))
                            BiodataDetailRow(
                                icon = Icons.Rounded.Groups,
                                label = NakshatraStrings.community(language),
                                value = NakshatraStrings.communityLabel(profile.community, language)
                            )
                            HorizontalDivider(color = DividerSubtle, modifier = Modifier.padding(vertical = 8.dp))
                            BiodataDetailRow(
                                icon = Icons.Rounded.Height,
                                label = NakshatraStrings.height(language),
                                value = profile.height
                            )
                            HorizontalDivider(color = DividerSubtle, modifier = Modifier.padding(vertical = 8.dp))
                            BiodataDetailRow(
                                icon = Icons.Rounded.School,
                                label = NakshatraStrings.education(language),
                                value = profile.education
                            )
                            HorizontalDivider(color = DividerSubtle, modifier = Modifier.padding(vertical = 8.dp))
                            BiodataDetailRow(
                                icon = Icons.Rounded.Work,
                                label = NakshatraStrings.occupation(language),
                                value = profile.job
                            )
                            HorizontalDivider(color = DividerSubtle, modifier = Modifier.padding(vertical = 8.dp))
                            BiodataDetailRow(
                                icon = Icons.Rounded.FamilyRestroom,
                                label = NakshatraStrings.familyDetails(language),
                                value = profile.familyDetails.ifBlank { "-" }
                            )
                        }
                    }

                    Spacer(Modifier.height(6.dp))

                    if (!profile.isDemo && profile.phone.isNotBlank()) {
                        GradientActionButton(
                            text = NakshatraStrings.whatsappContact(language),
                            icon = Icons.Rounded.Chat,
                            startColor = WhatsAppGreen,
                            endColor = WhatsAppGreenBright,
                            borderColor = GoldBright,
                            onClick = {
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("https://wa.me/91${profile.phone}")
                                )
                                runCatching { context.startActivity(intent) }
                                    .onFailure {
                                        onShowMessage(NakshatraStrings.whatsappUnavailable(language))
                                    }
                            },
                            testTag = "whatsapp_contact_button"
                        )

                        OutlinedButton(
                            onClick = { showDeleteConfirm = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("delete_profile_button"),
                            shape = RoundedCornerShape(25.dp),
                            border = BorderStroke(1.2.dp, CrimsonPrimary.copy(alpha = 0.65f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = null,
                                tint = CrimsonPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = NakshatraStrings.deleteProfile(language),
                                color = CrimsonPrimary,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = GoldCream,
                            border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.65f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Info,
                                    contentDescription = null,
                                    tint = UmberSubtitle,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    text = NakshatraStrings.sampleProfileNote(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = UmberSubtitle
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text(NakshatraStrings.deleteConfirmTitle(language)) },
            text = { Text(NakshatraStrings.deleteConfirmBody(language)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        onDeleteProfile(profile)
                    },
                    modifier = Modifier.testTag("confirm_delete_button")
                ) {
                    Text(NakshatraStrings.delete(language), color = CrimsonPrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(NakshatraStrings.cancel(language))
                }
            }
        )
    }
}

@Composable
private fun BiodataDetailRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = LavenderBackground,
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PurplePrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondaryMuted
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimaryDark
            )
        }
    }
}
