package com.example.kotlinroomexperiment.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "packages")
data class PackageEntity(
    @PrimaryKey val packageName: String
)