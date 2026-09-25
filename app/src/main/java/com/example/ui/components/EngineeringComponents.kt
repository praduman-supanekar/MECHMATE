package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ContentSourceMetadata
import com.example.data.model.SourceType
import com.example.ui.theme.*

// =============================================================================
// INDUSTRIAL PRECISION SHARED UI COMPONENTS
// Clean, tactile engineering design with subtle CAD marks and Apple-level clarity
// =============================================================================

@Composable
fun BlueprintGridBackground(
    modifier: Modifier = Modifier,
    gridSizeDp: Float = 36f,
    lineColor: Color? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val defaultLineColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.035f)
    val strokeColor = lineColor ?: defaultLineColor

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = gridSizeDp * density
            var x = 0f
            while (x < size.width) {
                drawLine(
                    color = strokeColor,
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = 0.8f
                )
                x += step
            }
            var y = 0f
            while (y < size.height) {
                drawLine(
                    color = strokeColor,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 0.8f
                )
                y += step
            }
        }
        content()
    }
}

/**
 * Dimension-line inspired technical divider with CAD tick marks.
 */
@Composable
fun PrecisionDivider(
    modifier: Modifier = Modifier,
    label: String? = null,
    color: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left tick mark & line
        Canvas(modifier = Modifier.weight(1f).height(10.dp)) {
            val midY = size.height / 2f
            // Left tick mark at 45 degrees
            drawLine(color = color, start = Offset(0f, midY - 4f), end = Offset(6f, midY + 4f), strokeWidth = 1.2f)
            // Horizontal rule
            drawLine(color = color, start = Offset(6f, midY), end = Offset(size.width, midY), strokeWidth = 1f)
        }

        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }

        // Right tick mark & line
        Canvas(modifier = Modifier.weight(1f).height(10.dp)) {
            val midY = size.height / 2f
            // Horizontal rule
            drawLine(color = color, start = Offset(0f, midY), end = Offset(size.width - 6f, midY), strokeWidth = 1f)
            // Right tick mark at 45 degrees
            drawLine(color = color, start = Offset(size.width - 6f, midY - 4f), end = Offset(size.width, midY + 4f), strokeWidth = 1.2f)
        }
    }
}

/**
 * Technical metadata tag for engineering specifications.
 */
@Composable
fun PrecisionTag(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = EngineeringBlue
) {
    Surface(
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.10f),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.25f)),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = color,
            letterSpacing = 0.4.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun SourceBadge(
    metadata: ContentSourceMetadata,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, icon) = when (metadata.sourceType) {
        SourceType.VERIFIED -> Triple(
            EngineeringGreen.copy(alpha = 0.10f),
            EngineeringGreen,
            Icons.Default.Verified
        )
        SourceType.SAMPLE -> Triple(
            EngineeringBlue.copy(alpha = 0.10f),
            EngineeringBlue,
            Icons.Default.Info
        )
        SourceType.USER_ADDED -> Triple(
            IndustrialOrange.copy(alpha = 0.10f),
            IndustrialOrange,
            Icons.Default.CheckCircle
        )
    }

    Surface(
        shape = RoundedCornerShape(6.dp),
        color = bgColor,
        border = androidx.compose.foundation.BorderStroke(1.dp, textColor.copy(alpha = 0.25f)),
        modifier = modifier.testTag("source_badge_${metadata.sourceType.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = metadata.sourceType.displayName,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp,
                color = textColor
            )
        }
    }
}

@Composable
fun SourceMetadataBanner(
    metadata: ContentSourceMetadata,
    modifier: Modifier = Modifier
) {
    val borderColor = when (metadata.sourceType) {
        SourceType.VERIFIED -> EngineeringGreen.copy(alpha = 0.35f)
        SourceType.SAMPLE -> EngineeringBlue.copy(alpha = 0.30f)
        SourceType.USER_ADDED -> IndustrialOrange.copy(alpha = 0.35f)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("source_metadata_banner"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SourceBadge(metadata = metadata)
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = metadata.sourceName,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${metadata.notes} • ${metadata.sourceDate}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun MsbteNoticeBanner(
    modifier: Modifier = Modifier,
    text: String? = null,
    metadata: ContentSourceMetadata = ContentSourceMetadata.VERIFIED_MSBTE
) {
    if (text != null && text.contains("Demo", ignoreCase = true)) {
        SourceMetadataBanner(
            metadata = ContentSourceMetadata.SAMPLE_PRACTICE,
            modifier = modifier
        )
    } else {
        SourceMetadataBanner(
            metadata = metadata,
            modifier = modifier
        )
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (actionText != null && onActionClick != null) {
            TextButton(
                onClick = onActionClick,
                modifier = Modifier.testTag("action_btn_${title.lowercase().replace(" ", "_")}")
            ) {
                Text(
                    text = actionText,
                    color = IndustrialOrange,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
fun QuickActionButton(
    title: String,
    icon: ImageVector,
    accentColor: Color = IndustrialOrange,
    modifier: Modifier = Modifier,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .testTag(testTag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.10f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(7.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

/**
 * Shimmering skeleton loader for subtle loading states.
 */
@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 8.dp
) {
    val transition = rememberInfiniteTransition(label = "skeleton")
    val alpha by transition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.65f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "skeletonAlpha"
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(MaterialTheme.colorScheme.onSurface.copy(alpha = alpha * 0.12f))
    )
}
