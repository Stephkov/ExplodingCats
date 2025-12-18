package com.example.hw1.logic

class CatMovement {
    private val numLanes: Int = 3
    private var startLane: Int = 1
    var currentLane: Int = startLane
        private set


    fun moveLeft() {
        if (currentLane > 0) currentLane--
    }

    fun moveRight() {
        if (currentLane < numLanes - 1) currentLane++
    }

}