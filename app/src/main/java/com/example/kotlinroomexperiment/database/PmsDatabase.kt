package com.example.kotlinroomexperiment.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.kotlinroomexperiment.database.dao.CertDao
import com.example.kotlinroomexperiment.database.models.InstalledCertEntity
import com.example.kotlinroomexperiment.database.models.PackageEntity

@Database(
    entities = [PackageEntity::class, InstalledCertEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PmsDatabase : RoomDatabase() {
    abstract fun certDao(): CertDao

    companion object {
        @Volatile
        private var INSTANCE: PmsDatabase? = null

        fun getInstance(context: Context): PmsDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    PmsDatabase::class.java,
                    "pms_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}