package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Man
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Woman
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.GenderFilter
import com.example.data.model.MarriageType
import com.example.data.model.NakshatraStrings
import com.example.ui.theme.BrideChipAccent
import com.example.ui.theme.BrideChipBg
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldCream
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.GroomChipAccent
import com.example.ui.theme.GroomChipBg
import com.example.ui.theme.MaroonTitle
import com.example.ui.theme.RubyHeart
import com.example.ui.theme.SaffronBright
import com.example.ui.theme.SaffronRich
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.UmberSubtitle
import java.io.File

/**
 * Custom Canvas 8-pointed radiant golden Nakshatra star emblem with interlocked wedding rings.
 */
@Composable
fun NakshatraStarLogo(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp
) {
    val cd = stringResource(R.string.cd_nakshatra_logo)
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = cd }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val outerR = minOf(w, h) * 0.48f
        val innerR = minOf(w, h) * 0.27f

        // 8-pointed star path
        val starPath = Path().apply {
            for (i in 0 until 16) {
                val angle = Math.toRadians((i * 22.5) - 90.0)
                val r = if (i % 2 == 0) outerR else innerR
                val x = cx + (r * Math.cos(angle)).toFloat()
                val y = cy + (r * Math.sin(angle)).toFloat()
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }

        val goldBrush = Brush.linearGradient(
            colors = listOf(GoldBright, GoldPrimary, GoldDeep),
            start = Offset(0f, 0f),
            end = Offset(w, h)
        )
        drawPath(starPath, brush = goldBrush)
        drawPath(starPath, color = GoldCream, style = Stroke(width = w * 0.032f))

        // Deep ruby medallion center
        val discR = minOf(w, h) * 0.25f
        drawCircle(color = RubyHeart, radius = discR, center = Offset(cx, cy))
        drawCircle(
            color = GoldBright,
            radius = discR,
            center = Offset(cx, cy),
            style = Stroke(width = w * 0.028f)
        )

        // Interlocked golden wedding rings
        val ringR = discR * 0.46f
        val ringOffset = ringR * 0.56f
        val ringStroke = Stroke(width = w * 0.045f)
        drawCircle(
            color = GoldPrimary,
            radius = ringR,
            center = Offset(cx - ringOffset, cy),
            style = ringStroke
        )
        drawCircle(
            color = GoldBright,
            radius = ringR,
            center = Offset(cx + ringOffset, cy),
            style = ringStroke
        )
    }
}

/**
 * Decorative golden filigree divider / scroll matching the traditional South Indian matrimony aesthetic.
 */
@Composable
fun GoldFiligreeDivider(
    modifier: Modifier = Modifier,
    color: Color = GoldPrimary
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(20.dp)
    ) {
        val w = size.width
        val cy = size.height / 2f
        val center = w / 2f
        val lineStroke = Stroke(width = 1.6.dp.toPx())

        drawLine(color = color.copy(alpha = 0.7f), start = Offset(w * 0.06f, cy), end = Offset(center - 22f, cy), strokeWidth = 1.3.dp.toPx())
        drawLine(color = color.copy(alpha = 0.7f), start = Offset(center + 22f, cy), end = Offset(w * 0.94f, cy), strokeWidth = 1.3.dp.toPx())

        // Center diamond flourish
        val d = 6.dp.toPx()
        val diamond = Path().apply {
            moveTo(center, cy - d)
            lineTo(center + d, cy)
            lineTo(center, cy + d)
            lineTo(center - d, cy)
            close()
        }
        drawPath(diamond, color = color)

        // Side tiny dots
        drawCircle(color = color, radius = 2.5.dp.toPx(), center = Offset(center - 16f, cy))
        drawCircle(color = color, radius = 2.5.dp.toPx(), center = Offset(center + 16f, cy))

        // Subtle curved end curls
        drawArc(
            color = color.copy(alpha = 0.85f),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.04f, cy - 6.dp.toPx()),
            size = Size(12.dp.toPx(), 12.dp.toPx()),
            style = lineStroke
        )
        drawArc(
            color = color.copy(alpha = 0.85f),
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.96f - 12.dp.toPx(), cy - 6.dp.toPx()),
            size = Size(12.dp.toPx(), 12.dp.toPx()),
            style = lineStroke
        )
    }
}

/**
 * Festive section heading flanked with golden side flourishes.
 */
@Composable
fun GoldFiligreeTitle(
    title: String,
    icon: ImageVector? = null,
    textColor: Color = RoyalOrDark(title),
    accentColor: Color = GoldPrimary,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Canvas(modifier = Modifier.width(34.dp).height(14.dp)) {
            val cy = size.height / 2f
            drawLine(accentColor.copy(alpha = 0.85f), Offset(0f, cy), Offset(size.width, cy), 1.6.dp.toPx())
            drawCircle(accentColor, 3.dp.toPx(), Offset(size.width - 2.dp.toPx(), cy))
        }
        Spacer(Modifier.width(10.dp))
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(26.dp)
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.width(10.dp))
        Canvas(modifier = Modifier.width(34.dp).height(14.dp)) {
            val cy = size.height / 2f
            drawLine(accentColor.copy(alpha = 0.85f), Offset(0f, cy), Offset(size.width, cy), 1.6.dp.toPx())
            drawCircle(accentColor, 3.dp.toPx(), Offset(2.dp.toPx(), cy))
        }
    }
}

private fun RoyalOrDark(title: String): Color = MaroonTitle

/**
 * Festive Header Bar with golden temple corner filigree arcs, edge-to-edge status bar inset handling,
 * optional Back arrow, Nakshatra star emblem, title, and optional "100% Free" golden badge.
 */
@Composable
fun NakshatraTopBar(
    title: String,
    startColor: Color,
    endColor: Color,
    showBackButton: Boolean = false,
    onBackClick: () -> Unit = {},
    showFreeBadge: Boolean = false,
    language: AppLanguage = AppLanguage.KANNADA,
    onLanguageClick: (() -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(colors = listOf(startColor, endColor))
            )
            .drawBehind {
                // Ornate golden bottom trim
                drawRect(
                    brush = Brush.horizontalGradient(
                        listOf(GoldDeep, GoldBright, GoldPrimary, GoldBright, GoldDeep)
                    ),
                    topLeft = Offset(0f, size.height - 3.dp.toPx()),
                    size = Size(size.width, 3.dp.toPx())
                )
                // Decorative corner filigree arcs
                val arcStroke = Stroke(width = 2.dp.toPx())
                drawArc(
                    color = GoldPrimary.copy(alpha = 0.55f),
                    startAngle = 0f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(-28.dp.toPx(), -14.dp.toPx()),
                    size = Size(58.dp.toPx(), 58.dp.toPx()),
                    style = arcStroke
                )
                drawArc(
                    color = GoldPrimary.copy(alpha = 0.55f),
                    startAngle = 90f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(size.width - 30.dp.toPx(), -14.dp.toPx()),
                    size = Size(58.dp.toPx(), 58.dp.toPx()),
                    style = arcStroke
                )
            }
            .windowInsetsPadding(WindowInsets.statusBars)
            .height(68.dp)
            .padding(horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showBackButton) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("top_bar_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = SurfaceWhite
                    )
                }
            } else {
                Spacer(Modifier.width(8.dp))
            }

            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = if (showBackButton) Arrangement.Center else Arrangement.Start
            ) {
                NakshatraStarLogo(size = 42.dp)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = SurfaceWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            when {
                trailingContent != null -> trailingContent()
                showFreeBadge -> {
                    FreeGoldenBadge(language = language)
                    Spacer(Modifier.width(6.dp))
                }
                onLanguageClick != null -> {
                    IconButton(
                        onClick = onLanguageClick,
                        modifier = Modifier.testTag("top_bar_language_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Language,
                            contentDescription = stringResource(R.string.cd_language),
                            tint = GoldBright
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FreeGoldenBadge(language: AppLanguage) {
    Surface(
        shape = CircleShape,
        color = Color.Transparent,
        border = BorderStroke(1.5.dp, GoldBright),
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(listOf(GoldBright, GoldPrimary, GoldDeep))
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = NakshatraStrings.freeBadgeTop(language),
                color = MaroonTitle,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 12.sp
            )
            Text(
                text = NakshatraStrings.freeBadgeBottom(language),
                color = MaroonTitle,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Clip,
                lineHeight = 10.sp
            )
        }
    }
}

/**
 * Loads bundled R.drawable assets or permanent local gallery photos via Coil AsyncImage.
 */
@Composable
fun ProfilePhoto(
    photoPath: String,
    gender: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val isPreview = LocalInspectionMode.current
    val drawableRes = when (photoPath) {
        "res:img_bride_kavya" -> R.drawable.img_bride_kavya
        "res:img_groom_raghavendra" -> R.drawable.img_groom_raghavendra
        "res:img_bride_sindhu" -> R.drawable.img_bride_sindhu
        "res:img_groom_mahesh" -> R.drawable.img_groom_mahesh
        else -> null
    }

    val model: Any? = when {
        drawableRes != null -> drawableRes
        photoPath.isNotBlank() && !photoPath.startsWith("res:") -> File(photoPath).takeIf { it.exists() }
        else -> null
    }

    if (model != null) {
        val previewPainter = if (isPreview && drawableRes != null) painterResource(drawableRes) else null
        AsyncImage(
            model = model,
            contentDescription = contentDescription,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = contentScale,
            modifier = modifier
        )
    } else {
        Box(
            modifier = modifier.background(
                if (gender == "female") BrideChipBg else GroomChipBg
            ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = contentDescription,
                tint = if (gender == "female") BrideChipAccent.copy(alpha = 0.7f) else GroomChipAccent.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxSize(0.55f)
            )
        }
    }
}

@Composable
fun MarriageCategoryTabs(
    selectedType: Int,
    language: AppLanguage,
    activeColor: Color,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        listOf(MarriageType.FIRST, MarriageType.REMARRIAGE).forEach { type ->
            val selected = selectedType == type
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag(if (type == MarriageType.FIRST) "tab_first_marriage" else "tab_remarriage"),
                shape = RoundedCornerShape(24.dp),
                color = if (selected) activeColor else SurfaceWhite,
                border = BorderStroke(
                    width = if (selected) 1.5.dp else 1.dp,
                    color = if (selected) GoldBright else activeColor.copy(alpha = 0.4f)
                ),
                shadowElevation = if (selected) 4.dp else 1.dp,
                onClick = { onSelect(type) }
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
                    Text(
                        text = if (type == MarriageType.FIRST) {
                            NakshatraStrings.firstMarriage(language)
                        } else {
                            NakshatraStrings.secondMarriage(language)
                        },
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (selected) SurfaceWhite else activeColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun GenderFilterChips(
    selected: GenderFilter,
    language: AppLanguage,
    onSelect: (GenderFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GenderFilter.entries.forEach { filter ->
            val isSelected = selected == filter
            val (label, icon, bg, accent) = when (filter) {
                GenderFilter.ALL -> Quad(
                    NakshatraStrings.all(language),
                    Icons.Rounded.People,
                    Color(0xFFFFF8E1),
                    UmberSubtitle
                )
                GenderFilter.FEMALE -> Quad(
                    NakshatraStrings.bride(language),
                    Icons.Rounded.Woman,
                    BrideChipBg,
                    BrideChipAccent
                )
                GenderFilter.MALE -> Quad(
                    NakshatraStrings.groom(language),
                    Icons.Rounded.Man,
                    GroomChipBg,
                    GroomChipAccent
                )
            }
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("gender_filter_${filter.key}"),
                shape = RoundedCornerShape(24.dp),
                color = if (isSelected) accent else bg,
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) GoldBright else accent.copy(alpha = 0.25f)
                ),
                onClick = { onSelect(filter) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isSelected) SurfaceWhite else accent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (isSelected) SurfaceWhite else accent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
fun GradientActionButton(
    text: String,
    icon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    startColor: Color,
    endColor: Color,
    textColor: Color = SurfaceWhite,
    borderColor: Color = GoldBright.copy(alpha = 0.8f),
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "action_button"
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .shadow(6.dp, RoundedCornerShape(28.dp))
            .clip(RoundedCornerShape(28.dp))
            .background(Brush.horizontalGradient(listOf(startColor, endColor)))
            .border(1.5.dp, borderColor, RoundedCornerShape(28.dp))
            .testTag(testTag),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = textColor
        ),
        contentPadding = PaddingValues(horizontal = 20.dp),
        shape = RoundedCornerShape(28.dp),
        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(10.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        if (trailingIcon != null) {
            Spacer(Modifier.width(8.dp))
            Icon(imageVector = trailingIcon, contentDescription = null, modifier = Modifier.size(22.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageSelectorChips(
    selectedLanguage: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        AppLanguage.entries.forEach { lang ->
            val selected = selectedLanguage == lang
            Surface(
                modifier = Modifier
                    .height(48.dp)
                    .testTag("lang_chip_${lang.code}"),
                shape = RoundedCornerShape(24.dp),
                color = if (selected) SaffronRich else SurfaceWhite,
                border = BorderStroke(
                    width = if (selected) 2.dp else 1.2.dp,
                    color = if (selected) GoldBright else SaffronBright.copy(alpha = 0.55f)
                ),
                shadowElevation = if (selected) 4.dp else 1.dp,
                onClick = { onSelect(lang) }
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = lang.nativeLabel,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (selected) SurfaceWhite else UmberSubtitle,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
