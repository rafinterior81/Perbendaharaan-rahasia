package com.example.ui

import android.app.Application
import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.ui.theme.SufiThemeColors
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SufiViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SufiRepository
    private val prefs = application.getSharedPreferences("sufi_settings", Context.MODE_PRIVATE)

    // --- Hero Banner and Theme States declared first to be safely used in init/functions ---
    private val _heroQuote = MutableStateFlow(prefs.getString("hero_quote", "Kenalilah Dirimu, Maka Engkau Akan Mengenal Tuhanmu") ?: "Kenalilah Dirimu, Maka Engkau Akan Mengenal Tuhanmu")
    val heroQuote: StateFlow<String> = _heroQuote.asStateFlow()

    private val _heroAuthor = MutableStateFlow(prefs.getString("hero_author", "— Hikmah Para Wali") ?: "— Hikmah Para Wali")
    val heroAuthor: StateFlow<String> = _heroAuthor.asStateFlow()

    private val _heroBackgroundType = MutableStateFlow(prefs.getInt("hero_bg_type", 0))
    val heroBackgroundType: StateFlow<Int> = _heroBackgroundType.asStateFlow()

    private val _heroBackgroundImageUri = MutableStateFlow<String?>(prefs.getString("hero_bg_uri", null))
    val heroBackgroundImageUri: StateFlow<String?> = _heroBackgroundImageUri.asStateFlow()

    private val _selectedThemeIndex = MutableStateFlow(prefs.getInt("selected_theme_index", 0))
    val selectedThemeIndex: StateFlow<Int> = _selectedThemeIndex.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = SufiRepository(database.sufiDao())

        applyThemeColors(_selectedThemeIndex.value)
    }

    // --- Library / Material State ---
    private val _allMaterials = MutableStateFlow<List<MaterialItem>>(SufiData.materials)
    val allMaterials: StateFlow<List<MaterialItem>> = _allMaterials.asStateFlow()

    private val _selectedCategory = MutableStateFlow("Semua")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val filteredMaterials: StateFlow<List<MaterialItem>> = combine(_selectedCategory, _allMaterials) { category, list ->
        if (category == "Semua") list else list.filter { it.category == category }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun addMaterial(item: MaterialItem) {
        _allMaterials.value = _allMaterials.value + item
    }

    fun editMaterial(updatedItem: MaterialItem) {
        _allMaterials.value = _allMaterials.value.map {
            if (it.id == updatedItem.id) updatedItem else it
        }
    }

    fun deleteMaterial(id: String) {
        _allMaterials.value = _allMaterials.value.filter { it.id != id }
    }


    // --- Favorites State ---
    val favoriteIds: StateFlow<Set<String>> = repository.allFavorites
        .map { list -> list.map { it.id }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val favoritedMaterials: StateFlow<List<MaterialItem>> = combine(favoriteIds, _allMaterials) { favSet, list ->
        list.filter { it.id in favSet }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun isMaterialFavorite(id: String): Flow<Boolean> = repository.isFavorite(id)

    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            repository.toggleFavorite(id)
        }
    }


    // --- Hero Banner Configuration State ---

    fun copyImageToInternalStorage(uriString: String): String? {
        if (uriString.startsWith("http://", ignoreCase = true) || uriString.startsWith("https://", ignoreCase = true)) {
            return null
        }
        try {
            val uri = android.net.Uri.parse(uriString)
            val context = getApplication<Application>()
            val inputStream = context.contentResolver.openInputStream(uri) ?: return null
            val outputFile = java.io.File(context.filesDir, "custom_hero_banner.jpg")
            val outputStream = java.io.FileOutputStream(outputFile)
            inputStream.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            return outputFile.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun updateHeroBanner(quote: String, author: String, bgType: Int) {
        _heroQuote.value = quote
        _heroAuthor.value = author
        _heroBackgroundType.value = bgType
        prefs.edit()
            .putString("hero_quote", quote)
            .putString("hero_author", author)
            .putInt("hero_bg_type", bgType)
            .apply()
    }

    fun updateHeroBannerImage(uri: String?) {
        if (uri == null) {
            _heroBackgroundImageUri.value = null
            prefs.edit().putString("hero_bg_uri", null).apply()
        } else {
            val localPath = copyImageToInternalStorage(uri)
            val finalUriString = if (localPath != null) localPath else uri
            _heroBackgroundImageUri.value = finalUriString
            prefs.edit().putString("hero_bg_uri", finalUriString).apply()
            _heroBackgroundType.value = 5
            prefs.edit().putInt("hero_bg_type", 5).apply()
        }
    }

    fun selectTheme(index: Int) {
        _selectedThemeIndex.value = index
        prefs.edit().putInt("selected_theme_index", index).apply()
        applyThemeColors(index)
    }

    private fun applyThemeColors(index: Int) {
        when (index) {
            0 -> { // Sacred Emerald (Green)
                SufiThemeColors.DivineGold = Color(0xFFE5C158)
                SufiThemeColors.MetallicGold = Color(0xFFD4AF37)
                SufiThemeColors.SoftGold = Color(0xFFCBB26A)
                SufiThemeColors.DeepEmerald = Color(0xFF041A12)
                SufiThemeColors.MysticalJade = Color(0xFF0A3326)
                SufiThemeColors.BrightJade = Color(0xFF144D3D)
                SufiThemeColors.GlowingGreen = Color(0xFF1BE19F)
                SufiThemeColors.TextMintWhite = Color(0xFFE2F1E5)
                SufiThemeColors.TextSoftSage = Color(0xFF9FBFA8)
                SufiThemeColors.TextDarkGreen = Color(0xFF03140E)
                SufiThemeColors.RedAccent = Color(0xFFE05252)
            }
            1 -> { // Celestial Sapphire (Blue)
                SufiThemeColors.DivineGold = Color(0xFF81D4FA)
                SufiThemeColors.MetallicGold = Color(0xFF4FC3F7)
                SufiThemeColors.SoftGold = Color(0xFFB0BEC5)
                SufiThemeColors.DeepEmerald = Color(0xFF0D1B2A)
                SufiThemeColors.MysticalJade = Color(0xFF1B263B)
                SufiThemeColors.BrightJade = Color(0xFF415A77)
                SufiThemeColors.GlowingGreen = Color(0xFF00E5FF)
                SufiThemeColors.TextMintWhite = Color(0xFFE0F7FA)
                SufiThemeColors.TextSoftSage = Color(0xFF90A4AE)
                SufiThemeColors.TextDarkGreen = Color(0xFF0B132B)
                SufiThemeColors.RedAccent = Color(0xFFFF8A80)
            }
            2 -> { // Cosmic Amethyst (Purple)
                SufiThemeColors.DivineGold = Color(0xFFFFB74D) // Keep gold highlights
                SufiThemeColors.MetallicGold = Color(0xFFBA68C8)
                SufiThemeColors.SoftGold = Color(0xFFCE93D8)
                SufiThemeColors.DeepEmerald = Color(0xFF12001F)
                SufiThemeColors.MysticalJade = Color(0xFF210035)
                SufiThemeColors.BrightJade = Color(0xFF4A148C)
                SufiThemeColors.GlowingGreen = Color(0xFFEA80FC)
                SufiThemeColors.TextMintWhite = Color(0xFFF3E5F5)
                SufiThemeColors.TextSoftSage = Color(0xFFD1C4E9)
                SufiThemeColors.TextDarkGreen = Color(0xFF0D0015)
                SufiThemeColors.RedAccent = Color(0xFFFF5252)
            }
            3 -> { // Golden Twilight (Amber)
                SufiThemeColors.DivineGold = Color(0xFFFFD54F)
                SufiThemeColors.MetallicGold = Color(0xFFFFB300)
                SufiThemeColors.SoftGold = Color(0xFFFFCC80)
                SufiThemeColors.DeepEmerald = Color(0xFF261200)
                SufiThemeColors.MysticalJade = Color(0xFF3E1F00)
                SufiThemeColors.BrightJade = Color(0xFF5D2E00)
                SufiThemeColors.GlowingGreen = Color(0xFFFFA726)
                SufiThemeColors.TextMintWhite = Color(0xFFFFF3E0)
                SufiThemeColors.TextSoftSage = Color(0xFFFFCC80)
                SufiThemeColors.TextDarkGreen = Color(0xFF1B0B00)
                SufiThemeColors.RedAccent = Color(0xFFFF5252)
            }
            4 -> { // Royal Al-Noor (Terang & Gelap Mewah Modern - Champagne Ivory Background with Velvet Slate Cards)
                SufiThemeColors.DivineGold = Color(0xFF996515) // Deep Rich Burnished Gold
                SufiThemeColors.MetallicGold = Color(0xFFD4AF37) // Metallic Gold Accent
                SufiThemeColors.SoftGold = Color(0xFF8C7853) // Muted Bronze Gold
                SufiThemeColors.DeepEmerald = Color(0xFFF9F7F2) // Premium Warm Champagne Cream Luminous Background
                SufiThemeColors.MysticalJade = Color(0xFF14171A) // Elegant Dark Slate Charcoal Card Container
                SufiThemeColors.BrightJade = Color(0xFF23272E) // Dark Obsidian Slate for solid secondary buttons
                SufiThemeColors.GlowingGreen = Color(0xFFE5C158) // Luminous Gold Highlights
                SufiThemeColors.TextMintWhite = Color(0xFFFAF8F5) // White/Ivory text inside dark cards
                SufiThemeColors.TextSoftSage = Color(0xFF9EA3B0) // Soft gray subtitle text inside cards
                SufiThemeColors.TextDarkGreen = Color(0xFF1A1C1E) // Elegant Charcoal Dark text for light surfaces
                SufiThemeColors.RedAccent = Color(0xFFE05252)
            }
            5 -> { // Velvet Midnight & Gold (Modern Dark Luxury - Deep Obsidian with Radiant Golden Outlines)
                SufiThemeColors.DivineGold = Color(0xFFFFD700) // Radiant Royal Gold
                SufiThemeColors.MetallicGold = Color(0xFFE5A93B) // Saturated Warm Gold
                SufiThemeColors.SoftGold = Color(0xFFCBB26A) // Soft Golden Sage
                SufiThemeColors.DeepEmerald = Color(0xFF090A0C) // Pure Deepest Modern Black
                SufiThemeColors.MysticalJade = Color(0xFF15181C) // Modern Dark Slate Card Container
                SufiThemeColors.BrightJade = Color(0xFF262C35) // High-contrast Charcoal highlights
                SufiThemeColors.GlowingGreen = Color(0xFFFFB300) // Pure Amber/Gold
                SufiThemeColors.TextMintWhite = Color(0xFFE9ECEF) // Crisp Off-white
                SufiThemeColors.TextSoftSage = Color(0xFF9EA5B4) // Steel Blue-Gray subtitle
                SufiThemeColors.TextDarkGreen = Color(0xFF090A0C) // Deep dark text for golden elements
                SufiThemeColors.RedAccent = Color(0xFFFF4D4D)
            }
            6 -> { // Sufi Emerald & Beige (Sufi Kemuliaan - Deep Emerald Velvet with Warm Sand Beige Cards & Gold Trims)
                SufiThemeColors.DivineGold = Color(0xFFC5A059) // Burnished Antique Gold
                SufiThemeColors.MetallicGold = Color(0xFFE5A93B) // Rich Gold
                SufiThemeColors.SoftGold = Color(0xFF9E8457) // Soft Olive Gold
                SufiThemeColors.DeepEmerald = Color(0xFF06231A) // Royal Dark Forest Emerald Velvet
                SufiThemeColors.MysticalJade = Color(0xFFF3EDE2) // Exquisite Sand Cream Beige Card
                SufiThemeColors.BrightJade = Color(0xFFE5DAC4) // Warm Soft Linen Beige Secondary Action
                SufiThemeColors.GlowingGreen = Color(0xFF0D5E49) // Deep Emerald accent
                SufiThemeColors.TextMintWhite = Color(0xFF14241E) // Elegant Charcoal/Deep Forest Text inside beige card
                SufiThemeColors.TextSoftSage = Color(0xFF63736D) // Charcoal Sage Subtitle
                SufiThemeColors.TextDarkGreen = Color(0xFF06231A) // Deep Emerald text
                SufiThemeColors.RedAccent = Color(0xFFCC3333)
            }
        }
    }


    // --- Tasbih / Dhikr State ---
    val dhikrTypes = listOf(
        DhikrType("nafas", "Zikir Nafas (Hu - Allah)", "هُو - اَللهُ", "Penyelarasan keluar masuk nafas", 100),
        DhikrType("alif", "Zikir Alif (La Ilaha Illa Ana)", "لَا اِلٰهَ اِلَّا اَنَا", "Ketegakan Zat di dalam batin", 33),
        DhikrType("ismu_dzat", "Zikir Ismu Dzat (Allah - Hu)", "اَللهُ - هُوَ", "Hujaman nama ke Lathifatul Qolbi", 99),
        DhikrType("bismillah", "Zikir Basmalah (Wirid 786x)", "بِسْمِ اللهِ الرَّحْمٰنِ الرَّحِيْمِ", "Kunci pembuka perbendaharaan Arasy", 786)
    )

    private val _selectedDhikrId = MutableStateFlow("nafas")
    val selectedDhikrId: StateFlow<String> = _selectedDhikrId.asStateFlow()

    val activeDhikrType: StateFlow<DhikrType> = _selectedDhikrId
        .map { id -> dhikrTypes.find { it.id == id } ?: dhikrTypes[0] }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), dhikrTypes[0])

    private val _tasbihCount = MutableStateFlow(0)
    val tasbihCount: StateFlow<Int> = _tasbihCount.asStateFlow()

    private val _tasbihTarget = MutableStateFlow(100)
    val tasbihTarget: StateFlow<Int> = _tasbihTarget.asStateFlow()

    // Sync target with selected type default on select
    fun selectDhikrType(id: String) {
        _selectedDhikrId.value = id
        val type = dhikrTypes.find { it.id == id }
        if (type != null) {
            _tasbihTarget.value = type.defaultTarget
            _tasbihCount.value = 0
        }
    }

    fun incrementCountBy(value: Int) {
        _tasbihCount.value = (_tasbihCount.value + value).coerceAtLeast(0)
    }

    fun setTarget(target: Int) {
        _tasbihTarget.value = target.coerceAtLeast(1)
    }

    fun resetCounter() {
        _tasbihCount.value = 0
    }

    fun saveCurrentDhikrSession() {
        val count = _tasbihCount.value
        val target = _tasbihTarget.value
        val id = _selectedDhikrId.value
        viewModelScope.launch {
            repository.insertDhikrSession(id, count, target)
            _tasbihCount.value = 0
        }
    }

    fun saveDhikrSessionDirect(id: String, count: Int, target: Int) {
        viewModelScope.launch {
            repository.insertDhikrSession(id, count, target)
        }
    }


    // --- Dhikr History & Stats ---
    val dhikrHistory: StateFlow<List<DhikrSessionEntity>> = repository.allDhikrSessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalDhikrCountToday: StateFlow<Int> = dhikrHistory
        .map { list ->
            // Filter sessions completed today (simple check for same day)
            val todayStart = getStartOfTodayMillis()
            list.filter { it.timestamp >= todayStart }.sumOf { it.count }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val completedSessionsCountToday: StateFlow<Int> = dhikrHistory
        .map { list ->
            val todayStart = getStartOfTodayMillis()
            list.count { it.timestamp >= todayStart && it.count >= it.target }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearDhikrHistory()
        }
    }


    // --- Kamus / Dictionary State ---
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<List<DictionaryTerm>> = _searchQuery
        .map { query -> repository.searchDictionaryTerms(query) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val searchMateriResults: StateFlow<List<MaterialItem>> = combine(_searchQuery, _allMaterials) { query, list ->
        if (query.isBlank()) list
        else list.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true) ||
            it.syariat.contains(query, ignoreCase = true) ||
            it.tarekat.contains(query, ignoreCase = true) ||
            it.hakikat.contains(query, ignoreCase = true) ||
            it.makrifat.contains(query, ignoreCase = true)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun getMaterialById(id: String): MaterialItem? {
        return _allMaterials.value.find { it.id == id }
    }


    // Helpers
    private fun getStartOfTodayMillis(): Long {
        val now = System.currentTimeMillis()
        // Simple day calculation (24 hours window)
        return now - (now % (24 * 60 * 60 * 1000))
    }
}

data class DhikrType(
    val id: String,
    val name: String,
    val arabic: String,
    val description: String,
    val defaultTarget: Int
)
