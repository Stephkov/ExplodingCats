package com.example.hw1.utilities


import com.example.hw1.model.ScoreBoard
import com.example.hw1.model.ScoreRecord
import com.google.gson.Gson

object ScoreStorage {



    fun loadScoreboard(): ScoreBoard {
        val json = SharedPreferencesManagerV3
            .getInstance()
            .getString(Constants.SP_KEYS.SCORES_KEY, "")

        if (json.isBlank()) {
            return ScoreBoard(emptyList())
        }

        return Gson().fromJson(json, ScoreBoard::class.java)
    }

    fun saveScoreboard(scoreboard: ScoreBoard) {
        val json = Gson().toJson(scoreboard)
        SharedPreferencesManagerV3
            .getInstance()
            .putString(Constants.SP_KEYS.SCORES_KEY, json)
    }

    fun loadScores(): List<ScoreRecord> = loadScoreboard().scores

    fun addScore(record: ScoreRecord) {
        val current = loadScoreboard()

        val updated = (current.scores + record)
            .sortedWith(
                compareByDescending<ScoreRecord> { it.score }
                    .thenByDescending { it.distance }
                    .thenByDescending { it.createdAt }
            )
            .take(10)


        saveScoreboard(ScoreBoard(updated))
    }
}

