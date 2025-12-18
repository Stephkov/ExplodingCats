package com.example.hw1

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.logic.BombMovement
import com.example.hw1.logic.CatMovement
import com.example.hw1.logic.GameManager
import com.example.hw1.utilities.Constants
import com.example.hw1.utilities.SignalManager
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton

class MainActivity : AppCompatActivity() {
    private lateinit var main_cat: Array<AppCompatImageView>
    private lateinit var main_FAB_right: ExtendedFloatingActionButton
    private lateinit var main_FAB_left: ExtendedFloatingActionButton
    private lateinit var main_bombs: Array<Array<AppCompatImageView>>
    private lateinit var main_IMG_hearts: Array<AppCompatImageView>
    private lateinit var gameManager: GameManager
    private lateinit var catMovement: CatMovement
    private lateinit var bombMovement: BombMovement
    private val handler: Handler = Handler(Looper.getMainLooper())

    private lateinit var signalManager: SignalManager


    val runnable: Runnable = object : Runnable {
        override fun run() {
            gameTimer()
            handler.postDelayed(this, Constants.GameLogic.TICK)

        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViews()
        bombMovement = BombMovement()
        catMovement = CatMovement()
        gameManager = GameManager()
        SignalManager.init(this)
        signalManager = SignalManager.getInstance()


        initViews()
        handler.post(runnable)

    }


    private fun initViews() {
        main_FAB_left.setOnClickListener { v: View -> moveCatLeft() }
        main_FAB_right.setOnClickListener { v: View -> moveCatRight() }

        for (lane in 0..2) {
            for (row in main_bombs[lane].indices) {
                main_bombs[lane][row].setImageResource(R.drawable.bomby)
                main_bombs[lane][row].visibility = View.INVISIBLE
            }
        }

        for (cell in main_cat) {
            cell.visibility = View.INVISIBLE
        }
        renderBottomRow()


    }

    private fun findViews() {
        main_cat = arrayOf(
            findViewById(R.id.cat_l),
            findViewById(R.id.cat_c),
            findViewById(R.id.cat_r)
        )

        main_FAB_right = findViewById(R.id.main_FAB_right)
        main_FAB_left = findViewById(R.id.main_FAB_left)
        main_IMG_hearts = arrayOf(
            findViewById(R.id.main_IMG_heart0),
            findViewById(R.id.main_IMG_heart1),
            findViewById(R.id.main_IMG_heart2)
        )
        main_bombs = arrayOf(
            // left lane
            arrayOf(
                findViewById(R.id.obstacle0_l),
                findViewById(R.id.obstacle1_l),
                findViewById(R.id.obstacle2_l),
                findViewById(R.id.obstacle3_l),
                findViewById(R.id.obstacle4_l)
            ),
            // center lane
            arrayOf(
                findViewById(R.id.obstacle0_c),
                findViewById(R.id.obstacle1_c),
                findViewById(R.id.obstacle2_c),
                findViewById(R.id.obstacle3_c),
                findViewById(R.id.obstacle4_c)
            ),
            // right lane
            arrayOf(
                findViewById(R.id.obstacle0_r),
                findViewById(R.id.obstacle1_r),
                findViewById(R.id.obstacle2_r),
                findViewById(R.id.obstacle3_r),
                findViewById(R.id.obstacle4_r)
            )
        )


    }

    private fun moveCatRight() {
        val old = catMovement.currentLane
        catMovement.moveRight()
        updateCatPosition(old)
    }


    private fun moveCatLeft() {
        val old = catMovement.currentLane
        catMovement.moveLeft()
        updateCatPosition(old)

    }


    private fun updateCatPosition(old: Int) {
        val new = catMovement.currentLane
        if (old == new) return

        val catRowStep = main_bombs[0].size
        val bombAtCatRow = bombMovement.isActive(new) && bombMovement.bomb[new] == catRowStep

        if (bombAtCatRow) {
            gameManager.ranInto()
            crashLane(new)
        }

        renderBottomRow()
    }


    private fun refreshUI() {
        if (gameManager.wasHit != 0 && gameManager.wasHit < 4) {
            main_IMG_hearts[main_IMG_hearts.size - gameManager.wasHit].visibility = View.INVISIBLE
        }

    }

    private fun hideLane(lane: Int) {
        for (i in main_bombs[lane].indices) {
            main_bombs[lane][i].visibility = View.INVISIBLE
        }
    }

    private fun crashLane(lane: Int) {
        signalManager.toast("Crash", SignalManager.ToastLength.SHORT)
        signalManager.vibrate()
        refreshUI()
        bombMovement.deactivateLane(lane)

    }

    private fun gameTimer() {
        bombMovement.fall()
        val lastBombRow = main_bombs[0].size - 1
        val catRowStep = main_bombs[0].size
        for (lane in main_bombs.indices) {
            hideLane(lane)
        }

        for (lane in main_bombs.indices) {
            if (bombMovement.isActive(lane)) {

                val s = bombMovement.bomb[lane]

                if (s in 0..lastBombRow) {
                    main_bombs[lane][s].visibility = View.VISIBLE
                }

                if (s == catRowStep) {
                    val hit = gameManager.checkHit(catMovement.currentLane, lane)
                    if (hit) {
                        crashLane(lane)
                    }
                }
            }
        }
        renderBottomRow()
    }

    private fun renderBottomRow() {
        val catLane = catMovement.currentLane
        val catRowStep = main_bombs[0].size

        for (lane in 0..2) {
            val bombAtCatRow = bombMovement.isActive(lane) && bombMovement.bomb[lane] == catRowStep
            when {
                lane == catLane -> {
                    main_cat[lane].setImageResource(R.drawable.cat)
                    main_cat[lane].visibility = View.VISIBLE
                }

                bombAtCatRow -> {
                    main_cat[lane].setImageResource(R.drawable.bomby)
                    main_cat[lane].visibility = View.VISIBLE
                }

                else -> {
                    main_cat[lane].visibility = View.INVISIBLE
                }
            }
        }
    }

}




