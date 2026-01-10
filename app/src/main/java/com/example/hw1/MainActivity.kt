package com.example.hw1

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.logic.ObstacleMovement
import com.example.hw1.logic.CatMovement
import com.example.hw1.logic.GameManager
import com.example.hw1.utilities.Constants
import com.example.hw1.utilities.SignalManager
import com.example.hw1.utilities.TiltDetector
import com.google.android.material.button.MaterialButton
import com.example.hw1.interfaces.TiltCallback
import com.example.hw1.utilities.SingleSoundPlayer


class MainActivity : AppCompatActivity() {
    private lateinit var main_cat: Array<AppCompatImageView>
    private lateinit var main_BTN_right: MaterialButton
    private lateinit var main_BTN_left: MaterialButton
    private lateinit var main_bombs: Array<Array<AppCompatImageView>>
    private lateinit var main_IMG_hearts: Array<AppCompatImageView>
    private lateinit var gameManager: GameManager
    private lateinit var catMovement: CatMovement

    private lateinit var obstacleMovement: ObstacleMovement
    private val handler: Handler = Handler(Looper.getMainLooper())
    private var timerOn: Boolean = false
    private lateinit var signalManager: SignalManager
    private var tickMs: Long = Constants.GameLogic.SLOW
    private var controlMode: String = Constants.ControlMode.BUTTONS

    private var gameEnded = false

    private var tiltDetector: TiltDetector? = null


    var distance = 0
        private set

    var score = 0
        private set


    val runnable: Runnable = object : Runnable {
        override fun run() {
            gameTimer()
            handler.postDelayed(this, tickMs)

        }
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "onResume")
        startGameLoop()
        if (controlMode == Constants.ControlMode.SENSOR) {
            tiltDetector?.start()
        }
    }

    private fun startGameLoop() {
        if (timerOn) return
        timerOn = true
        handler.post(runnable)
    }

    override fun onPause() {
        Log.d("LIFECYCLE", "onPause")
        super.onPause()
        stopGameLoop()
        if (controlMode == Constants.ControlMode.SENSOR) {
            tiltDetector?.stop()
        }

    }

    override fun onStop() {
        super.onStop()
        timerOn = false
        handler.removeCallbacksAndMessages(null)
        tiltDetector?.stop()
    }



    private fun stopGameLoop() {
        if (!timerOn) return
        timerOn = false
        handler.removeCallbacks(runnable)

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
        obstacleMovement = ObstacleMovement()
        catMovement = CatMovement()
        gameManager = GameManager()
        SignalManager.init(this)
        signalManager = SignalManager.getInstance()
        initViews()


    }

    private fun initTiltDetector() {
        tiltDetector = TiltDetector(
            this,
            object : TiltCallback {
                override fun tiltLeft() {
                    moveCatLeft()
                }

                override fun tiltRight() {
                    moveCatRight()
                }

            }
        )
    }


    private fun initViews() {
        if (controlMode == Constants.ControlMode.SENSOR) {
            main_BTN_left.visibility = View.INVISIBLE
            main_BTN_right.visibility = View.INVISIBLE
            initTiltDetector()
        } else {
            main_BTN_left.visibility = View.VISIBLE
            main_BTN_right.visibility = View.VISIBLE
            main_BTN_left.setOnClickListener { v: View -> moveCatLeft() }
            main_BTN_right.setOnClickListener { v: View -> moveCatRight() }
        }




        for (lane in 0..4) {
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
            findViewById(R.id.cat_0),
            findViewById(R.id.cat_1),
            findViewById(R.id.cat_2),
            findViewById(R.id.cat_3),
            findViewById(R.id.cat_4),

            )

        main_BTN_right = findViewById(R.id.main_BTN_right)
        main_BTN_left = findViewById(R.id.main_BTN_left)
        main_IMG_hearts = arrayOf(
            findViewById(R.id.main_IMG_heart0),
            findViewById(R.id.main_IMG_heart1),
            findViewById(R.id.main_IMG_heart2)
        )
        main_bombs = arrayOf(
            // 0 lane
            arrayOf(
                findViewById(R.id.obstacle0_0),
                findViewById(R.id.obstacle1_0),
                findViewById(R.id.obstacle2_0),
                findViewById(R.id.obstacle3_0),
                findViewById(R.id.obstacle4_0),
                findViewById(R.id.obstacle5_0),
                findViewById(R.id.obstacle6_0)

            ),
            // 1 lane
            arrayOf(
                findViewById(R.id.obstacle0_1),
                findViewById(R.id.obstacle1_1),
                findViewById(R.id.obstacle2_1),
                findViewById(R.id.obstacle3_1),
                findViewById(R.id.obstacle4_1),
                findViewById(R.id.obstacle5_1),
                findViewById(R.id.obstacle6_1)
            ),
            // 2 lane
            arrayOf(
                findViewById(R.id.obstacle0_2),
                findViewById(R.id.obstacle1_2),
                findViewById(R.id.obstacle2_2),
                findViewById(R.id.obstacle3_2),
                findViewById(R.id.obstacle4_2),
                findViewById(R.id.obstacle5_2),
                findViewById(R.id.obstacle6_2)
            ),
            // 3 lane
            arrayOf(
                findViewById(R.id.obstacle0_3),
                findViewById(R.id.obstacle1_3),
                findViewById(R.id.obstacle2_3),
                findViewById(R.id.obstacle3_3),
                findViewById(R.id.obstacle4_3),
                findViewById(R.id.obstacle5_3),
                findViewById(R.id.obstacle6_3)
            ),

            // 4 lane
            arrayOf(
                findViewById(R.id.obstacle0_4),
                findViewById(R.id.obstacle1_4),
                findViewById(R.id.obstacle2_4),
                findViewById(R.id.obstacle3_4),
                findViewById(R.id.obstacle4_4),
                findViewById(R.id.obstacle5_4),
                findViewById(R.id.obstacle6_4)
            ),

            )
        tickMs = intent.getLongExtra(Constants.IntentKeys.EXTRA_TICK_MS, Constants.GameLogic.SLOW)
        controlMode = intent.getStringExtra(Constants.IntentKeys.EXTRA_CONTROL_MODE)
            ?: Constants.ControlMode.BUTTONS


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
        val obstacleAtCatRow =
            obstacleMovement.isActive(new) && obstacleMovement.obstacle[new] == catRowStep

        if (obstacleAtCatRow) {
            when (obstacleMovement.obstacleType[new]) {
                ObstacleMovement.ObstacleType.BOMB -> {
                    gameManager.ranInto()
                    crashLane(new)
                }

                ObstacleMovement.ObstacleType.FISH -> {
                    gameManager.ateFish()
                    SingleSoundPlayer(this).playSound(R.raw.meow)
                    obstacleMovement.deactivateLane(new)
                }

                else -> {}
            }
        }

        renderBottomRow()
    }


    private fun refreshUI() {
        if (gameManager.wasHit != 0) {
            main_IMG_hearts[main_IMG_hearts.size - gameManager.wasHit].visibility = View.INVISIBLE
        }
        if (gameManager.isGameOver)
            gameOver()

    }

    private fun gameOver() {
        if (gameEnded) return
        gameEnded = true


        timerOn = false
        handler.removeCallbacksAndMessages(null)

        if (controlMode == Constants.ControlMode.SENSOR) {
            tiltDetector?.stop()
        }

        val intent = Intent(this, GameOverActivity::class.java).apply {
            putExtra(Constants.IntentKeys.EXTRA_SCORE, gameManager.score)
            putExtra(Constants.IntentKeys.EXTRA_DISTANCE, gameManager.distance)
        }
        startActivity(intent)
        finish()
    }


    private fun hideLane(lane: Int) {
        for (i in main_bombs[lane].indices) {
            main_bombs[lane][i].visibility = View.INVISIBLE
        }
    }

    private fun crashLane(lane: Int) {
        signalManager.toast("Crash", SignalManager.ToastLength.SHORT)
        signalManager.vibrate()
        val ssp = SingleSoundPlayer(this)
        ssp.playSound(R.raw.boom)
        obstacleMovement.deactivateLane(lane)
        refreshUI()

    }

    private fun gameTimer() {
        obstacleMovement.fall()
        gameManager.activePointGain()
        val lastBombRow = main_bombs[0].size - 1
        val catRowStep = main_bombs[0].size
        for (lane in main_bombs.indices) {
            hideLane(lane)
        }

        for (lane in main_bombs.indices) {
            if (obstacleMovement.isActive(lane)) {

                val s = obstacleMovement.obstacle[lane]
                val type = obstacleMovement.obstacleType[lane]

                if (s in 0..lastBombRow) {
                    val resId = when (type) {
                        ObstacleMovement.ObstacleType.BOMB -> R.drawable.bomby
                        ObstacleMovement.ObstacleType.FISH -> R.drawable.fish
                        else -> R.drawable.bomby
                    }
                    main_bombs[lane][s].setImageResource(resId)
                    main_bombs[lane][s].visibility = View.VISIBLE
                }

                if (s == catRowStep && catMovement.currentLane == lane) {
                    when (type) {
                        ObstacleMovement.ObstacleType.BOMB -> {
                            gameManager.ranInto()
                            crashLane(lane)
                        }

                        ObstacleMovement.ObstacleType.FISH -> {
                            gameManager.ateFish()
                            val ssp = SingleSoundPlayer(this)
                            ssp.playSound(R.raw.meow)
                            obstacleMovement.deactivateLane(lane)
                        }

                        else -> {}
                    }
                }
            }
        }
        renderBottomRow()
    }


    private fun renderBottomRow() {
        val catLane = catMovement.currentLane
        val catRowStep = main_bombs[0].size

        for (lane in 0..4) {
            val obsAtCatRow =
                obstacleMovement.isActive(lane) && obstacleMovement.obstacle[lane] == catRowStep
            when {
                lane == catLane -> {
                    main_cat[lane].setImageResource(R.drawable.cat)
                    main_cat[lane].visibility = View.VISIBLE
                }

                obsAtCatRow -> {
                    val type = obstacleMovement.obstacleType[lane]
                    val resId = when (type) {
                        ObstacleMovement.ObstacleType.BOMB -> R.drawable.bomby
                        ObstacleMovement.ObstacleType.FISH -> R.drawable.fish
                        else -> R.drawable.bomby
                    }
                    main_cat[lane].setImageResource(resId)
                    main_cat[lane].visibility = View.VISIBLE
                }

                else -> {
                    main_cat[lane].visibility = View.INVISIBLE
                }
            }
        }
    }

}