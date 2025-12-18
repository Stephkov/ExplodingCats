package com.example.hw1.logic

import com.example.hw1.utilities.Constants

class BombMovement {
    private val numLanes: Int = 3
    private val steps = 5


    val active: BooleanArray = BooleanArray(numLanes) { false }
    private var activeCount = 0
    val bomb: IntArray = IntArray(numLanes) { -1 }


    fun fall() {
        for (lane in 0 until numLanes) {
            if (active[lane]) {
                    bomb[lane]++
                if (bomb[lane] > steps) {
                    deactivateLane(lane)

                }
            } else {
                if (activeCount < Constants.GameLogic.MAX_ACTIVE_LANES) {
                    if ((0..100).random() < 12) {
                        active[lane] = true
                        bomb[lane] = 0
                        activeCount++
                    }
                }
            }
        }
    }


    fun deactivateLane(lane: Int) {
        if (lane in 0 until numLanes && active[lane]) {
            active[lane] = false
            bomb[lane] = -1
            activeCount--
        }
    }


    fun isActive(lane: Int) = lane in 0 until numLanes && active[lane]


}