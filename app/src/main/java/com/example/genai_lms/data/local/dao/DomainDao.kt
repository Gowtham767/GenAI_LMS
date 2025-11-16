package com.example.genai_lms.data.local.dao

import androidx.room.*
import com.example.genai_lms.data.model.Domain

@Dao
interface DomainDao {
    @Query("SELECT * FROM domains")
    suspend fun getAllDomains(): List<Domain>

    @Query("SELECT * FROM domains WHERE id = :domainId")
    suspend fun getDomainById(domainId: String): Domain?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDomain(domain: Domain)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDomains(domains: List<Domain>)

    @Query("DELETE FROM domains")
    suspend fun deleteAllDomains()
}

