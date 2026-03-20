package com.example.kotlinroomexperiment.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "installed_certs")
data class InstalledCertEntity(
    @PrimaryKey val fileName: String,
    val packageName: String,
    val certFileType: String,
)
