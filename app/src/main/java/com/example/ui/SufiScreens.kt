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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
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
 * Hero Banner with a crescent moon, starry sky, and soft golden mosque dome silhouette.
 */
@Composable
fun MysticalHeroBanner(
    modifier: Modifier = Modifier,
    quote: String = "Kenalilah Dirimu, Maka Engkau Akan Mengenal Tuhanmu",
    author: String = "— Hikmah Para Wali"
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, SoftGold.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
    ) {
        // Background Image
        Image(
            painter = painterResource(id = com.example.R.drawable.img_mystical_hero_banner),
            contentDescription = "Mystical Mosque",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        
        // Gradient dark overlay for text readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.2f),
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
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = MysticalJade,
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
    onOpenMaterial: (String) -> Unit
) {
    var showPetaIlmu by remember { mutableStateOf(false) }
    var showKutipan by remember { mutableStateOf(false) }
    var showIlmuHuruf by remember { mutableStateOf(false) }
    
    val materials = remember { SufiData.materials.take(3) }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepEmerald, MysticalJade, DeepEmerald)
                )
            )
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

        // Hero Quote Banner
        item {
            MysticalHeroBanner()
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
                    GridItem("Favorit", Icons.Default.Favorite, onNavigateToFavorites),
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
                    Divider(color = SoftGold.copy(alpha = 0.2f))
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
        Divider(color = SoftGold.copy(alpha = 0.2f))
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
                                imageVector = Icons.Default.ArrowForward,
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
                            Divider(color = SoftGold.copy(alpha = 0.2f))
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
                    imageVector = Icons.Default.MenuBook,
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
    val favoritedMaterials by viewModel.favoritedMaterials.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepEmerald)
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Materi Favorit",
            color = DivineGold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
        )

        if (favoritedMaterials.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = "No Favorites",
                        tint = TextSoftSage,
                        modifier = Modifier.size(55.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Belum ada materi favorit.",
                        color = TextSoftSage,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Engkau dapat menandai materi dengan menekan tombol hati di halaman rincian.",
                        color = TextSoftSage.copy(alpha = 0.7f),
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp)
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
                items(favoritedMaterials) { item ->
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
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(45.dp)
                                    .clip(CircleShape)
                                    .background(DeepEmerald)
                                    .padding(6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                MaterialIconRenderer(type = item.iconType, size = 24.dp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.title, color = TextMintWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                Text(text = item.category, color = DivineGold, fontSize = 10.sp)
                            }
                            Icon(Icons.Default.ArrowForward, contentDescription = "Detail", tint = SoftGold)
                        }
                    }
                }
            }
        }
    }
}
