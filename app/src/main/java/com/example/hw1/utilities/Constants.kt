package com.example.hw1.utilities

class Constants {
    object GameLogic {
        const val FAST =250L

        const val SLOW = 500L
        const val MAX_ACTIVE_LANES = 4

    }
    object ControlMode {
        const val BUTTONS = "buttons"
        const val SENSOR = "sensor"
    }

    object IntentKeys {
        const val EXTRA_TICK_MS = "EXTRA_TICK_MS"
        const val EXTRA_CONTROL_MODE = "EXTRA_CONTROL_MODE"

        const val EXTRA_SCORE = "EXTRA_SCORE"

        const val EXTRA_DISTANCE= "EXTRA_DISTANCE"

    }




    object SP_KEYS {
        const val DATA_FILE = "data_file"
        const val SCORES_KEY = "scores_key"

    }
}



