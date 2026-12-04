package com.example.data.repository

import com.example.data.local.QuoteRequestDao
import com.example.data.local.QuoteRequestEntity
import com.example.data.local.ShopContactInfo
import com.example.data.local.ShopContactPreferences
import com.example.data.model.PortfolioProject
import com.example.data.model.ShopCatalog
import kotlinx.coroutines.flow.Flow

class SignMasterRepository(
    private val quoteRequestDao: QuoteRequestDao,
    private val contactPreferences: ShopContactPreferences
) {
    val portfolioProjects: List<PortfolioProject> = ShopCatalog.portfolioItems

    val savedQuoteRequests: Flow<List<QuoteRequestEntity>> = quoteRequestDao.getAllRequests()

    fun getShopContactInfo(): ShopContactInfo = contactPreferences.loadContactInfo()

    fun updateShopNumber(rawPhone: String): ShopContactInfo =
        contactPreferences.updateShopNumber(rawPhone)

    suspend fun saveQuoteRequest(request: QuoteRequestEntity): Long =
        quoteRequestDao.insertRequest(request)

    suspend fun markSentViaWhatsApp(id: Int) =
        quoteRequestDao.markSentViaWhatsApp(id)

    suspend fun deleteQuoteRequest(id: Int) =
        quoteRequestDao.deleteRequestById(id)
}
