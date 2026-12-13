package com.ray.veader.data.local.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.ray.veader.data.local.database.entities.CatalogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {

    @Query("SELECT * FROM catalogs ORDER BY name ASC")
    fun getAllCatalogs(): Flow<List<CatalogEntity>>

    @Query("SELECT * FROM catalogs WHERE id = :catalogId")
    suspend fun getCatalogById(catalogId: String): CatalogEntity?

    @Query("SELECT * FROM catalogs WHERE isUserDefined = 1")
    fun getUserDefinedCatalogs(): Flow<List<CatalogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCatalog(catalog: CatalogEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCatalogs(catalogs: List<CatalogEntity>)

    @Update
    suspend fun updateCatalog(catalog: CatalogEntity)

    @Delete
    suspend fun deleteCatalog(catalog: CatalogEntity)

    @Query("DELETE FROM catalogs WHERE id = :catalogId")
    suspend fun deleteCatalogById(catalogId: String)

    @Query("SELECT COUNT(*) FROM catalogs")
    suspend fun getCatalogCount(): Int
}
