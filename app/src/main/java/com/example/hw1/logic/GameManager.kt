package com.example.hw1.logic


class GameManager(private val lifeCount: Int = 3) {


    var wasHit: Int = 0
        private set


    val isGameOver: Boolean
        get() = wasHit == lifeCount


    fun checkHit(catLane: Int, bombLane: Int): Boolean {
        if (catLane==bombLane) {
            wasHit++
            return true
        }
        return false
    }

    fun ranInto(){
        wasHit++
    }


}