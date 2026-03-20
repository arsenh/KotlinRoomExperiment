package com.example.kotlinroomexperiment

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.kotlinroomexperiment.database.PmsDatabase
import com.example.kotlinroomexperiment.database.dao.CertDao
import com.example.kotlinroomexperiment.database.models.InstalledCertEntity

class MainActivity : AppCompatActivity() {

    val tag = "KotlinRoomTest"

    private lateinit var db: PmsDatabase
    private lateinit var dao: CertDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "This is my log !")

        db = Room.databaseBuilder(
        context = applicationContext,
        PmsDatabase::class.java,
        "cert_database"
        ).allowMainThreadQueries()
            .build()

        dao = db.certDao()

        testPmsDatabase()
    }


    fun testPmsDatabase() {
        val cert = InstalledCertEntity(
            "cert1.crt",
            "com.google.android",
            "CA"
        )
        dao.insertCert(cert)
    }

}