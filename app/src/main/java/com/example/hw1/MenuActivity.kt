package com.example.hw1

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.utilities.Constants
import com.google.android.material.button.MaterialButton
import com.google.android.material.textview.MaterialTextView

class MenuActivity : AppCompatActivity() {

    private lateinit var menu_LBL_menu: MaterialTextView

    private lateinit var menu_BTN_fast: MaterialButton

    private lateinit var menu_BTN_slow: MaterialButton

    private lateinit var menu_BTN_sensor: MaterialButton

    private lateinit var menu_BTN_topTen: MaterialButton




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViews()
        initViews()

    }

    private fun initViews() {
        menu_BTN_sensor.setOnClickListener { view: View ->
            startGame(
                Constants.GameLogic.SLOW,
                Constants.ControlMode.SENSOR
            )
        }
        menu_BTN_fast.setOnClickListener { view: View ->
            startGame(
                Constants.GameLogic.FAST,
                Constants.ControlMode.BUTTONS
            )
        }
        menu_BTN_slow.setOnClickListener { view: View ->
            startGame(
                Constants.GameLogic.SLOW,
                Constants.ControlMode.BUTTONS
            )
        }
        menu_BTN_topTen.setOnClickListener { view: View ->
            val intent = Intent(this, LeaderboardActivity::class.java)
            startActivity(intent)


        }
    }

    private fun findViews() {
        menu_LBL_menu = findViewById(R.id.main_LBL_menu)
        menu_BTN_fast = findViewById(R.id.menu_BTN_button_fast)
        menu_BTN_slow = findViewById(R.id.menu_BTN_button_slow)
        menu_BTN_sensor = findViewById(R.id.menu_BTN_sensor)
        menu_BTN_topTen = findViewById(R.id.menu_BTN_topTen)
    }


    private fun startGame(speed: Long, controls: String) {
        val intent = Intent(this, MainActivity::class.java)
        var bundle = Bundle()
        bundle.putString(Constants.IntentKeys.EXTRA_CONTROL_MODE,controls)
        bundle.putLong(Constants.IntentKeys.EXTRA_TICK_MS,speed)
        intent.putExtras(bundle)
        startActivity(intent)
        finish()



    }

}
