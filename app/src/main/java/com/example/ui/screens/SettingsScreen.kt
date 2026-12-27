package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GoldFiligreeDivider
import com.example.ui.components.GradientActionButton
import com.example.ui.components.LanguageSelectorChips
import com.example.ui.components.NakshatraStarLogo
import com.example.ui.components.NakshatraTopBar
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LavenderBackground
import com.example.ui.theme.PurpleDeepText
import com.example.ui.theme.PurpleHeader
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TealAccent
import com.example.ui.theme.TextSecondaryMuted

@Composable
fun SettingsScreen(
    language: AppLanguage,
    totalCount: Int,
    savedCount: Int,
    addedByYouCount: Int,
    onSelectLanguage: (AppLanguage) -> Unit,
    onOpenWelcome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(LavenderBackground, SurfaceWhite))
            )
    ) {
        NakshatraTopBar(
            title = NakshatraStrings.titleSettings(language),
            startColor = PurplePrimary,
            endColor = PurpleHeader
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                NakshatraStarLogo(size = 96.dp)

                Text(
                    text = NakshatraStrings.appName(language),
                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = PurpleDeepText
                )

                Text(
                    text = NakshatraStrings.tagline(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = PurplePrimary
                )

                // Stats overview row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard(
                        value = totalCount.toString(),
                        label = NakshatraStrings.totalProfilesLabel(language),
                        accent = TealAccent,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        value = savedCount.toString(),
                        label = NakshatraStrings.savedProfilesLabel(language),
                        accent = CrimsonPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        value = addedByYouCount.toString(),
                        label = NakshatraStrings.addedByYouLabel(language),
                        accent = PurplePrimary,
                        modifier = Modifier.weight(1f)
                    )
                }

                GoldFiligreeDivider(color = GoldPrimary)

                // Language switcher card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, PurplePrimary.copy(alpha = 0.18f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Language,
                                contentDescription = null,
                                tint = PurplePrimary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = NakshatraStrings.chooseLanguage(language),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = PurpleDeepText
                            )
                        }
                        LanguageSelectorChips(
                            selectedLanguage = language,
                            onSelect = onSelectLanguage
                        )
                    }
                }

                GradientActionButton(
                    text = NakshatraStrings.welcomePage(language),
                    icon = Icons.Rounded.Home,
                    startColor = PurplePrimary,
                    endColor = PurpleHeader,
                    borderColor = GoldBright,
                    onClick = onOpenWelcome,
                    testTag = "settings_welcome_button"
                )

                // Local privacy notice card
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, TealAccent.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = null,
                            tint = TealAccent,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = NakshatraStrings.localPrivacyNote(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondaryMuted,
                            textAlign = TextAlign.Start
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun StatCard(
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = accent
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondaryMuted,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}
