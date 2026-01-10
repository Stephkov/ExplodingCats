package com.example.hw1

import android.content.Intent
import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.adapters.ScoreAdapter
import com.example.hw1.databinding.ActivityLeaderboardBinding
import com.example.hw1.interfaces.Callback_HighScoreClicked
import com.example.hw1.ui.HighScoreFragment
import com.example.hw1.ui.MapFragment
import com.example.hw1.utilities.ScoreStorage


class LeaderboardActivity : AppCompatActivity() {


    private lateinit var leaderboard_FRAME_list: FrameLayout

    private lateinit var leaderboard_FRAME_map: FrameLayout

    private lateinit var mapFragment: MapFragment
    private lateinit var highScoreFragment: HighScoreFragment


    private lateinit var binding: ActivityLeaderboardBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLeaderboardBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.leaderboard)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.leaderboardBTNMenu.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
            finish()
        }


        findViews()
        initViews()



    }







    private fun initViews() {
        mapFragment = MapFragment()
        supportFragmentManager
            .beginTransaction()
            .add(R.id.leaderboard_FRAME_map, mapFragment)
            .commit()

        highScoreFragment = HighScoreFragment()
        HighScoreFragment.highScoreItemClicked =
            object : Callback_HighScoreClicked {
                override fun highScoreItemClicked(lat: Double, lon: Double) {
                    mapFragment.zoom(lat, lon)
                }

            }

        supportFragmentManager
            .beginTransaction()
            .add(R.id.leaderboard_FRAME_list, highScoreFragment)
            .commit()

    }



    private fun findViews() {
        leaderboard_FRAME_list = findViewById(R.id.leaderboard_FRAME_list)
        leaderboard_FRAME_map = findViewById(R.id.leaderboard_FRAME_map)

    }


}