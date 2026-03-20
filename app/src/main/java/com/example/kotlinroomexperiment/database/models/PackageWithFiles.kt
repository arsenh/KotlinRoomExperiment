package com.example.kotlinroomexperiment.database.models

import androidx.room.Embedded
import androidx.room.Relation

data class PackageWithInstalledCertFiles(
    @Embedded val packageEntity: PackageEntity,
    @Relation(
        parentColumn = "packageName",
        entityColumn = "packageName"
    )
    val files: List<InstalledCertEntity>
)
