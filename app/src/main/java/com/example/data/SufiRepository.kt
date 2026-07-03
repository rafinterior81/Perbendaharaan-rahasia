package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SufiRepository(private val sufiDao: SufiDao) {

    // --- Favorites ---
    val allFavorites: Flow<List<FavoriteEntity>> = sufiDao.getAllFavorites()

    fun isFavorite(id: String): Flow<Boolean> = sufiDao.isFavorite(id)

    suspend fun toggleFavorite(id: String) {
        val currentlyFav = sufiDao.isFavorite(id).first()
        if (currentlyFav) {
            sufiDao.deleteFavoriteById(id)
        } else {
            sufiDao.insertFavorite(FavoriteEntity(id))
        }
    }


    // --- Dhikr Sessions ---
    val allDhikrSessions: Flow<List<DhikrSessionEntity>> = sufiDao.getAllDhikrSessions()

    suspend fun insertDhikrSession(dhikrId: String, count: Int, target: Int) {
        if (count > 0) {
            sufiDao.insertDhikrSession(
                DhikrSessionEntity(
                    dhikrId = dhikrId,
                    count = count,
                    target = target
                )
            )
        }
    }

    suspend fun clearDhikrHistory() {
        sufiDao.clearAllDhikrSessions()
    }


    // --- Material Queries ---
    fun getAllMaterials(): List<MaterialItem> {
        return SufiData.materials
    }

    fun getMaterialById(id: String): MaterialItem? {
        return SufiData.materials.find { it.id == id }
    }

    fun getMaterialsByCategory(category: String): List<MaterialItem> {
        return if (category == "Semua") {
            SufiData.materials
        } else {
            SufiData.materials.filter { it.category == category }
        }
    }


    // --- Search & Dictionary ---
    fun searchDictionaryTerms(query: String): List<DictionaryTerm> {
        if (query.isBlank()) return SufiData.dictionary
        return SufiData.dictionary.filter {
            it.term.contains(query, ignoreCase = true) ||
            it.definition.contains(query, ignoreCase = true) ||
            it.briefEx.contains(query, ignoreCase = true)
        }
    }

    fun searchMaterials(query: String): List<MaterialItem> {
        if (query.isBlank()) return SufiData.materials
        return SufiData.materials.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true) ||
            it.syariat.contains(query, ignoreCase = true) ||
            it.tarekat.contains(query, ignoreCase = true) ||
            it.hakikat.contains(query, ignoreCase = true) ||
            it.makrifat.contains(query, ignoreCase = true)
        }
    }
}
