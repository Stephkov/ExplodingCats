package com.example.hw1.logic


class GameManager(private val lifeCount: Int = 3) {

    var distance = 0
        private set

    var score = 0
        private set
    var wasHit: Int = 0
        private set


    val isGameOver: Boolean
        get() = wasHit == lifeCount



    fun ateFish(){
        score+=100

    }

    fun activePointGain(){
        score+=10
        distance+=1
    }

    fun ranInto() {
        if (!isGameOver) wasHit++
    }


}