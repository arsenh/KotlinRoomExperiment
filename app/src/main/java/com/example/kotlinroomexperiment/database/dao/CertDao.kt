package com.example.kotlinroomexperiment.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.kotlinroomexperiment.database.models.InstalledCertEntity

@Dao
interface CertDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertCert(cert: InstalledCertEntity)  // no suspend ✅

    @Query("SELECT * FROM installed_certs WHERE packageName = :packageName")
    fun getCertsForPackage(packageName: String): List<InstalledCertEntity>  // no suspend ✅

    @Query("DELETE FROM installed_certs WHERE fileName = :fileName")
    fun deleteCert(fileName: String)  // no suspend ✅

    @Query("DELETE FROM installed_certs WHERE packageName = :packageName")
    fun deleteAllForPackage(packageName: String)  // no suspend ✅
}