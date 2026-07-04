package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.net.Uri
import coil.compose.AsyncImage
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import java.util.Locale

// ==========================================
// CUSTOM VECTOR ART & DECORATIONS
// ==========================================

/**
 * Draws a beautiful golden Calligraphy placeholder for "Allah" using basic Canvas shapes.
 */
@Composable
fun AllahCalligraphyIcon(modifier: Modifier = Modifier, color: Color = DivineGold) {
    Image(
        painter = painterResource(id = com.example.R.drawable.img_logo_allah_circle_1783043735279),
        contentDescription = "Lafadz Allah",
        modifier = modifier.clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}

/**
 * Highly stylized, modern geometric Islamic icons drawn using vector Paths.
 */
@Composable
fun IslamicModernIcon(
    iconKey: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)
        val radius = minOf(w, h) / 2f
        
        when (iconKey.lowercase()) {
            "beranda", "home" -> {
                // A modern crescent moon hugging an elegant dome shape in the center
                val crescentPath = Path().apply {
                    addOval(Rect(center = Offset(center.x - radius * 0.15f, center.y - radius * 0.1f), radius = radius * 0.75f))
                }
                val subtractPath = Path().apply {
                    addOval(Rect(center = Offset(center.x + radius * 0.05f, center.y - radius * 0.2f), radius = radius * 0.72f))
                }
                val finalCrescent = Path()
                finalCrescent.op(crescentPath, subtractPath, PathOperation.Difference)
                drawPath(path = finalCrescent, color = color)
                
                val domePath = Path().apply {
                    moveTo(center.x - radius * 0.35f, h * 0.9f)
                    lineTo(center.x - radius * 0.35f, h * 0.65f)
                    quadraticTo(center.x, h * 0.4f, center.x + radius * 0.35f, h * 0.65f)
                    lineTo(center.x + radius * 0.35f, h * 0.9f)
                    close()
                }
                drawPath(path = domePath, color = color.copy(alpha = 0.9f))
                
                drawLine(
                    color = color,
                    start = Offset(center.x, h * 0.48f),
                    end = Offset(center.x, h * 0.35f),
                    strokeWidth = 2.dp.toPx()
                )
                drawCircle(color = color, radius = 2.dp.toPx(), center = Offset(center.x, h * 0.34f))
            }
            "perpustakaan", "book", "library" -> {
                // Modern open book (Rehal style) + glowing ray lines
                drawLine(
                    color = color.copy(alpha = 0.6f),
                    start = Offset(w * 0.25f, h * 0.85f),
                    end = Offset(w * 0.75f, h * 0.55f),
                    strokeWidth = 2.5.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = color.copy(alpha = 0.6f),
                    start = Offset(w * 0.75f, h * 0.85f),
                    end = Offset(w * 0.25f, h * 0.55f),
                    strokeWidth = 2.5.dp.toPx(),
                    cap = StrokeCap.Round
                )
                
                val bookPath = Path().apply {
                    moveTo(center.x, h * 0.55f)
                    cubicTo(w * 0.4f, h * 0.42f, w * 0.25f, h * 0.45f, w * 0.15f, h * 0.52f)
                    lineTo(w * 0.15f, h * 0.32f)
                    cubicTo(w * 0.25f, h * 0.25f, w * 0.4f, h * 0.22f, center.x, h * 0.35f)
                    cubicTo(w * 0.6f, h * 0.22f, w * 0.75f, h * 0.25f, w * 0.85f, h * 0.32f)
                    lineTo(w * 0.85f, h * 0.52f)
                    cubicTo(w * 0.75f, h * 0.45f, w * 0.6f, h * 0.42f, center.x, h * 0.55f)
                    close()
                }
                drawPath(path = bookPath, color = color)
                
                drawLine(
                    color = color.copy(alpha = 0.7f),
                    start = Offset(center.x, h * 0.35f),
                    end = Offset(center.x, h * 0.55f),
                    strokeWidth = 1.5.dp.toPx()
                )
            }
            "tasbih", "dzikir", "dzikirmenu" -> {
                // A beautiful circle of tasbih beads
                val beadsCount = 12
                val circlePathRadius = radius * 0.62f
                
                for (i in 0 until beadsCount) {
                    val angle = (i * 2 * Math.PI / beadsCount).toFloat()
                    val beadX = center.x + circlePathRadius * kotlin.math.cos(angle)
                    val beadY = center.y + circlePathRadius * kotlin.math.sin(angle)
                    drawCircle(
                        color = color,
                        radius = 2.5.dp.toPx(),
                        center = Offset(beadX, beadY)
                    )
                }
                
                val crescentPath = Path().apply {
                    addOval(Rect(center = Offset(center.x - radius * 0.08f, center.y - radius * 0.05f), radius = radius * 0.26f))
                }
                val subtractPath = Path().apply {
                    addOval(Rect(center = Offset(center.x + radius * 0.04f, center.y - radius * 0.1f), radius = radius * 0.24f))
                }
                val finalCrescent = Path()
                finalCrescent.op(crescentPath, subtractPath, PathOperation.Difference)
                drawPath(path = finalCrescent, color = color)
                
                drawCircle(color = color, radius = 1.5.dp.toPx(), center = Offset(center.x + radius * 0.18f, center.y - radius * 0.12f))
            }
            "favorit", "favoritmenu", "amalan", "modul" -> {
                // Rub el Hizb (overlapping squares) with heart silhouette
                val squarePath1 = Path().apply {
                    val side = radius * 1.2f
                    moveTo(center.x - side/2f, center.y - side/2f)
                    lineTo(center.x + side/2f, center.y - side/2f)
                    lineTo(center.x + side/2f, center.y + side/2f)
                    lineTo(center.x - side/2f, center.y + side/2f)
                    close()
                }
                val squarePath2 = Path().apply {
                    val r = radius * 0.85f
                    for (i in 0 until 4) {
                        val angle = (i * Math.PI / 2 + Math.PI / 4).toFloat()
                        val x = center.x + r * kotlin.math.cos(angle)
                        val y = center.y + r * kotlin.math.sin(angle)
                        if (i == 0) moveTo(x, y) else lineTo(x, y)
                    }
                    close()
                }
                
                drawPath(path = squarePath1, color = color, style = Stroke(width = 1.5.dp.toPx()))
                drawPath(path = squarePath2, color = color, style = Stroke(width = 1.5.dp.toPx()))
                
                val heartPath = Path().apply {
                    val hSize = radius * 0.5f
                    moveTo(center.x, center.y + hSize * 0.35f)
                    cubicTo(center.x - hSize * 0.5f, center.y - hSize * 0.2f, center.x - hSize * 0.5f, center.y - hSize * 0.6f, center.x, center.y - hSize * 0.25f)
                    cubicTo(center.x + hSize * 0.5f, center.y - hSize * 0.6f, center.x + hSize * 0.5f, center.y - hSize * 0.2f, center.x, center.y + hSize * 0.35f)
                }
                drawPath(path = heartPath, color = color)
            }
            "kamus", "search", "kamusmenu", "kamus rahasia" -> {
                val glassRadius = radius * 0.45f
                val glassCenter = Offset(w * 0.4f, h * 0.4f)
                drawCircle(
                    color = color,
                    radius = glassRadius,
                    style = Stroke(width = 2.dp.toPx())
                )
                
                drawLine(
                    color = color,
                    start = Offset(w * 0.65f, h * 0.65f),
                    end = Offset(w * 0.9f, h * 0.9f),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
                
                val crescentPath = Path().apply {
                    addOval(Rect(center = Offset(glassCenter.x - glassRadius * 0.15f, glassCenter.y - glassRadius * 0.1f), radius = glassRadius * 0.6f))
                }
                val subtractPath = Path().apply {
                    addOval(Rect(center = Offset(glassCenter.x + glassRadius * 0.05f, glassCenter.y - glassRadius * 0.2f), radius = glassRadius * 0.58f))
                }
                val finalCrescent = Path()
                finalCrescent.op(crescentPath, subtractPath, PathOperation.Difference)
                drawPath(path = finalCrescent, color = color)
            }
            "peta ilmu", "peta" -> {
                val r = radius * 0.85f
                val starPath = Path().apply {
                    for (i in 0 until 8) {
                        val angle = (i * Math.PI / 4).toFloat()
                        val outerX = center.x + r * kotlin.math.cos(angle)
                        val outerY = center.y + r * kotlin.math.sin(angle)
                        
                        val innerAngle = (angle + Math.PI / 8).toFloat()
                        val innerX = center.x + r * 0.5f * kotlin.math.cos(innerAngle)
                        val innerY = center.y + r * 0.5f * kotlin.math.sin(innerAngle)
                        
                        if (i == 0) moveTo(outerX, outerY) else lineTo(outerX, outerY)
                        lineTo(innerX, innerY)
                    }
                    close()
                }
                drawPath(path = starPath, color = color, style = Stroke(width = 1.5.dp.toPx()))
                
                drawCircle(color = color, radius = 4.dp.toPx(), center = center)
                drawLine(
                    color = color,
                    start = Offset(center.x, h * 0.25f),
                    end = Offset(center.x, h * 0.75f),
                    strokeWidth = 2.dp.toPx()
                )
            }
            "rahasia nafas", "nafas" -> {
                val path1 = Path().apply {
                    moveTo(center.x - radius * 0.1f, h * 0.35f)
                    cubicTo(center.x - radius * 0.6f, h * 0.2f, center.x - radius * 0.7f, h * 0.7f, center.x - radius * 0.1f, h * 0.75f)
                    cubicTo(center.x - radius * 0.3f, h * 0.6f, center.x - radius * 0.3f, h * 0.45f, center.x - radius * 0.1f, h * 0.35f)
                }
                val path2 = Path().apply {
                    moveTo(center.x + radius * 0.1f, h * 0.35f)
                    cubicTo(center.x + radius * 0.6f, h * 0.2f, center.x + radius * 0.7f, h * 0.7f, center.x + radius * 0.1f, h * 0.75f)
                    cubicTo(center.x + radius * 0.3f, h * 0.6f, center.x + radius * 0.3f, h * 0.45f, center.x + radius * 0.1f, h * 0.35f)
                }
                drawPath(path = path1, color = color)
                drawPath(path = path2, color = color)
                
                drawLine(
                    color = color,
                    start = Offset(center.x, h * 0.2f),
                    end = Offset(center.x, h * 0.45f),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
            "kutipan", "star" -> {
                val rx = radius * 0.6f
                val ry = radius * 0.8f
                val rectPath = Path().apply {
                    addRoundRect(
                        RoundRect(
                            rect = Rect(center.x - rx, center.y - ry * 0.8f, center.x + rx, center.y + ry * 0.9f),
                            cornerRadius = CornerRadius(8.dp.toPx())
                        )
                    )
                }
                drawPath(path = rectPath, color = color, style = Stroke(width = 1.5.dp.toPx()))
                
                val archPath = Path().apply {
                    moveTo(center.x - rx * 0.6f, center.y - ry * 0.8f)
                    quadraticTo(center.x, center.y - ry * 1.2f, center.x + rx * 0.6f, center.y - ry * 0.8f)
                }
                drawPath(path = archPath, color = color, style = Stroke(width = 1.5.dp.toPx()))
                
                drawLine(color = color.copy(alpha = 0.7f), start = Offset(center.x - rx * 0.5f, center.y - ry * 0.3f), end = Offset(center.x + rx * 0.5f, center.y - ry * 0.3f), strokeWidth = 1.5.dp.toPx())
                drawLine(color = color.copy(alpha = 0.7f), start = Offset(center.x - rx * 0.6f, center.y), end = Offset(center.x + rx * 0.6f, center.y), strokeWidth = 1.5.dp.toPx())
                drawLine(color = color.copy(alpha = 0.7f), start = Offset(center.x - rx * 0.4f, center.y + ry * 0.3f), end = Offset(center.x + rx * 0.4f, center.y + ry * 0.3f), strokeWidth = 1.5.dp.toPx())
            }
            "rahasia huruf", "create" -> {
                val alifPath = Path().apply {
                    moveTo(center.x - radius * 0.1f, h * 0.2f)
                    cubicTo(center.x + radius * 0.05f, h * 0.22f, center.x + radius * 0.05f, h * 0.45f, center.x - radius * 0.05f, h * 0.75f)
                    quadraticTo(center.x - radius * 0.1f, h * 0.85f, center.x - radius * 0.2f, h * 0.88f)
                    lineTo(center.x - radius * 0.15f, h * 0.9f)
                    quadraticTo(center.x + radius * 0.15f, h * 0.82f, center.x + radius * 0.15f, h * 0.75f)
                    cubicTo(center.x + radius * 0.25f, h * 0.45f, center.x + radius * 0.2f, h * 0.22f, center.x - radius * 0.1f, h * 0.2f)
                    close()
                }
                drawPath(path = alifPath, color = color)
            }
            else -> {
                val r = radius * 0.85f
                val path = Path().apply {
                    for (i in 0 until 8) {
                        val angle = (i * Math.PI / 4).toFloat()
                        val outerX = center.x + r * kotlin.math.cos(angle)
                        val outerY = center.y + r * kotlin.math.sin(angle)
                        
                        val innerAngle = (angle + Math.PI / 8).toFloat()
                        val innerX = center.x + r * 0.6f * kotlin.math.cos(innerAngle)
                        val innerY = center.y + r * 0.6f * kotlin.math.sin(innerAngle)
                        
                        if (i == 0) moveTo(outerX, outerY) else lineTo(outerX, outerY)
                        lineTo(innerX, innerY)
                    }
                    close()
                }
                drawPath(path = path, color = color, style = Stroke(width = 1.5.dp.toPx()))
            }
        }
    }
}

/**
 * Hero Banner with a crescent moon, starry sky, and soft golden mosque dome silhouette, supporting dynamic backgrounds.
 */
@Composable
fun MysticalHeroBanner(
    modifier: Modifier = Modifier,
    quote: String = "Kenalilah Dirimu, Maka Engkau Akan Mengenal Tuhanmu",
    author: String = "— Hikmah Para Wali",
    backgroundType: Int = 0,
    backgroundImageUri: String? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, SoftGold.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
    ) {
        // Background Image or Gradients
        when (backgroundType) {
            0 -> {
                Image(
                    painter = painterResource(id = com.example.R.drawable.img_mystical_hero_banner),
                    contentDescription = "Sunset Meditator",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            1 -> {
                Image(
                    painter = painterResource(id = com.example.R.drawable.img_mystical_hero_banner_book),
                    contentDescription = "Kitab Makrifat",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            2 -> {
                Image(
                    painter = painterResource(id = com.example.R.drawable.img_mystical_hero_banner_gate),
                    contentDescription = "Gerbang Sufi",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            3 -> {
                Image(
                    painter = painterResource(id = com.example.R.drawable.img_mystical_hero_banner_ripple),
                    contentDescription = "Riak Hening",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            4 -> {
                // Golden Twilight
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color(0xFF291F0D), Color(0xFF4A340F), Color(0xFF7A5413))
                            )
                        )
                )
            }
            5 -> {
                // Custom Uploaded Image via URI
                if (backgroundImageUri != null) {
                    val model = if (backgroundImageUri.startsWith("/")) {
                        java.io.File(backgroundImageUri)
                    } else {
                        backgroundImageUri
                    }
                    AsyncImage(
                        model = model,
                        contentDescription = "Custom Hero Banner",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(id = com.example.R.drawable.img_mystical_hero_banner),
                        error = painterResource(id = com.example.R.drawable.img_mystical_hero_banner)
                    )
                } else {
                    // Fallback to default
                    Image(
                        painter = painterResource(id = com.example.R.drawable.img_mystical_hero_banner),
                        contentDescription = "Mystical Mosque",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
        
        // Gradient dark overlay for text readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.15f),
                            Color.Black.copy(alpha = 0.75f)
                        )
                    )
                )
        )
        
        // Stars/Particles overlay to look alive
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val stars = listOf(
                Offset(w * 0.15f, h * 0.2f), Offset(w * 0.35f, h * 0.15f),
                Offset(w * 0.65f, h * 0.25f), Offset(w * 0.85f, h * 0.18f),
                Offset(w * 0.45f, h * 0.35f), Offset(w * 0.22f, h * 0.55f)
            )
            for (star in stars) {
                drawCircle(color = Color.White.copy(alpha = 0.45f), radius = 1.5.dp.toPx(), center = star)
            }
        }
        
        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                text = "“$quote”",
                color = TextMintWhite,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                lineHeight = 22.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = author,
                    color = DivineGold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
                
                // Indicators to resemble pagination (like the mockup)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(16.dp, 3.dp).clip(RoundedCornerShape(1.5.dp)).background(DivineGold))
                    Box(modifier = Modifier.size(6.dp, 3.dp).clip(RoundedCornerShape(1.5.dp)).background(Color.White.copy(alpha = 0.4f)))
                    Box(modifier = Modifier.size(6.dp, 3.dp).clip(RoundedCornerShape(1.5.dp)).background(Color.White.copy(alpha = 0.4f)))
                }
            }
        }
    }
}

@Composable
fun ModernMaterialCard(
    item: MaterialItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isAlif = item.id == "rahasia_alif"
    val isNafas = item.id == "rahasia_nafas"
    val isAllah = item.id == "nama_allah"

    val imageRes = when {
        isAlif -> com.example.R.drawable.img_rahasia_alif
        isNafas -> com.example.R.drawable.img_rahasia_nufus
        isAllah -> com.example.R.drawable.img_rahasia_nama_allah
        else -> null
    }

    Card(
        modifier = modifier
            .height(165.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (isAlif || isNafas) Color(0xFFFBF7EE) else MysticalJade
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        border = BorderStroke(
            1.dp,
            if (isAlif || isNafas) SoftGold.copy(alpha = 0.4f) else DivineGold.copy(alpha = 0.35f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (imageRes != null) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = item.title,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            val isLightCard = isAlif || isNafas

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0x33000000),
                                Color(0x88000000),
                                Color(0xDD000000)
                            )
                        )
                    )
                    .padding(8.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = when {
                            isAlif -> "Rahasia Alif"
                            isNafas -> "Rahasia Nufus"
                            else -> item.title
                        },
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center,
                        maxLines = 2
                    )
                    
                    Text(
                        text = when {
                            isAlif -> "Lapis 4 Makna"
                            isNafas -> "Empat Nafas"
                            isAllah -> "Ismu Dzat"
                            else -> item.category
                        },
                        color = DivineGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun ModernCategoryGridItem(
    item: GridItem
) {
    Card(
        modifier = Modifier
            .height(95.dp)
            .clickable { item.action() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFBF7EE)),
        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.35f)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(BrightJade.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                IslamicModernIcon(
                    iconKey = item.title,
                    color = MysticalJade,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.title,
                color = TextDarkGreen,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 13.sp,
                maxLines = 2
            )
        }
    }
}

// ==========================================
// 1. BERANDA (HOME) SCREEN
// ==========================================
@Composable
fun BerandaScreen(
    viewModel: SufiViewModel,
    onNavigateToLibrary: () -> Unit,
    onNavigateToDzikir: () -> Unit,
    onNavigateToKamus: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onOpenMaterial: (String) -> Unit,
    onNavigateToAdmin: () -> Unit
) {
    var showPetaIlmu by remember { mutableStateOf(false) }
    var showKutipan by remember { mutableStateOf(false) }
    var showIlmuHuruf by remember { mutableStateOf(false) }
    
    val allMaterials by viewModel.allMaterials.collectAsState()
    val materials = remember(allMaterials) { allMaterials.take(3) }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepEmerald, MysticalJade, DeepEmerald)
                )
            )
            .statusBarsPadding()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AllahCalligraphyIcon(modifier = Modifier.size(38.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "PERBENDAHARAAN",
                            color = TextSoftSage,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                        Text(
                            text = "RAHASIA",
                            color = DivineGold,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onNavigateToAdmin,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MysticalJade)
                            .border(1.dp, SoftGold.copy(alpha = 0.3f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Admin Panel",
                            tint = DivineGold
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = { showKutipan = true },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MysticalJade)
                            .border(1.dp, SoftGold.copy(alpha = 0.3f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Quotes",
                            tint = DivineGold
                        )
                    }
                }
            }
        }

        // Hero Quote Banner
        item {
            val heroQuote by viewModel.heroQuote.collectAsState()
            val heroAuthor by viewModel.heroAuthor.collectAsState()
            val heroBgType by viewModel.heroBackgroundType.collectAsState()
            val heroBgUri by viewModel.heroBackgroundImageUri.collectAsState()
            
            MysticalHeroBanner(
                quote = heroQuote,
                author = heroAuthor,
                backgroundType = heroBgType,
                backgroundImageUri = heroBgUri
            )
        }

        // Header section
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Materi Terbaru",
                    color = TextMintWhite,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                TextButton(onClick = onNavigateToLibrary) {
                    Text(text = "Lihat Semua", color = DivineGold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "All",
                        tint = DivineGold,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Latest materials in a proportional 3-column Row layout
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                materials.forEach { item ->
                    ModernMaterialCard(
                        item = item,
                        modifier = Modifier.weight(1f),
                        onClick = { onOpenMaterial(item.id) }
                    )
                }
            }
        }

        // Category Header
        item {
            Text(
                text = "Kategori Utama",
                color = TextMintWhite,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Modern 4-column 2-row Category Grid
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val gridItems = listOf(
                    GridItem("Perpustakaan", Icons.Default.Book, onNavigateToLibrary),
                    GridItem("Dzikir", Icons.Default.Refresh, onNavigateToDzikir),
                    GridItem("Kamus", Icons.Default.Search, onNavigateToKamus),
                    GridItem("Peta Ilmu", Icons.Default.Info, { showPetaIlmu = true }),
                    GridItem("Rahasia Nafas", Icons.Default.FavoriteBorder, { onOpenMaterial("rahasia_nafas") }),
                    GridItem("Kutipan", Icons.Default.Star, { showKutipan = true }),
                    GridItem("Hikmah", Icons.Default.Favorite, onNavigateToFavorites),
                    GridItem("Rahasia Huruf", Icons.Default.Create, { showIlmuHuruf = true })
                )
                
                for (row in 0 until 2) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        for (col in 0 until 4) {
                            val index = row * 4 + col
                            val item = gridItems[index]
                            Box(modifier = Modifier.weight(1f)) {
                                ModernCategoryGridItem(item = item)
                            }
                        }
                    }
                }
            }
        }

        // Beautiful, highly prominent Admin Access Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onNavigateToAdmin() },
                colors = CardDefaults.cardColors(containerColor = MysticalJade.copy(alpha = 0.85f)),
                border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(DeepEmerald)
                                .border(1.dp, DivineGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Admin",
                                tint = DivineGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "DASHBOARD ADMIN (KHUSUS)",
                                color = DivineGold,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Kelola data materi, zikir, & banner",
                                color = TextSoftSage,
                                fontSize = 11.sp
                            )
                        }
                    }
                    
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Buka Admin",
                        tint = DivineGold,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }

    // Peta Ilmu Dialog
    if (showPetaIlmu) {
        Dialog(onDismissRequest = { showPetaIlmu = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                border = BorderStroke(1.dp, DivineGold),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AllahCalligraphyIcon(modifier = Modifier.size(50.dp))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Peta Jalan Navigasi Ruhani",
                        color = DivineGold,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Peta kebenaran batin terbagi menjadi 4 Lapis Kesadaran yang selaras dengan seluruh ciptaan Tuhan:",
                        color = TextMintWhite,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    val steps = listOf(
                        "1. SYARIAT (Lapis Lahiriah)" to "Melibatkan penataan raga, hukum fikih, bersuci (thaharah), serta ucapan lisan yang baik.",
                        "2. TAREKAT (Lapis Metode)" to "Proses pembersihan jiwa (Tazkiyatun Nafs) melalui riyadhah zikir, disiplin nafas, dan pemotongan ego.",
                        "3. HAKIKAT (Lapis Kebenaran)" to "Menemukan inti atau cetak biru (blueprint) ciptaan, meyakini bahwa segala sesuatu digerakkan oleh Sifat Ma'ani Allah.",
                        "4. MAKRIFAT (Lapis Penyatuan)" to "Mengalami kefanaan ego batin (Fana fillah) dan berbaqa' dalam penyaksian mutlak (Syuhud) akan Zat yang Tunggal."
                    )
                    
                    steps.forEach { (title, desc) ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .background(DeepEmerald, RoundedCornerShape(8.dp))
                                .border(1.dp, SoftGold.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Text(text = title, color = DivineGold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = desc, color = TextSoftSage, fontSize = 11.sp, lineHeight = 16.sp)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { showPetaIlmu = false },
                        colors = ButtonDefaults.buttonColors(containerColor = DivineGold)
                    ) {
                        Text(text = "Tutup Peta", color = TextDarkGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }

    // Quotes Dialogue Dialog
    if (showKutipan) {
        Dialog(onDismissRequest = { showKutipan = false }) {
            val quotes = listOf(
                "“Nafasmu adalah langkahmu menuju Tuhan. Setiap tarikan adalah kerinduan, setiap hembusan adalah kepasrahan, dan setiap diam di antaranya adalah pertemuan.”" to "— Kitab Rahasia Nafas",
                "“Tanpa Rahasia Allah, manusia hanyalah bangkai yang tak bermakna. Huruf Ba tidak akan terbaca tanpa adanya Titik di bawahnya.”" to "— Syekh Siti Jenar",
                "“Sadarilah bahwa setiap detak jantung yang memompa darah ke seluruh tubuh adalah gema dari zikir nafasmu.”" to "— Martabat Tujuh",
                "“Jangan kau cari Kautsar di padang yang jauh sebelum kau temukan ia di dalam 'Bismillah'-mu.”" to "— Kitab Syamsul Ma'arif"
            )
            var currentQuoteIndex by remember { mutableStateOf(0) }
            val (quoteText, quoteSource) = quotes[currentQuoteIndex]
            
            Card(
                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                border = BorderStroke(1.dp, DivineGold),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Quote",
                        tint = DivineGold,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = quoteText,
                        color = TextMintWhite,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp,
                        modifier = Modifier.height(100.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = quoteSource,
                        color = DivineGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TextButton(
                            onClick = {
                                currentQuoteIndex = (currentQuoteIndex - 1 + quotes.size) % quotes.size
                            }
                        ) {
                            Text("Sebelumnya", color = SoftGold)
                        }
                        
                        TextButton(
                            onClick = { showKutipan = false }
                        ) {
                            Text("Tutup", color = Color.White)
                        }
                        
                        TextButton(
                            onClick = {
                                currentQuoteIndex = (currentQuoteIndex + 1) % quotes.size
                            }
                        ) {
                            Text("Selanjutnya", color = DivineGold)
                        }
                    }
                }
            }
        }
    }

    if (showIlmuHuruf) {
        IlmuHurufDialog(onDismiss = { showIlmuHuruf = false })
    }
}

data class SufiLetter(
    val char: String,
    val name: String,
    val meaning: String,
    val secret: String,
    val message: String
)

val sufiLetters = listOf(
    SufiLetter("ا", "ALIF - Sang Raja", "Allah, Ahad, Awal.", "Simbol Dzat Yang Maha Tunggal. Ia berdiri tegak, tidak butuh sandaran, tapi semua huruf lain bersandar padanya.", "Jadilah hamba yang Istiqamah (tegak lurus) dan bertauhid murni."),
    SufiLetter("ب", "BA - Pintu Penciptaan", "Bismillah, Baha'ullah (Keagungan Allah).", "Titik di bawah Ba adalah awal mula segala kejadian. \"DenganKu (Bi) ada apa yang telah ada, dan denganKu akan ada apa yang akan ada.\"", "Tawadhu (rendah hati) seperti titik di bawah."),
    SufiLetter("ت", "TA - Penyesalan", "Tawwab (Maha Penerima Taubat).", "Dua titik di atas adalah dua tetes air mata penyesalan seorang hamba yang bertaubat.", "Tinggalkan maksiat dan kembali kepada-Nya."),
    SufiLetter("ث", "TSA - Pahala", "Tsawab (Pahala), Tsabit (Tetap).", "Tiga titik adalah simbol kokohnya Iman, Islam, dan Ihsan.", "Tetapkan hatimu dalam kebaikan walau badai menerpa."),
    SufiLetter("ج", "JIM - Keindahan", "Jamalullah (Keindahan Allah), Jalal (Keagungan).", "Lengkungan Jim adalah wadah keindahan. Allah itu Indah dan mencintai keindahan.", "Hiasi batinmu dengan akhlak mulia."),
    SufiLetter("ح", "HA - Kehidupan & Cinta", "Hayyu (Maha Hidup), Hubb (Cinta), Hilm (Lembut).", "Ha adalah nafas kehidupan. Tanpa Ha, tidak ada Ruh.", "Hidupkan hatimu dengan cinta kepada Allah (Mahabbah)."),
    SufiLetter("خ", "KHO - Ketakutan Suci", "Khaliq (Pencipta), Khauf (Takut).", "Titik di atas Kho adalah beban amanah yang dipikul manusia.", "Takutlah hanya kepada Allah, bukan kepada makhluk."),
    SufiLetter("د", "DAL - Petunjuk", "Dayyan (Maha Pembalas), Dalil (Petunjuk).", "Dal is a bended letter representing ruku' (bowing).", "Tundukkan egomu untuk menerima petunjuk kebenaran."),
    SufiLetter("ذ", "DZAL - Kehinaan Diri", "Dzul-Jalali wal Ikram, Dzull (Hina).", "Merasa hina (Dzull) di hadapan Allah adalah kemuliaan yang sejati.", "Jangan sombong. Engkau hanyalah debu."),
    SufiLetter("ر", "RO - Kasih Sayang", "Rahman, Rahim, Ridha.", "Ro adalah aliran sungai rahmat yang tak pernah putus.", "Tebarkan kasih sayang kepada sesama makhluk."),
    SufiLetter("ز", "ZAI - Zuhud", "Zahid (Orang yang tidak gila dunia), Ziyadah (Tambahan).", "Meninggalkan ketergantungan pada dunia untuk mendapatkan tambahan kedekatan dengan Allah.", "Ambillah dunia sekadar bekal, jangan masukkan ke hati."),
    SufiLetter("س", "SIN - Rahasia", "Salam (Sejahtera), Sirr (Rahasia), Sami' (Maha Mendengar).", "Tiga gigi Sin adalah Syariat, Tarekat, dan Hakikat.", "Jagalah rahasia hubunganmu dengan Tuhanmu."),
    SufiLetter("ش", "SYIN - Rasa Syukur", "Syakur (Maha Mensyukuri), Syuhud (Penyaksian).", "Tiga titik di atas adalah bintang-bintang makrifat yang bersinar.", "Saksikan Allah dalam setiap kejadian."),
    SufiLetter("ص", "SHOD - Kesabaran", "Shamad (Tempat Bergantung), Shabr (Sabar), Shidq (Jujur).", "Shod adalah fondasi yang kuat. Sabar adalah kepala dari keimanan.", "Jujurlah dalam beragama, bukan pura-pura shalih."),
    SufiLetter("ض", "DHOD - Cahaya", "Dhiya (Cahaya Terang), Dharr (Yang Menimpakan Mudharat sebagai ujian).", "Menerima ujian (Dhar) dengan sabar akan melahirkan cahaya (Dhiya).", "Jadilah pelita di tengah kegelapan zaman."),
    SufiLetter("ط", "THO - Kesucian", "Thahir (Suci), Thuba (Beruntung).", "Tho adalah kebersihan lahir dan batin dari syirik dan kotoran hati.", "Sucikan wadahmu agar Allah mau menuangkan anggur hikmah."),
    SufiLetter("ظ", "ZHO - Kemenangan", "Zhahir (Yang Nyata), Zhafar (Kemenangan).", "Allah itu Nyata (Zhahir) bagi mereka yang memandang dengan mata hati.", "Menangkan perang melawan hawa nafsu (Jihad Akbar)."),
    SufiLetter("ع", "AIN - Ilmu & Ibadah", "Alim (Maha Mengetahui), Ibadah, Isyq (Rindu Dendam).", "Mata ('Ain) hati yang terbuka. Melihat hakikat di balik syariat.", "Menuntut ilmu adalah jalan menuju ibadah yang benar."),
    SufiLetter("غ", "GHAIN - Kekayaan Hati", "Ghaniy (Maha Kaya), Ghafir (Maha Pengampun).", "Merasa cukup dengan Allah (Ghina) sehingga tidak meminta kepada makhluk.", "Kekayaan sejati adalah kekayaan jiwa."),
    SufiLetter("ف", "FA - Fana (Lebur)", "Fattah (Maha Pembuka), Fana (Sirna).", "Meleburnya ego hamba ke dalam kehendak Tuhan. \"Aku tidak ada, yang ada hanya Dia.\"", "Bukalah pintu hatimu untuk menerima kehadiran-Nya."),
    SufiLetter("ق", "QOF - Kedekatan", "Qadir (Maha Kuasa), Qarib (Dekat), Qalbu.", "Qof adalah penjaga Qalbu. Gunung Qaf dalam mitologi sufi adalah benteng hati.", "Allah itu lebih dekat dari urat lehermu."),
    SufiLetter("ك", "KAF - Kecukupan", "Kafi (Maha Mencukupi), Karim (Maha Mulia), Kun (Jadilah).", "Kaf adalah huruf penciptaan (Kun Fayakun).", "Cukup Allah bagiku (Hasbunallah)."),
    SufiLetter("ل", "LAM - Kelembutan", "Latif (Maha Lembut), Lisan.", "Lam adalah perantara (Jibril/Wahyu) antara Alif (Allah) dan Mim (Muhammad).", "Berlemah lembutlah kepada sesama hamba Allah."),
    SufiLetter("م", "MIM - Muhammad", "Malik (Raja), Majid, Muhammad ﷺ.", "Mim adalah \"Kepala\" dari nama Muhammad. Ia adalah wadah manifestasi sempurna.", "Ikuti Sunnah Rasulullah lahir dan batin."),
    SufiLetter("ن", "NUN - Cahaya", "Nur (Cahaya), Nasir (Penolong).", "Mangkuk Nun adalah wadah, titik di atas adalah cahaya Ilahi.", "Jadilah penolong agama Allah."),
    SufiLetter("و", "WAU - Kasih Sayang & Koneksi", "Wadud (Maha Pecinta), Wahid (Satu), Wali (Pelindung).", "Wau adalah tali penghubung. Ia menyambungkan kata demi kata, hati demi hati.", "Sambunglah silaturahmi dan ikatan dengan Allah (Washil)."),
    SufiLetter("هـ", "HA - Dia (Identitas Mutlak)", "Huwa (Dia), Hidayah.", "Ini adalah huruf nafas. Suara terdalam dari dada. Dzikir \"Hu\" adalah dzikir nafas para wali.", "Sadari bahwa setiap nafas adalah pemberian-Nya."),
    SufiLetter("لا", "LAM ALIF - Peniadaan", "La Ilaha (Tiada Tuhan).", "Mengosongkan hati dari segala berhala dunia dan makhluk.", "Kosongkan gelasmu agar bisa diisi oleh Allah."),
    SufiLetter("ء", "HAMZAH - Asal Muasal", "Mabda' (Permulaan).", "Hamzah adalah Alif yang bergerak/berharakat. Ia adalah awal mula penampakan.", "Ingatlah asal kejadianmu."),
    SufiLetter("ي", "YA - Keyakinan", "Yaqin, Yadullah (Tangan Allah).", "Huruf terakhir, kembali kepada Allah dengan keyakinan penuh (Haqqul Yaqin).", "Sempurnakan perjalananmu dengan Husnul Khatimah.")
);

@Composable
fun IlmuHurufDialog(onDismiss: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabTitles = listOf("30 Huruf", "4 Lapis", "Amalan")

    Dialog(onDismissRequest = onDismiss) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MysticalJade),
            border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.8f)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.9f)
                .padding(vertical = 12.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Rahasia Huruf Sufistik",
                            color = DivineGold,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                        Text(
                            text = "Alif sampai Ya - Makna Batin",
                            color = TextSoftSage,
                            fontSize = 11.sp
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Tutup",
                            tint = SoftGold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // TabRow
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = Color.Transparent,
                    contentColor = DivineGold,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    tabTitles.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(
                                    text = title,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            selectedContentColor = DivineGold,
                            unselectedContentColor = TextSoftSage
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Content Area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    when (selectedTab) {
                        0 -> TabLetters()
                        1 -> TabFourLayers()
                        2 -> TabSpiritualPractices()
                    }
                }
            }
        }
    }
}

@Composable
fun TabLetters() {
    var selectedIndex by remember { mutableStateOf(0) }
    val currentLetter = sufiLetters[selectedIndex]

    Column(modifier = Modifier.fillMaxSize()) {
        // Grid of letters - 5 columns, standard Rows & Columns for safety
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .verticalScroll(rememberScrollState())
        ) {
            val chunkedLetters = sufiLetters.chunked(5)
            chunkedLetters.forEachIndexed { rowIndex, rowLetters ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    rowLetters.forEachIndexed { colIndex, letter ->
                        val letterIndex = rowIndex * 5 + colIndex
                        val isSelected = selectedIndex == letterIndex
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) DivineGold else BrightJade.copy(alpha = 0.2f))
                                .border(
                                    1.dp,
                                    if (isSelected) DivineGold else SoftGold.copy(alpha = 0.3f),
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedIndex = letterIndex }
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = letter.char,
                                    color = if (isSelected) TextDarkGreen else DivineGold,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Serif
                                )
                                Text(
                                    text = letter.name.split(" ")[0],
                                    color = if (isSelected) TextDarkGreen else TextSoftSage,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                    if (rowLetters.size < 5) {
                        repeat(5 - rowLetters.size) {
                            Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Selected Letter Detail Card (Scrollable) with smooth AnimatedContent transition
        Card(
            colors = CardDefaults.cardColors(containerColor = DeepEmerald),
            border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.4f)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            AnimatedContent(
                targetState = selectedIndex,
                transitionSpec = {
                    fadeIn(animationSpec = tween(250, delayMillis = 50)) +
                        slideInHorizontally(
                            animationSpec = tween(250),
                            initialOffsetX = { fullWidth -> fullWidth / 12 }
                        ) togetherWith
                        fadeOut(animationSpec = tween(150)) +
                        slideOutHorizontally(
                            animationSpec = tween(150),
                            targetOffsetX = { fullWidth -> -fullWidth / 12 }
                        )
                },
                label = "LetterDetailTransition"
            ) { targetIndex ->
                val currentLetter = sufiLetters[targetIndex]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(DivineGold),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = currentLetter.char,
                                color = TextDarkGreen,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif
                            )
                        }
                        Column {
                            Text(
                                text = currentLetter.name,
                                color = DivineGold,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif
                            )
                            Text(
                                text = "Makna: ${currentLetter.meaning}",
                                color = TextMintWhite,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = SoftGold.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Rahasia Batin:",
                        color = DivineGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = currentLetter.secret,
                        color = TextMintWhite,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Pesan Spiritual:",
                        color = SoftGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = currentLetter.message,
                        color = TextSoftSage,
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
            }
        }
    }
}

@Composable
fun TabFourLayers() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "4 Lapis Perspektif Ilmu Huruf",
            color = DivineGold,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif
        )
        
        Text(
            text = "Dudukkanlah pemahaman huruf ini dalam struktur berikut agar melahirkan makrifat yang benar:",
            color = TextSoftSage,
            fontSize = 11.sp,
            lineHeight = 15.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        val layers = listOf(
            Triple(
                "1. SYARIAT (Tajwidul Huruf)",
                "Adab Lahiriah",
                "Engkau wajib mengucapkan huruf sesuai makhraj (tempat keluar) dan sifatnya. Jangan membaca 'Ain seperti Hamzah. Ini adalah adab lahiriah kita kepada Kalamullah."
            ),
            Triple(
                "2. TAREKAT (Riyadhatul Huruf)",
                "Pembersihan Jiwa",
                "Engkau menjadikan huruf sebagai media dzikir.\nContoh: Dzikir nafas dengan huruf Ha (Hu... Hu...) untuk membersihkan paru-paru ruhani dari kotoran ghaflah (lupa/kelalaian)."
            ),
            Triple(
                "3. HAKIKAT (Haqaiqul Huruf)",
                "Kode Alam Semesta",
                "Engkau menyadari bahwa huruf-huruf ini adalah 'Kode Alam Semesta'. Tubuhmu tersusun dari rahasia huruf.\n• Saat berdiri engkau adalah Alif.\n• Saat ruku' engkau adalah Dal.\n• Saat sujud engkau adalah Mim.\n• Saat duduk engkau adalah Wau.\nMaka shalat adalah perjalanan menyusun nama AHMAD (Alif-Ha-Mim-Dal)."
            ),
            Triple(
                "4. MAKRIFAT (Wahdatul Huruf)",
                "Samudera Penyatuan",
                "Engkau melihat bahwa Semua Huruf adalah ALIF.\n• Ba adalah Alif yang tidur.\n• Jim adalah Alif yang ditekuk.\n• Ra adalah Alif yang melengkung.\n\nMaknanya: Engkau melihat bahwa segala keragaman di dunia ini (manusia, hewan, tumbuhan) hanyalah bentuk-bentuk yang berbeda dari Satu Dzat Yang Wujud Hakiki (Allah). La Maujuda Illallah."
            )
        )

        layers.forEach { (title, subtitle, content) ->
            Card(
                colors = CardDefaults.cardColors(containerColor = BrightJade.copy(alpha = 0.2f)),
                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.25f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = title, color = DivineGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box(
                            modifier = Modifier
                                .background(BrightJade, RoundedCornerShape(4.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(text = subtitle, color = DivineGold, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = content, color = TextMintWhite, fontSize = 11.sp, lineHeight = 16.sp)
                }
            }
        }
    }
}

@Composable
fun TabSpiritualPractices() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Section 1: Amalan Ilmu Huruf
        Text(
            text = "Amalan Ilmu Huruf (Ketenangan & Makrifat)",
            color = DivineGold,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif
        )
        
        Text(
            text = "Peringatan: Ilmu huruf bisa menjadi sihir tanpa keimanan. Bagi Salik, ini adalah jalan untuk mendekat kepada-Nya.",
            color = RedAccent.copy(alpha = 0.9f),
            fontSize = 10.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Medium
        )

        val practices = listOf(
            Triple(
                "1. Tafakur Alif (Meditasi Penyatuan)",
                "Niat: 'Ya Allah, tegakkanlah tauhid dalam diriku sebagaimana tegaknya Alif.'",
                "Cara: Duduklah hening. Bayangkan huruf Alif dari cahaya putih membentang dari pusat bumi menembus ubun-ubunmu hingga ke langit. Rasakan bahwa dirimu fana, yang ada hanya Alif (Kebenaran Allah)."
            ),
            Triple(
                "2. Menulis Bismillah di Hati",
                "Efek: Pekerjaanmu diberkahi & dijaga dari bisikan negatif.",
                "Cara: Setiap hendak memulai sesuatu, jangan hanya ucapkan di lisan. 'Tuliskan' lafaz Bismillah (بِسْمِ اللَّهِ) dalam hatimu dengan tinta cahaya keemasan."
            ),
            Triple(
                "3. Wirid 'Kaf-Ha-Ya-'Ain-Shod' (كهيعص)",
                "Fungsi: Kafiyatul Muhimmat (Pencukupan segala kesulitan)",
                "Cara: Baca 11x saat menghadapi jalan buntu atau kesulitan besar, sambil membayangkan huruf-huruf tersebut melingkupi dirimu sebagai benteng cahaya."
            )
        )

        practices.forEach { (title, benefit, instruction) ->
            Card(
                colors = CardDefaults.cardColors(containerColor = BrightJade.copy(alpha = 0.15f)),
                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(text = title, color = DivineGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = benefit, color = SoftGold, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = instruction, color = TextMintWhite, fontSize = 10.sp, lineHeight = 15.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        HorizontalDivider(color = SoftGold.copy(alpha = 0.2f))
        Spacer(modifier = Modifier.height(6.dp))

        // Section 2: Amalan Wali "Dzikir Ismu Dzat"
        Text(
            text = "Amalan Wali: \"Dzikir Ismu Dzat\"",
            color = DivineGold,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif
        )
        
        Text(
            text = "Amalan membedah nama ALLAH ( الله ) untuk meresapi rahasia huruf demi huruf:",
            color = TextSoftSage,
            fontSize = 10.sp,
            lineHeight = 14.sp
        )

        val levels = listOf(
            "1. ALLAH ( الله )" to "Panggil Dia dengan nama lengkap-Nya. Rasakan keagungan-Nya menyelimuti seluruh jasad lahiriah.",
            "2. LILLAH ( لله )" to "Buang Alif pertama. Segala sesuatu adalah Milik Allah dan ditujukan semata-mata Karena Allah.",
            "3. LAHU ( له )" to "Buang Lam pertama. Bagi-Nya segala kerajaan langit, bumi, dan apa yang ada di antaranya.",
            "4. HU ( ه )" to "Buang Lam kedua. Tinggallah HU (Dia). Dzat yang tak bernama, tak berupa, tak terjangkau pikiran manusia."
        )

        levels.forEach { (levelTitle, levelDesc) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DeepEmerald, RoundedCornerShape(8.dp))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(BrightJade.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = levelTitle.split(" ")[2], color = DivineGold, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(text = levelTitle, color = DivineGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(text = levelDesc, color = TextMintWhite, fontSize = 10.sp, lineHeight = 14.sp)
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MysticalJade),
            border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.3f)),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = "Cara Mengamalkan:",
                    color = SoftGold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Duduklah hening di tengah malam (hening sunyi). Ucapkan keempat tingkatan nama ini secara bertahap dan perlahan-lahan. Biarkan dirimu mengalami Fana (hilang/lebur) setahap demi setahap hingga yang tersisa hanya 'HU' dalam detak denyut jantungmu.",
                    color = TextSoftSage,
                    fontSize = 10.sp,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

data class GridItem(val title: String, val icon: ImageVector, val action: () -> Unit)

// ==========================================
// 2. PERPUSTAKAAN (LIBRARY) SCREEN
// ==========================================
@Composable
fun PerpustakaanScreen(
    viewModel: SufiViewModel,
    onOpenMaterial: (String) -> Unit
) {
    val categories = SufiData.categories
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val materials by viewModel.filteredMaterials.collectAsState()
    
    var searchQuery by remember { mutableStateOf("") }
    
    val displayMaterials = remember(searchQuery, materials) {
        if (searchQuery.isBlank()) materials
        else materials.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
            it.description.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepEmerald)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        // Screen Header
        Text(
            text = "Perpustakaan Hikmah",
            color = DivineGold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
        )

        // Custom Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            placeholder = { Text("Cari materi hikmah...", color = TextSoftSage.copy(alpha = 0.6f)) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = SoftGold) },
            trailingIcon = if (searchQuery.isNotEmpty()) {
                {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear", tint = SoftGold)
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = TextMintWhite,
                unfocusedTextColor = TextMintWhite,
                focusedContainerColor = MysticalJade,
                unfocusedContainerColor = MysticalJade,
                focusedBorderColor = DivineGold,
                unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                cursorColor = DivineGold
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        // Filter Categories Tabs
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                val isSelected = category == selectedCategory
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) DivineGold else MysticalJade)
                        .border(1.dp, if (isSelected) DivineGold else SoftGold.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                        .clickable { viewModel.selectCategory(category) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = category,
                        color = if (isSelected) TextDarkGreen else TextSoftSage,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        // Materials List
        if (displayMaterials.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Empty",
                        tint = TextSoftSage,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Materi tidak ditemukan",
                        color = TextSoftSage,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(displayMaterials) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenMaterial(item.id) },
                        colors = CardDefaults.cardColors(containerColor = MysticalJade),
                        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(DeepEmerald)
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                MaterialIconRenderer(type = item.iconType, size = 28.dp)
                            }
                            
                            Spacer(modifier = Modifier.width(14.dp))
                            
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.title,
                                    color = TextMintWhite,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.description,
                                    color = TextSoftSage,
                                    fontSize = 11.sp,
                                    lineHeight = 15.sp,
                                    maxLines = 2
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .background(BrightJade, RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(text = item.category, color = DivineGold, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            
                            Spacer(modifier = Modifier.width(8.dp))
                            
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Detail",
                                tint = SoftGold
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 3. DETAIL MATERI SCREEN
// ==========================================
@Composable
fun DetailMateriScreen(
    materialId: String,
    viewModel: SufiViewModel,
    onBack: () -> Unit
) {
    val item = remember(materialId) { viewModel.getMaterialById(materialId) }
    
    if (item == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Materi tidak ditemukan.", color = Color.White)
        }
        return
    }

    val isFavFlow = remember(item.id) { viewModel.isMaterialFavorite(item.id) }
    val isFav by isFavFlow.collectAsState(initial = false)
    
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Syariat", "Tarekat", "Hakikat", "Makrifat")
    
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DeepEmerald,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 4.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = DivineGold
                    )
                }
                Text(
                    text = item.title,
                    color = DivineGold,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { viewModel.toggleFavorite(item.id) }) {
                    Icon(
                        imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFav) RedAccent else DivineGold
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                // Topic Hero Icon & Title
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(MysticalJade)
                            .border(1.dp, DivineGold.copy(alpha = 0.5f), CircleShape)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        MaterialIconRenderer(type = item.iconType, size = 55.dp)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = item.title.uppercase(),
                        color = TextMintWhite,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.description,
                        color = TextSoftSage,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                // Interactive Empat Nafas Diagram if this is Nafas topic
                if (item.id == "rahasia_nafas") {
                    InteractiveNafasDiagram()
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Tab Level Selector (Syariat, Tarekat, Hakikat, Makrifat)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(MysticalJade)
                        .border(1.dp, SoftGold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    tabs.forEachIndexed { index, label ->
                        val isSelected = index == selectedTab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isSelected) BrightJade else Color.Transparent)
                                .clickable { selectedTab = index }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                color = if (isSelected) DivineGold else TextSoftSage,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Detail Text Section
                val activeContentText = when (selectedTab) {
                    0 -> item.syariat
                    1 -> item.tarekat
                    2 -> item.hakikat
                    else -> item.makrifat
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = MysticalJade),
                    border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.15f)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Lapis Pemahaman: ${tabs[selectedTab]}",
                            color = DivineGold,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = activeContentText,
                            color = TextMintWhite,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            textAlign = TextAlign.Justify
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Dzikir Terkait Section
                if (item.relatedDhikrName != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MysticalJade),
                        border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.3f)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .background(DivineGold, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = "📿", fontSize = 12.sp)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Riyadhoh Dzikir Terkait",
                                    color = DivineGold,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = item.dhikrArabic ?: "",
                                color = DivineGold,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "“${item.dhikrLatin}”",
                                color = TextMintWhite,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.dhikrTranslation ?: "",
                                color = TextSoftSage,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = SoftGold.copy(alpha = 0.2f))
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = item.dhikrInstruction ?: "",
                                color = TextSoftSage,
                                fontSize = 11.sp,
                                lineHeight = 16.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }

        }
    }
}

// ==========================================
// INTERACTIVE "EMPAT NAFAS" DIAGRAM
// ==========================================
@Composable
fun InteractiveNafasDiagram() {
    var selectedNafasNode by remember { mutableStateOf(0) }
    
    val nafasNodes = listOf(
        NafasNode(0, "NAFAS", "Jasad & Udara", "Keluar", "Pintu Syariat", "Angin yang keluar masuk hidung, zikir lisan 'Hu-Allah'"),
        NafasNode(1, "ANFAS", "Hati & Perasaan", "Masuk", "Pintu Tarekat", "Berdiam di dada, menyelaraskan detak jantung, zikir 'Allah'"),
        NafasNode(2, "TANFAS", "Ruh & Jasad", "Mengalir", "Pintu Hakikat", "Mengalir di pori-pori dan kulit, benteng perlindungan, zikir 'Hu'"),
        NafasNode(3, "NUFUS", "Sirr & Rahasia Zat", "Diam di Dalam", "Pintu Makrifat", "Titik diam batiniah, tersambung langsung ke Zat Allah, zikir Syuhud")
    )
    
    val activeNode = nafasNodes[selectedNafasNode]

    // Breathing pulse animation with FastOutSlowInEasing
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepEmerald),
        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Interaktif: Diagram 4 Pilar Nafas",
                color = DivineGold,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Meditating circle display
            Box(
                modifier = Modifier
                    .size(170.dp)
                    .clip(CircleShape)
                    .background(MysticalJade),
                contentAlignment = Alignment.Center
            ) {
                // Expanding breathing wave ring
                Box(
                    modifier = Modifier
                        .size(130.dp * pulseScale)
                        .clip(CircleShape)
                        .background(DivineGold.copy(alpha = 0.05f))
                        .border(1.dp, DivineGold.copy(alpha = 0.15f), CircleShape)
                )
                
                // Meditating silhouette placeholder
                Canvas(modifier = Modifier.size(70.dp)) {
                    val w = size.width
                    val h = size.height
                    
                    // Meditating pose
                    // Head
                    drawCircle(color = DivineGold.copy(alpha = 0.8f), radius = 10.dp.toPx(), center = Offset(w/2f, h * 0.25f))
                    // Body
                    val path = Path().apply {
                        moveTo(w/2f, h * 0.38f)
                        lineTo(w * 0.3f, h * 0.52f)
                        lineTo(w * 0.15f, h * 0.85f)
                        quadraticTo(w/2f, h * 0.95f, w * 0.85f, h * 0.85f)
                        lineTo(w * 0.7f, h * 0.52f)
                        close()
                    }
                    drawPath(path, color = DivineGold.copy(alpha = 0.6f))
                }
                
                // Active node indicator overlay
                Text(
                    text = activeNode.name,
                    color = DivineGold,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.offset(y = 45.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))

            // Selector Tabs for Nafas, Anfas, Tanfas, Nufus
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                nafasNodes.forEachIndexed { index, node ->
                    val isSelected = index == selectedNafasNode
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (isSelected) DivineGold else MysticalJade)
                            .border(1.dp, if (isSelected) DivineGold else SoftGold.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                            .clickable { selectedNafasNode = index }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = node.name,
                            color = if (isSelected) TextDarkGreen else TextSoftSage,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Explanation panel of selected Nafas Node
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MysticalJade, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${activeNode.name} (${activeNode.relation})",
                        color = DivineGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .background(BrightJade, RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = activeNode.portal, color = DivineGold, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = activeNode.description,
                    color = TextMintWhite,
                    fontSize = 11.sp,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

data class NafasNode(
    val id: Int,
    val name: String,
    val relation: String,
    val action: String,
    val portal: String,
    val description: String
)

// ==========================================
// 4. DZIKIR & RIYADHOH (COUNTER) SCREEN
// ==========================================
@Composable
fun DzikirRiyadhohScreen(viewModel: SufiViewModel) {
    val haptic = LocalHapticFeedback.current
    
    val selectedDdhikrId by viewModel.selectedDhikrId.collectAsState()
    val activeDhikrType by viewModel.activeDhikrType.collectAsState()
    val tasbihCount by viewModel.tasbihCount.collectAsState()
    val tasbihTarget by viewModel.tasbihTarget.collectAsState()
    
    // Stats
    val totalCountToday by viewModel.totalDhikrCountToday.collectAsState()
    val completedSessionsToday by viewModel.completedSessionsCountToday.collectAsState()
    
    var showCustomTargetDialog by remember { mutableStateOf(false) }
    var inputTargetValue by remember { mutableStateOf("100") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepEmerald)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Riyadhoh & Tasbih",
                color = DivineGold,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        // Dhikr Type Selector Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "PILIH WIRID / ZIKIR:",
                        color = DivineGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    
                    viewModel.dhikrTypes.forEach { type ->
                        val isSelected = type.id == selectedDdhikrId
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) BrightJade else Color.Transparent)
                                .clickable { viewModel.selectDhikrType(type.id) }
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = type.name,
                                    color = if (isSelected) DivineGold else TextMintWhite,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = type.description,
                                    color = TextSoftSage,
                                    fontSize = 10.sp
                                )
                            }
                            Text(
                                text = type.arabic,
                                color = DivineGold,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        // Tasbih Main Counter Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = activeDhikrType.arabic,
                            color = DivineGold,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(BrightJade)
                                .clickable {
                                    inputTargetValue = tasbihTarget.toString()
                                    showCustomTargetDialog = true
                                }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "Target: $tasbihTarget",
                                color = DivineGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))

                    // Circular Progress Ring & Tap Area
                    val progress = remember(tasbihCount, tasbihTarget) {
                        if (tasbihTarget > 0) (tasbihCount.toFloat() / tasbihTarget.toFloat()).coerceIn(0f, 1f) else 0f
                    }
                    
                    Box(
                        modifier = Modifier
                            .size(190.dp)
                            .clip(CircleShape)
                            .clickable {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.incrementCountBy(1)
                            }
                            .testTag("dhikr_tap_area"),
                        contentAlignment = Alignment.Center
                    ) {
                        // Drawing circles
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val r = (w / 2f) - 15.dp.toPx()
                            
                            // Background Ring
                            drawCircle(
                                color = BrightJade.copy(alpha = 0.5f),
                                radius = r,
                                style = Stroke(width = 10.dp.toPx())
                            )
                            
                            // Progress Ring
                            drawArc(
                                color = DivineGold,
                                startAngle = -90f,
                                sweepAngle = progress * 360f,
                                useCenter = false,
                                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }
                        
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = tasbihCount.toString(),
                                color = DivineGold,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "TAP UNTUK HITUNG",
                                color = TextSoftSage,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Buttons for +10, Reset, Save
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                viewModel.resetCounter()
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            },
                            border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.4f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = TextMintWhite)
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset", modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Reset", fontSize = 12.sp)
                        }

                        Button(
                            onClick = {
                                viewModel.incrementCountBy(10)
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrightJade, contentColor = DivineGold)
                        ) {
                            Text("+10", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }

                        Button(
                            onClick = {
                                viewModel.saveCurrentDhikrSession()
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = DivineGold, contentColor = TextDarkGreen)
                        ) {
                            Icon(Icons.Default.Check, contentDescription = "Save", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Simpan Sesi", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        // Today's Stats Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Statistik Hari Ini",
                        color = TextMintWhite,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Total Zikir", color = TextSoftSage, fontSize = 11.sp)
                            Text(text = "$totalCountToday", color = DivineGold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Sesi Selesai", color = TextSoftSage, fontSize = 11.sp)
                            Text(text = "$completedSessionsToday Sesi", color = DivineGold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    // Target Selection Dialogue Popup
    if (showCustomTargetDialog) {
        Dialog(onDismissRequest = { showCustomTargetDialog = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                border = BorderStroke(1.dp, DivineGold),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Atur Target Zikir",
                        color = DivineGold,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    OutlinedTextField(
                        value = inputTargetValue,
                        onValueChange = { inputTargetValue = it },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextMintWhite,
                            unfocusedTextColor = TextMintWhite,
                            focusedBorderColor = DivineGold,
                            unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                            cursorColor = DivineGold
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        TextButton(onClick = { showCustomTargetDialog = false }) {
                            Text("Batal", color = Color.White)
                        }
                        Button(
                            onClick = {
                                val target = inputTargetValue.toIntOrNull() ?: 100
                                viewModel.setTarget(target)
                                showCustomTargetDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = DivineGold, contentColor = TextDarkGreen)
                        ) {
                            Text("Simpan", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MaterialIconRenderer(type: IconType, size: androidx.compose.ui.unit.Dp) {
    when (type) {
        IconType.ALLAH_CALLIGRAPHY -> AllahCalligraphyIcon(modifier = Modifier.size(size))
        IconType.ALIF_CHAR -> {
            Text(
                text = "ا",
                color = DivineGold,
                fontSize = (size.value * 0.9f).sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )
        }
        IconType.BREATH_LUNGS -> {
            Icon(Icons.Default.Refresh, contentDescription = "Breath", tint = DivineGold, modifier = Modifier.size(size))
        }
        IconType.NAVEL_CENTER -> {
            Icon(Icons.Default.Adjust, contentDescription = "Navel", tint = DivineGold, modifier = Modifier.size(size))
        }
        IconType.BISMILLAH_POINT -> {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(size)) {
                Text(text = "ب", color = DivineGold, fontSize = (size.value * 0.9f).sp, fontWeight = FontWeight.Bold)
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 2.dp)
                        .size((size.value * 0.22f).dp)
                        .clip(CircleShape)
                        .background(DivineGold)
                )
            }
        }
        IconType.MUQOTTAAH_CODE -> {
            Icon(Icons.Default.Lock, contentDescription = "Code", tint = DivineGold, modifier = Modifier.size(size))
        }
        IconType.NUMBER_FOUR -> {
            Text(text = "٤", color = DivineGold, fontSize = (size.value * 0.8f).sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
        }
        IconType.NUMBER_SEVEN -> {
            Text(text = "٧", color = DivineGold, fontSize = (size.value * 0.8f).sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
        }
    }
}

// ==========================================
// 5. KAMUS RAHASIA (SEARCH / DICTIONARY) SCREEN
// ==========================================
@Composable
fun KamusRahasiaScreen(
    viewModel: SufiViewModel,
    onOpenMaterial: (String) -> Unit
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val searchMateriResults by viewModel.searchMateriResults.collectAsState()
    
    var selectedGlossaryCategory by remember { mutableStateOf("Semua") }
    
    val glossaryCategories = listOf(
        "Semua",
        "Tasawuf",
        "Hakikat",
        "Wirid & Riyadhoh",
        "Tarekat Mu'tabarah",
        "Tokoh Sufi"
    )
    
    val popularTags = listOf("Alif", "Nufus", "Ahadiyyah", "Nur Muhammad", "Martabat Tujuh", "Pusar", "Manikam", "Shalat Daim")

    val filteredDictionaryTerms = remember(searchResults, selectedGlossaryCategory) {
        if (selectedGlossaryCategory == "Semua") {
            searchResults
        } else {
            searchResults.filter { it.category == selectedGlossaryCategory }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepEmerald)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Kamus Perbendaharaan Rahasia",
            color = DivineGold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
        )
        
        // Mystical Info Card explaining the purpose of the glossary
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MysticalJade.copy(alpha = 0.5f)),
            border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.25f))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = "Kitab",
                    tint = DivineGold,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Himpunan istilah tasawuf, hakikat, wirid, riyadhoh, tarekat mu'tabarah, dan tokoh sufi — disusun untuk pengkaji, santri, peneliti, dan pengamal.",
                    color = TextSoftSage,
                    fontSize = 11.sp,
                    lineHeight = 15.sp
                )
            }
        }

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.setSearchQuery(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Cari istilah, tokoh, atau tarekat...", color = TextSoftSage.copy(alpha = 0.5f)) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = SoftGold) },
            trailingIcon = if (searchQuery.isNotEmpty()) {
                {
                    IconButton(onClick = { viewModel.setSearchQuery("") }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear", tint = SoftGold)
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = TextMintWhite,
                unfocusedTextColor = TextMintWhite,
                focusedContainerColor = MysticalJade,
                unfocusedContainerColor = MysticalJade,
                focusedBorderColor = DivineGold,
                unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                cursorColor = DivineGold
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        // Filter Categories Tabs
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(glossaryCategories) { category ->
                val isSelected = category == selectedGlossaryCategory
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isSelected) DivineGold else MysticalJade)
                        .border(1.dp, if (isSelected) DivineGold else SoftGold.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                        .clickable { selectedGlossaryCategory = category }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = category,
                        color = if (isSelected) TextDarkGreen else TextSoftSage,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        // Popular Tags Scroll Row
        Column(modifier = Modifier.padding(bottom = 8.dp)) {
            Text(text = "Kata Populer", color = TextSoftSage, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(popularTags) { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(BrightJade)
                            .border(1.dp, SoftGold.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                            .clickable { viewModel.setSearchQuery(tag) }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(text = tag, color = DivineGold, fontSize = 9.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }

        // Search/Filtered Results List
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Section: Dictionary Definitions
            if (filteredDictionaryTerms.isNotEmpty()) {
                item {
                    Text(
                        text = "Istilah Batiniah (${filteredDictionaryTerms.size})",
                        color = DivineGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
                
                items(filteredDictionaryTerms, key = { it.term }) { term ->
                    var isExpanded by remember { mutableStateOf(false) }
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateItem()
                            .animateContentSize()
                            .clickable { isExpanded = !isExpanded },
                        colors = CardDefaults.cardColors(containerColor = MysticalJade),
                        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = term.term,
                                        color = DivineGold,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = term.origin,
                                        color = TextSoftSage,
                                        fontSize = 10.sp,
                                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .background(BrightJade, RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = term.category,
                                        color = DivineGold,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = term.definition,
                                color = TextMintWhite,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                maxLines = if (isExpanded) Int.MAX_VALUE else 2,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                            
                            if (isExpanded) {
                                Spacer(modifier = Modifier.height(8.dp))
                                HorizontalDivider(color = SoftGold.copy(alpha = 0.1f), thickness = 1.dp)
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                Text(
                                    text = "Rujukan Praktis:",
                                    color = DivineGold,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = term.briefEx,
                                    color = TextSoftSage,
                                    fontSize = 11.sp,
                                    lineHeight = 15.sp
                                )
                                
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Book,
                                        contentDescription = "Kitab",
                                        tint = SoftGold,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Kitab Rujukan: ${term.sourceBook}",
                                        color = SoftGold,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            } else {
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Text(
                                        text = "Ketuk untuk membaca rujukan...",
                                        color = SoftGold.copy(alpha = 0.7f),
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Light
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Section: Matching Articles
            if (searchMateriResults.isNotEmpty()) {
                item {
                    Text(
                        text = "Materi Terkait (${searchMateriResults.size})",
                        color = DivineGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 10.dp, bottom = 2.dp)
                    )
                }
                
                items(searchMateriResults) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenMaterial(item.id) },
                        colors = CardDefaults.cardColors(containerColor = MysticalJade),
                        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(DeepEmerald)
                                    .padding(6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                MaterialIconRenderer(type = item.iconType, size = 18.dp)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.title, color = TextMintWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text(text = item.category, color = DivineGold, fontSize = 9.sp)
                            }
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Detail", tint = SoftGold, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            // Empty state helper
            if (filteredDictionaryTerms.isEmpty() && searchMateriResults.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tidak ada hasil pencarian. Coba kata kunci lain.", color = TextSoftSage, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

// ==========================================
// 6. FAVORITES SCREEN
// ==========================================
@Composable
fun FavoritesScreen(
    viewModel: SufiViewModel,
    onOpenMaterial: (String) -> Unit
) {
    var activeTab by remember { androidx.compose.runtime.mutableStateOf(0) }
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepEmerald)
            .statusBarsPadding()
    ) {
        // --- HEADER ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MysticalJade),
            border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "HIKMAH & AMALAN BATINIAH",
                    color = DivineGold,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Sinergi Nafas, Basmalah, Huruf Hijaiyah, & Dzikir Ma'rifat",
                    color = TextSoftSage,
                    fontSize = 11.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // --- CUSTOM SCROLLABLE TABS ROW ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val tabs = listOf(
                Triple("Rahasia Nafas", Icons.Default.Spa, 0),
                Triple("Hakikat Basmalah", Icons.Default.AutoAwesome, 1),
                Triple("Makna Huruf", Icons.Default.Book, 2),
                Triple("Amalan Dzikir", Icons.Default.RadioButtonChecked, 3)
            )

            tabs.forEach { (label, icon, idx) ->
                val isSelected = activeTab == idx
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) DivineGold else MysticalJade)
                        .border(1.dp, if (isSelected) DivineGold else SoftGold.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                        .clickable { activeTab = idx }
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = if (isSelected) TextDarkGreen else DivineGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = label,
                        color = if (isSelected) TextDarkGreen else TextMintWhite,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- ACTIVE SCREEN CONTENT ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            when (activeTab) {
                0 -> {
                    // ==========================================
                    // 1. MODUL RAHASIA NAFAS SUFI (WITH BREATHING TIMER)
                    // ==========================================
                    var breathingActive by remember { androidx.compose.runtime.mutableStateOf(false) }
                    var breathingPhase by remember { androidx.compose.runtime.mutableStateOf(0) } // 0=Tarik, 1=Tahan, 2=Hembus, 3=Tahan
                    var breathingSecondsLeft by remember { androidx.compose.runtime.mutableStateOf(4) }

                    LaunchedEffect(breathingActive) {
                        if (breathingActive) {
                            while (true) {
                                delay(1000)
                                if (breathingSecondsLeft > 1) {
                                    breathingSecondsLeft--
                                } else {
                                    breathingPhase = (breathingPhase + 1) % 4
                                    breathingSecondsLeft = 4
                                }
                            }
                        } else {
                            breathingPhase = 0
                            breathingSecondsLeft = 4
                        }
                    }

                    // Animate breathing circle scale factor
                    val progressFactor = (4 - breathingSecondsLeft) / 4f
                    val radiusFactor = when (breathingPhase) {
                        0 -> 1.0f + (progressFactor * 0.5f) // grows 1.0 -> 1.5
                        1 -> 1.5f // stays full
                        2 -> 1.5f - (progressFactor * 0.5f) // shrinks 1.5 -> 1.0
                        3 -> 1.0f // stays small
                        else -> 1.0f
                    }
                    val animatedRadiusFactor by androidx.compose.animation.core.animateFloatAsState(
                        targetValue = if (breathingActive) radiusFactor else 1.1f,
                        animationSpec = androidx.compose.animation.core.tween(1000)
                    )

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Rahasia Kedalaman Nafas",
                                        color = DivineGold,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "Nafas adalah tali penghubung batin dan jasad batiniah. Penyelarasan nafas menghancurkan ego keduniawian dan membawa ruh kembali tenang dalam kesadaran Ilahi.",
                                        color = TextMintWhite.copy(alpha = 0.9f),
                                        fontSize = 11.sp,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }

                        // Breathing Circle Card
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(160.dp)
                                            .graphicsLayer(
                                                scaleX = animatedRadiusFactor,
                                                scaleY = animatedRadiusFactor
                                            )
                                            .clip(CircleShape)
                                            .background(
                                                brush = androidx.compose.ui.graphics.Brush.radialGradient(
                                                    colors = if (breathingActive && (breathingPhase == 0 || breathingPhase == 1)) {
                                                        listOf(DivineGold.copy(alpha = 0.5f), BrightJade.copy(alpha = 0.1f))
                                                    } else {
                                                        listOf(BrightJade.copy(alpha = 0.4f), Color.Transparent)
                                                    }
                                                )
                                            )
                                            .border(
                                                width = 2.dp,
                                                color = if (breathingActive) DivineGold else SoftGold.copy(alpha = 0.4f),
                                                shape = CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = if (!breathingActive) "NAFAS SUFI" else when (breathingPhase) {
                                                    0 -> "TARIK NAFAS"
                                                    1 -> "TAHAN"
                                                    2 -> "HEMBUS NAFAS"
                                                    3 -> "TAHAN"
                                                    else -> "NAFAS"
                                                },
                                                color = if (breathingActive && breathingPhase <= 1) DivineGold else TextMintWhite,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                textAlign = TextAlign.Center
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = if (breathingActive) "${breathingSecondsLeft}s" else "Siap",
                                                color = TextSoftSage,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(24.dp))

                                    Button(
                                        onClick = { breathingActive = !breathingActive },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (breathingActive) Color(0xFFC0392B) else BrightJade
                                        ),
                                        shape = RoundedCornerShape(24.dp),
                                        modifier = Modifier.height(45.dp)
                                    ) {
                                        Text(
                                            text = if (breathingActive) "Hentikan Penyelarasan" else "Mulai Penyelarasan Nafas",
                                            color = TextMintWhite,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }

                        // Four Levels of Nafas Card
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Empat Dimensi Nafas Batiniah",
                                        color = DivineGold,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )

                                    val dimensions = listOf(
                                        "1. Nafas" to "Keluar-masuk udara zahir lewat hidung, menyegarkan sel jasad fisik manusia.",
                                        "2. Anfas" to "Menaik-menurunnya energi ruhani di tenggorokan, penghubung jasad dan qolbu.",
                                        "3. Nufus" to "Nafas batiniah yang menetap stabil di dalam jantung qolbu, menghidupkan rasa batin.",
                                        "4. Tanaffas" to "Peleburan seluruh energi batin di dalam kesadaran Zat-Nya yang tak berujung."
                                    )

                                    dimensions.forEach { (title, desc) ->
                                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                                            Text(text = title, color = DivineGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            Text(text = desc, color = TextSoftSage, fontSize = 10.sp, lineHeight = 14.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // ==========================================
                    // 2. MODUL HAKIKAT BISMILLAH
                    // ==========================================
                    var activeSection by remember { androidx.compose.runtime.mutableStateOf(0) }

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 32.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "بِسْمِ اللهِ الرَّحْمٰنِ الرَّحِيْمِ",
                                        color = DivineGold,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    )
                                    Text(
                                        text = "Kunci Pembuka Khazanah Ketuhanan",
                                        color = TextMintWhite,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Menguak makna mistik di balik 19 huruf Basmalah yang menjadi perisai jiwa dan jembatan kebersatuan ilahi.",
                                        color = TextSoftSage,
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                        }

                        // Decoder Selection Card
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Sentuh Bagian Basmalah Untuk Membuka Tabir:",
                                        color = DivineGold,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    )

                                    val basmalahParts = listOf(
                                        "بِسْمِ (Bismi)" to "Menghancurkan keakuan diri (Fana). Masuk ke dalam rahasia Asma-Nya untuk mewujudkan segala amal kehidupan.",
                                        "اللهِ (Allah)" to "Nama Teragung (Ismul A'zhom). Menghimpun seluruh Sifat Keindahan (Jamal) dan Keagungan (Jalal).",
                                        "الرَّحْمٰنِ (Ar-Rahman)" to "Nafas Kasih Sayang semesta yang menciptakan, menghidupkan, dan mencukupi seluruh makhluk lahiriah.",
                                        "الرَّحِيْمِ (Ar-Rahim)" to "Rahmat batin khusus yang menuntun jiwa-jiwa terpilih kembali bersatu dalam puncak kema'rifatan sejati.",
                                        "Rahasia Titik Huruf Ba (ب)" to "Titik di bawah Ba melambangkan asalnya seluruh eksistensi. 'Segala yang ada berawal dan berakhir dari titik rahasia kebenaran sejati.'"
                                    )

                                    basmalahParts.forEachIndexed { idx, (part, explanation) ->
                                        val isChosen = activeSection == idx
                                        Card(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 4.dp)
                                                .clickable { activeSection = idx },
                                            colors = CardDefaults.cardColors(
                                                containerColor = if (isChosen) BrightJade.copy(alpha = 0.6f) else Color.Transparent
                                            ),
                                            border = BorderStroke(
                                                width = 1.dp,
                                                color = if (isChosen) DivineGold else SoftGold.copy(alpha = 0.1f)
                                            )
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(12.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(32.dp)
                                                        .clip(CircleShape)
                                                        .background(if (isChosen) DivineGold else BrightJade),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = (idx + 1).toString(),
                                                        color = if (isChosen) TextDarkGreen else DivineGold,
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                                Spacer(modifier = Modifier.width(12.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = part,
                                                        color = if (isChosen) DivineGold else TextMintWhite,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    if (isChosen) {
                                                        Spacer(modifier = Modifier.height(4.dp))
                                                        Text(
                                                            text = explanation,
                                                            color = TextMintWhite.copy(alpha = 0.9f),
                                                            fontSize = 11.sp,
                                                            lineHeight = 15.sp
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
                }

                2 -> {
                    // ==========================================
                    // 3. MODUL RAHASIA HURUF HIJAIYAH (INTERACTIVE ABJAD MAP)
                    // ==========================================
                    val letters = listOf(
                        Triple("ا", "Alif", "Nilai: 1 - Ahadiyyah (Keadaan Esa Tanpa Awal Akhir)"),
                        Triple("ب", "Ba", "Nilai: 2 - Al-Baqi (Keabadian Nur Muhammad di Alam Lahut)"),
                        Triple("ت", "Ta", "Nilai: 400 - At-Tawbah (Gerbang Kembali Mensucikan Jiwa)"),
                        Triple("ث", "Tsa", "Nilai: 500 - Ats-Tsabat (Keteguhan Hati Menghadap batin)"),
                        Triple("ج", "Jim", "Nilai: 3 - Al-Jamal (Keindahan Sifat Ketuhanan Yang Mutlak)"),
                        Triple("ح", "Ha", "Nilai: 8 - Al-Hayat (Kehidupan Ruhani Abadi Yang Bersumber Dari-Nya)"),
                        Triple("خ", "Kha", "Nilai: 600 - Al-Kholiq (Pencipta Rahasia Yang Menampakkan Wujud)"),
                        Triple("د", "Dal", "Nilai: 4 - Ad-Daim (Kelestarian Abadi Jiwa yang Bersatu)"),
                        Triple("ذ", "Dzal", "Nilai: 700 - Adz-Dzikr (Mengingat Hakikat Wujud yang Sebenarnya)"),
                        Triple("ر", "Ra", "Nilai: 200 - Ar-Rububiyyah (Pemeliharaan Sempurna Atas Semesta)"),
                        Triple("ز", "Zai", "Nilai: 7 - Az-Zuhud (Pelepasan Dunia Demi Ketenangan Ruhani)"),
                        Triple("س", "Sin", "Nilai: 60 - As-Salam (Kedamaian Jiwa yang Berserah Diri)"),
                        Triple("ش", "Syin", "Nilai: 300 - Asy-Syukur (Puncak Kesadaran Nikmat-Nya)"),
                        Triple("ص", "Shod", "Nilai: 90 - Ash-Shofa (Kemurnian Qolbu yang Bersih dari Noda)"),
                        Triple("ض", "Dhod", "Nilai: 800 - Adh-Dhiya (Cahaya batiniah penembus malam)"),
                        Triple("ط", "Tho", "Nilai: 9 - Ath-Thoharoh (Pensucian Batin Sejati dari Syirik)"),
                        Triple("ظ", "Zho", "Nilai: 900 - Azh-Zhohir (Bahwa Tiada yang Nyata Melainkan Dia)"),
                        Triple("ع", "Ain", "Nilai: 70 - Al-Ilm (Samudra Ilmu Batiniah Penguak Tirai Rahasia)"),
                        Triple("غ", "Ghoin", "Nilai: 1000 - Al-Ghoib (Kedalaman Alam Misteri Rahasia Agung)"),
                        Triple("ف", "Fa", "Nilai: 80 - Al-Fana (Peleburan Sifat Manusia ke Sifat Ketuhanan)"),
                        Triple("ق", "Qof", "Nilai: 100 - Al-Qurb (Kedekatan Tanpa Jarak Antara Hamba-Khalik)"),
                        Triple("ك", "Kaf", "Nilai: 20 - Al-Kamal (Kesempurnaan Sejati Ruh Insan Kamil)"),
                        Triple("ل", "Lam", "Nilai: 30 - Al-Luthf (Kelembutan Rahmat Pengikis Sifat Ego)"),
                        Triple("م", "Mim", "Nilai: 40 - Al-Mautu (Kematian Ego Sebelum Kematian Jasad)"),
                        Triple("ن", "Nun", "Nilai: 50 - An-Nur (Cahaya Sejati Penerang Kegelapan Akal)"),
                        Triple("و", "Wawu", "Nilai: 6 - Al-Wahdah (Kesatuan Mutlak Segala Sifat & Wujud)"),
                        Triple("هـ", "Ha Kecil", "Nilai: 5 - Al-Huwiyyah (Hakikat Zat Gaib Yang Maha Samar)"),
                        Triple("ي", "Ya", "Nilai: 10 - Al-Yaqin (Keyakinan Sejati Penguak Segala Tabir)")
                    )

                    var selectedLetterIdx by remember { androidx.compose.runtime.mutableStateOf(0) }
                    val currentLetter = letters[selectedLetterIdx]

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 32.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Rahasia 28 Huruf Hijaiyah",
                                        color = DivineGold,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Setiap huruf batiniah menyimpan bobot energi kosmik spiritual (Gematria/Abjad) dan isyarat ma'rifat batiniah yang agung.",
                                        color = TextMintWhite,
                                        fontSize = 10.sp,
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                        }

                        // Letters Grid
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Daftar Huruf Batiniah (Pilih untuk membedah):",
                                        color = DivineGold,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    )

                                    val rowCount = (letters.size + 3) / 4
                                    for (rowIndex in 0 until rowCount) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            for (colIndex in 0 until 4) {
                                                val letterIndex = rowIndex * 4 + colIndex
                                                if (letterIndex < letters.size) {
                                                    val letterData = letters[letterIndex]
                                                    val isSelected = selectedLetterIdx == letterIndex
                                                    Box(
                                                        modifier = Modifier
                                                            .size(48.dp)
                                                            .clip(CircleShape)
                                                            .background(if (isSelected) DivineGold else BrightJade)
                                                            .border(
                                                                width = 1.dp,
                                                                color = if (isSelected) DivineGold else SoftGold.copy(alpha = 0.2f),
                                                                shape = CircleShape
                                                            )
                                                            .clickable { selectedLetterIdx = letterIndex },
                                                        contentAlignment = Alignment.Center
                                                    ) {
                                                        Text(
                                                            text = letterData.first,
                                                            color = if (isSelected) TextDarkGreen else TextMintWhite,
                                                            fontSize = 18.sp,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                } else {
                                                    Spacer(modifier = Modifier.size(48.dp))
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Letter Detail Panel
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.5f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(CircleShape)
                                            .background(DivineGold),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = currentLetter.first,
                                            color = TextDarkGreen,
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column {
                                        Text(
                                            text = "Huruf ${currentLetter.second}",
                                            color = DivineGold,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = currentLetter.third,
                                            color = TextMintWhite,
                                            fontSize = 11.sp,
                                            lineHeight = 15.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                3 -> {
                    // ==========================================
                    // 4. MODUL AMALAN DZIKIR (OFFLINE DIGITAL TASBIH BOARD)
                    // ==========================================
                    val dzikirs = listOf(
                        Triple("Zikir Nafas (Hu - Allah)", "هُو - اَللهُ", "Zikir rahasia sinkronisasi nafas keluar (Hu) masuk (Allah) untuk membersihkan hati."),
                        Triple("Zikir Tauhid (Nafian-Isbatan)", "لَا اِلٰهَ اِلَّا اللهُ", "Meniadakan eksistensi semu makhluk dan menegaskan Kebenaran Zat Mutlak."),
                        Triple("Zikir Ismu Dzat (Allah - Allah)", "اَللهُ - اَللهُ", "Menghunjamkan asma-Nya ke lathifah qolbi batiniah terdalam."),
                        Triple("Zikir Hayat (Lentera Qolbi)", "يَا حَيُّ يَا قَيُّوْمُ", "Menghidupkan lentera batiniah agar memperoleh ilmu hakekat ma'rifat langsung.")
                    )

                    var selectedDzikirIdx by remember { androidx.compose.runtime.mutableStateOf(0) }
                    val currentDzikir = dzikirs[selectedDzikirIdx]
                    var countState by remember { androidx.compose.runtime.mutableStateOf(0) }
                    val targetValue = if (selectedDzikirIdx == 2) 1000 else 100

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Pilih Wirid Dzikir Batiniah:",
                                        color = DivineGold,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )

                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        dzikirs.forEachIndexed { idx, (name, _, _) ->
                                            val isChosen = selectedDzikirIdx == idx
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(if (isChosen) DivineGold else BrightJade)
                                                    .clickable {
                                                        selectedDzikirIdx = idx
                                                        countState = 0
                                                    }
                                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                                            ) {
                                                Text(
                                                    text = name.substringBefore(" ("),
                                                    color = if (isChosen) TextDarkGreen else TextMintWhite,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Interactive Tasbih Card with TAP circle
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MysticalJade),
                                border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = currentDzikir.first,
                                        color = DivineGold,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = currentDzikir.second,
                                        color = TextMintWhite,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                    Text(
                                        text = currentDzikir.third,
                                        color = TextSoftSage,
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 14.sp
                                    )

                                    Spacer(modifier = Modifier.height(20.dp))

                                    // Circular Tap Button
                                    Box(
                                        modifier = Modifier
                                            .size(150.dp)
                                            .clip(CircleShape)
                                            .background(
                                                brush = androidx.compose.ui.graphics.Brush.radialGradient(
                                                    colors = listOf(DivineGold.copy(alpha = 0.2f), BrightJade.copy(alpha = 0.5f))
                                                )
                                            )
                                            .border(2.dp, DivineGold, CircleShape)
                                            .clickable {
                                                countState++
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = "$countState",
                                                color = TextMintWhite,
                                                fontSize = 32.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "/ $targetValue",
                                                color = DivineGold,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceEvenly
                                    ) {
                                        Button(
                                            onClick = { countState = 0 },
                                            colors = ButtonDefaults.buttonColors(containerColor = BrightJade),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Text("Reset", color = TextMintWhite, fontSize = 11.sp)
                                        }

                                        Button(
                                            onClick = {
                                                if (countState > 0) {
                                                    viewModel.saveDhikrSessionDirect(
                                                        id = currentDzikir.first,
                                                        count = countState,
                                                        target = targetValue
                                                    )
                                                    android.widget.Toast.makeText(
                                                        context,
                                                        "Zikir berhasil disimpan ke riwayat",
                                                        android.widget.Toast.LENGTH_SHORT
                                                    ).show()
                                                    countState = 0
                                                }
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = DivineGold),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Text("Simpan Sesi", color = TextDarkGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// ADMIN DASHBOARD SCREEN
// ==========================================
@Composable
fun AdminDashboardScreen(
    viewModel: SufiViewModel,
    onBack: () -> Unit,
    onNavigateToDetail: (String) -> Unit
) {
    var showAddEditDialog by remember { mutableStateOf(false) }
    var selectedItemToEdit by remember { mutableStateOf<MaterialItem?>(null) }
    
    // Form fields
    var idInput by remember { mutableStateOf("") }
    var titleInput by remember { mutableStateOf("") }
    var categoryInput by remember { mutableStateOf("Nama Allah") }
    var descriptionInput by remember { mutableStateOf("") }
    var iconTypeInput by remember { mutableStateOf(IconType.ALLAH_CALLIGRAPHY) }
    var syariatInput by remember { mutableStateOf("") }
    var tarekatInput by remember { mutableStateOf("") }
    var hakikatInput by remember { mutableStateOf("") }
    var makrifatInput by remember { mutableStateOf("") }
    var zikirNameInput by remember { mutableStateOf("") }
    var zikirArabicInput by remember { mutableStateOf("") }
    var zikirLatinInput by remember { mutableStateOf("") }
    var zikirTranslationInput by remember { mutableStateOf("") }
    var zikirInstructionInput by remember { mutableStateOf("") }
    
    // Hero Banner edit state
    val heroQuote by viewModel.heroQuote.collectAsState()
    val heroAuthor by viewModel.heroAuthor.collectAsState()
    val heroBgType by viewModel.heroBackgroundType.collectAsState()
    
    var quoteEditInput by remember { mutableStateOf(heroQuote) }
    var authorEditInput by remember { mutableStateOf(heroAuthor) }
    var selectedBgType by remember { mutableStateOf(heroBgType) }
    val heroBgUri by viewModel.heroBackgroundImageUri.collectAsState()
    var imageUrlEditInput by remember { mutableStateOf(heroBgUri ?: "") }
    
    // Synchronize editing states
    LaunchedEffect(heroQuote, heroAuthor, heroBgType, heroBgUri) {
        quoteEditInput = heroQuote
        authorEditInput = heroAuthor
        selectedBgType = heroBgType
        imageUrlEditInput = heroBgUri ?: ""
    }
    
    val allMaterials by viewModel.allMaterials.collectAsState()
    var selectedAdminCategory by remember { mutableStateOf("Semua") }
    
    val filteredAdminMaterials = if (selectedAdminCategory == "Semua") {
        allMaterials
    } else {
        allMaterials.filter { it.category == selectedAdminCategory }
    }
    
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.updateHeroBannerImage(uri.toString())
            selectedBgType = 5
            viewModel.updateHeroBanner(quoteEditInput, authorEditInput, 5)
        }
    }
    
    fun openForAdd() {
        selectedItemToEdit = null
        idInput = "materi_" + System.currentTimeMillis()
        titleInput = ""
        categoryInput = "Nama Allah"
        descriptionInput = ""
        iconTypeInput = IconType.ALLAH_CALLIGRAPHY
        syariatInput = ""
        tarekatInput = ""
        hakikatInput = ""
        makrifatInput = ""
        zikirNameInput = ""
        zikirArabicInput = ""
        zikirLatinInput = ""
        zikirTranslationInput = ""
        zikirInstructionInput = ""
        showAddEditDialog = true
    }
    
    fun openForEdit(item: MaterialItem) {
        selectedItemToEdit = item
        idInput = item.id
        titleInput = item.title
        categoryInput = item.category
        descriptionInput = item.description
        iconTypeInput = item.iconType
        syariatInput = item.syariat
        tarekatInput = item.tarekat
        hakikatInput = item.hakikat
        makrifatInput = item.makrifat
        zikirNameInput = item.relatedDhikrName ?: ""
        zikirArabicInput = item.dhikrArabic ?: ""
        zikirLatinInput = item.dhikrLatin ?: ""
        zikirTranslationInput = item.dhikrTranslation ?: ""
        zikirInstructionInput = item.dhikrInstruction ?: ""
        showAddEditDialog = true
    }

    var isAuthorized by rememberSaveable { mutableStateOf(false) }
    var passwordInput by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    if (!isAuthorized) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(DeepEmerald, MysticalJade, DeepEmerald)
                    )
                )
                .statusBarsPadding()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .border(BorderStroke(1.dp, DivineGold.copy(alpha = 0.5f)), RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = MysticalJade.copy(alpha = 0.9f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MysticalJade)
                                .border(1.dp, SoftGold.copy(alpha = 0.3f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Kembali",
                                tint = DivineGold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(DivineGold.copy(alpha = 0.15f))
                            .border(1.5.dp, DivineGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Terkunci",
                            tint = DivineGold,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Gerbang Makrifat",
                        style = MaterialTheme.typography.headlineSmall,
                        color = DivineGold,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Silakan masukkan kunci rahasia untuk mengakses dashboard.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSoftSage,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                        value = passwordInput,
                        onValueChange = { 
                            passwordInput = it
                            if (errorMessage.isNotEmpty()) errorMessage = ""
                        },
                        label = { Text("Kunci Rahasia", color = SoftGold) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextMintWhite,
                            unfocusedTextColor = TextMintWhite,
                            focusedBorderColor = DivineGold,
                            unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                            cursorColor = DivineGold,
                            focusedLabelColor = DivineGold,
                            unfocusedLabelColor = SoftGold
                        ),
                        visualTransformation = if (passwordVisible) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password
                        ),
                        trailingIcon = {
                            val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(imageVector = image, contentDescription = "Toggle Visibility", tint = SoftGold)
                            }
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("password_input")
                    )

                    if (errorMessage.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = errorMessage,
                            color = Color(0xFFE57373),
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            if (passwordInput == "hu4111") {
                                isAuthorized = true
                            } else {
                                errorMessage = "Kunci rahasia salah. Silakan coba kembali."
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DivineGold),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("login_button")
                    ) {
                        Text(
                            text = "Buka Gerbang",
                            color = DeepEmerald,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    } else {
        Box(
            modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepEmerald, MysticalJade, DeepEmerald)
                )
            )
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MysticalJade)
                        .border(1.dp, SoftGold.copy(alpha = 0.3f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Kembali",
                        tint = DivineGold
                    )
                }
                
                Text(
                    text = "DASHBOARD ADMIN",
                    color = DivineGold,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                
                IconButton(
                    onClick = { openForAdd() },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MysticalJade)
                        .border(1.dp, DivineGold.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Tambah Materi",
                        tint = DivineGold
                    )
                }
            }
            
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Section 1: Hero Banner Config
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MysticalJade.copy(alpha = 0.8f)),
                        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.25f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "KELOLA BANNER HERO",
                                color = DivineGold,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                            
                            OutlinedTextField(
                                value = quoteEditInput,
                                onValueChange = { quoteEditInput = it },
                                label = { Text("Kutipan Hero (Quote)", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            OutlinedTextField(
                                value = authorEditInput,
                                onValueChange = { authorEditInput = it },
                                label = { Text("Penulis / Sumber", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            Text(
                                text = "Pilih Tema Background:",
                                color = TextMintWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            
                            val bgStyles = listOf(
                                "Sunset Hening",
                                "Kitab Makrifat",
                                "Gerbang Sufi",
                                "Riak Jiwa",
                                "Golden Twilight",
                                "Custom Uploaded Image"
                            )
                            
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                bgStyles.forEachIndexed { idx, label ->
                                    val isSelected = selectedBgType == idx
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isSelected) DivineGold else DeepEmerald)
                                            .border(1.dp, if (isSelected) DivineGold else SoftGold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                            .clickable { 
                                                selectedBgType = idx 
                                                viewModel.updateHeroBanner(quoteEditInput, authorEditInput, idx)
                                            }
                                            .padding(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = label,
                                            color = if (isSelected) DeepEmerald else TextMintWhite,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            
                            // Custom Image Upload Button
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { launcher.launch(arrayOf("image/*")) },
                                    colors = ButtonDefaults.buttonColors(containerColor = BrightJade),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CloudUpload,
                                        contentDescription = "Upload",
                                        tint = DivineGold,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Unggah Gambar Custom",
                                        color = TextMintWhite,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                
                                if (heroBgUri != null) {
                                    IconButton(
                                        onClick = {
                                            viewModel.updateHeroBannerImage(null)
                                            imageUrlEditInput = ""
                                            if (selectedBgType == 5) {
                                                selectedBgType = 0
                                                viewModel.updateHeroBanner(quoteEditInput, authorEditInput, 0)
                                            }
                                        },
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color.Red.copy(alpha = 0.2f))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Hapus Gambar",
                                            tint = Color.Red
                                        )
                                    }
                                }
                            }

                            // Or Paste Image URL Input
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = imageUrlEditInput,
                                    onValueChange = { imageUrlEditInput = it },
                                    label = { Text("Atau masukkan URL Gambar (.jpg/.png)", color = TextSoftSage, fontSize = 11.sp) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = TextMintWhite,
                                        unfocusedTextColor = TextMintWhite,
                                        focusedBorderColor = DivineGold,
                                        unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                        focusedLabelColor = DivineGold
                                    ),
                                    modifier = Modifier.weight(1f),
                                    singleLine = true,
                                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp)
                                )
                                Button(
                                    onClick = {
                                        if (imageUrlEditInput.isNotBlank()) {
                                            viewModel.updateHeroBannerImage(imageUrlEditInput)
                                            selectedBgType = 5
                                            viewModel.updateHeroBanner(quoteEditInput, authorEditInput, 5)
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = MysticalJade),
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.5f))
                                ) {
                                    Text("Gunakan URL", color = DivineGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                colors = CardDefaults.cardColors(containerColor = DeepEmerald.copy(alpha = 0.6f)),
                                border = BorderStroke(1.dp, DivineGold.copy(alpha = 0.3f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Info,
                                            contentDescription = "Info",
                                            tint = DivineGold,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "Petunjuk Unggah File dari Komputer",
                                            color = DivineGold,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "1. Seret & Lepas (Drag & Drop) file gambar (.jpg/.png) dari komputer Anda langsung ke dalam layar emulator ini.\n" +
                                               "2. Klik tombol 'Unggah Gambar Custom' di atas.\n" +
                                               "3. Layar pemilih file internal komputer akan langsung terbuka (bukan galeri foto/album cloud).\n" +
                                               "4. Pilih folder 'Downloads' atau 'Unduhan' di menu samping pengelola file sistem untuk langsung memilih gambar komputer Anda.",
                                        color = TextMintWhite.copy(alpha = 0.85f),
                                        fontSize = 10.sp,
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                            
                            Button(
                                onClick = {
                                    viewModel.updateHeroBanner(quoteEditInput, authorEditInput, selectedBgType)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = DivineGold),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Terapkan Perubahan Banner", color = DeepEmerald, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                
                // Theme Color Palette Card
                item {
                    val currentThemeIdx by viewModel.selectedThemeIndex.collectAsState()
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MysticalJade.copy(alpha = 0.8f)),
                        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.25f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Palette,
                                    contentDescription = "Theme",
                                    tint = DivineGold,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "PALETTE WARNA TEMA APLIKASI",
                                    color = DivineGold,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                            }
                            
                            Text(
                                text = "Ubah warna utama, latar belakang, dan aksen batiniah di seluruh aplikasi secara instan:",
                                color = TextSoftSage,
                                fontSize = 11.sp
                            )
                            
                            val themeOptions = listOf(
                                Triple("Sacred Emerald", Color(0xFF041A12), Color(0xFFE5C158)),
                                Triple("Celestial Sapphire", Color(0xFF0D1B2A), Color(0xFF81D4FA)),
                                Triple("Cosmic Amethyst", Color(0xFF12001F), Color(0xFFFFB74D)),
                                Triple("Golden Twilight", Color(0xFF261200), Color(0xFFFFD54F)),
                                Triple("Royal Al-Noor (Kontras Terang-Gelap)", Color(0xFFF9F7F2), Color(0xFF996515)),
                                Triple("Velvet Midnight & Gold (Mewah Gelap)", Color(0xFF090A0C), Color(0xFFFFD700))
                            )
                            
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                themeOptions.forEachIndexed { idx, theme ->
                                    val isSelected = currentThemeIdx == idx
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isSelected) BrightJade.copy(alpha = 0.4f) else Color.Transparent)
                                            .border(
                                                width = 1.dp,
                                                color = if (isSelected) DivineGold else SoftGold.copy(alpha = 0.15f),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .clickable { viewModel.selectTheme(idx) }
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(24.dp)
                                                    .clip(RoundedCornerShape(4.dp))
                                                    .background(theme.second)
                                                    .border(1.dp, theme.third, RoundedCornerShape(4.dp)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(8.dp)
                                                        .clip(CircleShape)
                                                        .background(theme.third)
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Text(
                                                text = theme.first,
                                                color = TextMintWhite,
                                                fontSize = 13.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                            )
                                        }
                                        
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { viewModel.selectTheme(idx) },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = DivineGold,
                                                unselectedColor = SoftGold.copy(alpha = 0.6f)
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                
                // Section 2: Main Categories Tabs Filter
                item {
                    val categories = listOf("Semua", "Nama Allah", "Huruf Hijaiyah", "Nafas", "Rahasia Angka")
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "KELOLA PER KATEGORI UTAMA:",
                            color = SoftGold,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.5.sp
                        )
                        
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            categories.forEach { cat ->
                                val isSelected = selectedAdminCategory == cat
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(20.dp))
                                        .background(if (isSelected) DivineGold else MysticalJade)
                                        .border(
                                            width = 1.dp,
                                            color = if (isSelected) DivineGold else SoftGold.copy(alpha = 0.3f),
                                            shape = RoundedCornerShape(20.dp)
                                        )
                                        .clickable { selectedAdminCategory = cat }
                                        .padding(horizontal = 16.dp, vertical = 8.dp)
                                ) {
                                    Text(
                                        text = cat,
                                        color = if (isSelected) DeepEmerald else TextMintWhite,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // Section 3: Materials Management Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Daftar Materi (${filteredAdminMaterials.size} / ${allMaterials.size})",
                            color = TextMintWhite,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        
                        TextButton(onClick = { openForAdd() }) {
                            Icon(Icons.Default.Add, contentDescription = "Tambah", tint = DivineGold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Materi Baru", color = DivineGold, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                
                // Section 4: Materials List
                items(filteredAdminMaterials) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MysticalJade),
                        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.2f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(DeepEmerald)
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    MaterialIconRenderer(type = item.iconType, size = 20.dp)
                                }
                                
                                Spacer(modifier = Modifier.width(12.dp))
                                
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.title,
                                        color = TextMintWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = item.category,
                                        color = DivineGold,
                                        fontSize = 10.sp
                                    )
                                }
                                
                                Row {
                                    IconButton(onClick = { onNavigateToDetail(item.id) }) {
                                        Icon(Icons.Default.Visibility, contentDescription = "Lihat", tint = TextSoftSage)
                                    }
                                    IconButton(onClick = { openForEdit(item) }) {
                                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = DivineGold)
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.deleteMaterial(item.id)
                                        }
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = Color.Red.copy(alpha = 0.7f))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        
        // Form Dialog (Add / Edit Material)
        if (showAddEditDialog) {
            Dialog(onDismissRequest = { showAddEditDialog = false }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.85f)
                        .padding(vertical = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = DeepEmerald),
                    border = BorderStroke(1.dp, DivineGold),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = if (selectedItemToEdit == null) "TAMBAH MATERI BARU" else "EDIT MATERI",
                            color = DivineGold,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = titleInput,
                                onValueChange = { titleInput = it },
                                label = { Text("Judul Materi", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            Text("Kategori:", color = TextMintWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            val availableCats = listOf("Nama Allah", "Huruf Hijaiyah", "Nafas", "Rahasia Angka")
                            Row(
                                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                availableCats.forEach { cat ->
                                    val isSel = categoryInput == cat
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isSel) DivineGold else MysticalJade)
                                            .border(1.dp, if (isSel) DivineGold else SoftGold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                            .clickable { categoryInput = cat }
                                            .padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = cat,
                                            color = if (isSel) DeepEmerald else TextMintWhite,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            
                            OutlinedTextField(
                                value = descriptionInput,
                                onValueChange = { descriptionInput = it },
                                label = { Text("Deskripsi Singkat", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth(),
                                maxLines = 3
                            )
                            
                            Text("Icon Visual:", color = TextMintWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            val iconTypes = IconType.values()
                            Row(
                                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                iconTypes.forEach { type ->
                                    val isSel = iconTypeInput == type
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isSel) DivineGold else MysticalJade)
                                            .border(1.dp, if (isSel) DivineGold else SoftGold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                            .clickable { iconTypeInput = type }
                                            .padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = type.name.replace("_", " "),
                                            color = if (isSel) DeepEmerald else TextMintWhite,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            
                            OutlinedTextField(
                                value = syariatInput,
                                onValueChange = { syariatInput = it },
                                label = { Text("Penjelasan Syariat", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )
                            
                            OutlinedTextField(
                                value = tarekatInput,
                                onValueChange = { tarekatInput = it },
                                label = { Text("Penjelasan Tarekat", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )
                            
                            OutlinedTextField(
                                value = hakikatInput,
                                onValueChange = { hakikatInput = it },
                                label = { Text("Penjelasan Hakikat", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )
                            
                            OutlinedTextField(
                                value = makrifatInput,
                                onValueChange = { makrifatInput = it },
                                label = { Text("Penjelasan Makrifat", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )
                            
                            Text("Amalan Zikir Terkait (Opsional):", color = DivineGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            
                            OutlinedTextField(
                                value = zikirNameInput,
                                onValueChange = { zikirNameInput = it },
                                label = { Text("Nama Zikir", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            OutlinedTextField(
                                value = zikirArabicInput,
                                onValueChange = { zikirArabicInput = it },
                                label = { Text("Lafadz Arab", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            OutlinedTextField(
                                value = zikirLatinInput,
                                onValueChange = { zikirLatinInput = it },
                                label = { Text("Lafadz Latin", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            OutlinedTextField(
                                value = zikirTranslationInput,
                                onValueChange = { zikirTranslationInput = it },
                                label = { Text("Terjemahan Zikir", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            OutlinedTextField(
                                value = zikirInstructionInput,
                                onValueChange = { zikirInstructionInput = it },
                                label = { Text("Panduan / Cara Mengamalkan", color = TextSoftSage) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = TextMintWhite,
                                    unfocusedTextColor = TextMintWhite,
                                    focusedBorderColor = DivineGold,
                                    unfocusedBorderColor = SoftGold.copy(alpha = 0.4f),
                                    focusedLabelColor = DivineGold
                                ),
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )
                        }
                        
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { showAddEditDialog = false },
                                modifier = Modifier.weight(1f),
                                border = BorderStroke(1.dp, SoftGold),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = SoftGold)
                            ) {
                                Text("Batal")
                            }
                            
                            Button(
                                onClick = {
                                    if (titleInput.isNotBlank()) {
                                        val newItem = MaterialItem(
                                            id = idInput,
                                            title = titleInput,
                                            category = categoryInput,
                                            description = descriptionInput,
                                            iconType = iconTypeInput,
                                            syariat = syariatInput,
                                            tarekat = tarekatInput,
                                            hakikat = hakikatInput,
                                            makrifat = makrifatInput,
                                            relatedDhikrName = if (zikirNameInput.isBlank()) null else zikirNameInput,
                                            dhikrArabic = if (zikirArabicInput.isBlank()) null else zikirArabicInput,
                                            dhikrLatin = if (zikirLatinInput.isBlank()) null else zikirLatinInput,
                                            dhikrTranslation = if (zikirTranslationInput.isBlank()) null else zikirTranslationInput,
                                            dhikrInstruction = if (zikirInstructionInput.isBlank()) null else zikirInstructionInput
                                        )
                                        if (selectedItemToEdit == null) {
                                            viewModel.addMaterial(newItem)
                                        } else {
                                            viewModel.editMaterial(newItem)
                                        }
                                        showAddEditDialog = false
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = DivineGold)
                            ) {
                                Text("Simpan", color = DeepEmerald, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
    }
}
