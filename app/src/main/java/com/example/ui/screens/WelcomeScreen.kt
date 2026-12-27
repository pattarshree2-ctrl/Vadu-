package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GoldFiligreeDivider
import com.example.ui.components.GradientActionButton
import com.example.ui.components.LanguageSelectorChips
import com.example.ui.components.NakshatraStarLogo
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldCream
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.MaroonTitle
import com.example.ui.theme.SaffronBright
import com.example.ui.theme.SaffronLight
import com.example.ui.theme.SaffronRich
import com.example.ui.theme.UmberSubtitle
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmIvory

@Composable
fun WelcomeScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onContinue: () -> Unit
) {
    val isPreview = LocalInspectionMode.current
    val previewPainter = if (isPreview) painterResource(R.drawable.img_ganesha_welcome) else null

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SaffronBright, SaffronLight, WarmCream, WarmIvory)
                )
            )
    ) {
        val heroHeight = (maxHeight * 0.44f).coerceIn(260.dp, 400.dp)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Ornate rounded-bottom Ganesha hero banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(heroHeight)
                    .shadow(10.dp, RoundedCornerShape(bottomStart = 42.dp, bottomEnd = 42.dp))
                    .clip(RoundedCornerShape(bottomStart = 42.dp, bottomEnd = 42.dp))
                    .border(
                        width = 3.dp,
                        brush = Brush.horizontalGradient(listOf(GoldBright, GoldPrimary, GoldBright)),
                        shape = RoundedCornerShape(bottomStart = 42.dp, bottomEnd = 42.dp)
                    )
            ) {
                AsyncImage(
                    model = R.drawable.img_ganesha_welcome,
                    contentDescription = stringResource(R.string.cd_ganesha_welcome),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Soft bottom golden fade into cream
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    androidx.compose.ui.graphics.Color.Transparent,
                                    SaffronLight.copy(alpha = 0.55f)
                                )
                            )
                        )
                )
            }

            // Overlapping Nakshatra Golden Star Logo
            Box(
                modifier = Modifier
                    .offset(y = (-36).dp)
                    .padding(bottom = 0.dp),
                contentAlignment = Alignment.Center
            ) {
                NakshatraStarLogo(size = 86.dp)
            }

            Column(
                modifier = Modifier
                    .widthIn(max = 520.dp)
                    .fillMaxWidth()
                    .offset(y = (-28).dp)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = NakshatraStrings.appName(language),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 44.sp,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = MaroonTitle,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(6.dp))

                // Golden ribbon tagline badge
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = GoldCream,
                    border = BorderStroke(1.5.dp, GoldPrimary),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        text = NakshatraStrings.tagline(language),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = UmberSubtitle,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.height(14.dp))
                GoldFiligreeDivider(color = GoldPrimary)
                Spacer(Modifier.height(16.dp))

                // 4-Language Selection Chips (Kannada, English, Hindi, Marathi)
                LanguageSelectorChips(
                    selectedLanguage = language,
                    onSelect = onSelectLanguage
                )

                Spacer(Modifier.height(26.dp))

                GradientActionButton(
                    text = NakshatraStrings.continueLabel(language),
                    trailingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
                    startColor = SaffronRich,
                    endColor = SaffronBright,
                    borderColor = GoldBright,
                    onClick = onContinue,
                    testTag = "welcome_continue_button"
                )
            }

            Spacer(
                Modifier
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .height(12.dp)
            )
        }
    }
}
