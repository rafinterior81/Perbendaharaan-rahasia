package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SufiViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SufiRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = SufiRepository(database.sufiDao())
    }

    // --- Library / Material State ---
    private val _selectedCategory = MutableStateFlow("Semua")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val filteredMaterials: StateFlow<List<MaterialItem>> = _selectedCategory
        .map { category -> repository.getMaterialsByCategory(category) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }


    // --- Favorites State ---
    val favoriteIds: StateFlow<Set<String>> = repository.allFavorites
        .map { list -> list.map { it.id }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val favoritedMaterials: StateFlow<List<MaterialItem>> = favoriteIds
        .map { favSet -> repository.getAllMaterials().filter { it.id in favSet } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun isMaterialFavorite(id: String): Flow<Boolean> = repository.isFavorite(id)

    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            repository.toggleFavorite(id)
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

    val searchMateriResults: StateFlow<List<MaterialItem>> = _searchQuery
        .map { query -> repository.searchMaterials(query) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun getMaterialById(id: String): MaterialItem? {
        return repository.getMaterialById(id)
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
