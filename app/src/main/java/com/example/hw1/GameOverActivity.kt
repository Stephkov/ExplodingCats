package com.example.hw1

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log

import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.model.ScoreRecord
import com.example.hw1.utilities.Constants
import com.example.hw1.utilities.ScoreStorage
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView

class GameOverActivity : AppCompatActivity() {

    private lateinit var gameOver_LBL_score: MaterialTextView
    private lateinit var gameOver_LBL_distance: MaterialTextView
    private lateinit var name_ET_text: TextInputEditText
    private lateinit var gameOver_BTN_save: MaterialButton
    private lateinit var gameOver_BTN_menu: MaterialButton

    private lateinit var locationClient: FusedLocationProviderClient

    private var lastLat: Double? = null

    private var lastLon: Double? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_gameover)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.gameOver)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        locationClient = LocationServices.getFusedLocationProviderClient(this)
        requestLocation()

        findViews()

        initViews()
    }

    private fun requestLocation() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                101
            )
            return
        }

        locationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                lastLat = location.latitude
                lastLon = location.longitude
            }
        }
    }

    private fun initViews() {

        val score = intent.getIntExtra(Constants.IntentKeys.EXTRA_SCORE, 0)
        val distance = intent.getIntExtra(Constants.IntentKeys.EXTRA_DISTANCE, 0)
        gameOver_LBL_score.text = buildString {
            append("Score: ")
            append(score)
        }
        gameOver_LBL_distance.text = buildString {
            append("Distance: ")
            append(distance)
        }
        gameOver_BTN_menu.setOnClickListener { view: View ->
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish()
        }
        gameOver_BTN_save.setOnClickListener {
            val name = name_ET_text.text.toString()

            fetchCurrentLocation { lat, lon ->

                val builder = ScoreRecord.Builder()
                    .name(name)
                    .score(score)
                    .distance(distance)

                if (lat != null && lon != null) {
                    builder.location(lat, lon)
                }



                ScoreStorage.addScore(builder.build())

                startActivity(Intent(this, LeaderboardActivity::class.java))
                finish()
            }

        }


    }

    private fun findViews() {
        gameOver_LBL_score = findViewById(R.id.gameOver_LBL_score)
        gameOver_LBL_distance = findViewById(R.id.gameOver_LBL_distance)
        name_ET_text = findViewById(R.id.name_ET_text)
        gameOver_BTN_save = findViewById(R.id.gameOver_BTN_save)
        gameOver_BTN_menu = findViewById(R.id.gameOver_BTN_menu)

    }

    private fun fetchCurrentLocation(onResult: (Double?, Double?) -> Unit) {
        if (
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            onResult(null, null)
            return
        }

        locationClient.getCurrentLocation(
            com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
            null
        ).addOnSuccessListener { location ->
            if (location != null) {
                onResult(location.latitude, location.longitude)
            } else {
                onResult(null, null)
            }
        }.addOnFailureListener {
            onResult(null, null)
        }
    }


}