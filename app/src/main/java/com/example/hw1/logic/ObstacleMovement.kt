package com.example.hw1.logic

import com.example.hw1.utilities.Constants

class ObstacleMovement {
    private val numLanes: Int = 5
    private val steps = 7
    val active: BooleanArray = BooleanArray(numLanes) { false }
    private var activeCount = 0
    val obstacle: IntArray = IntArray(numLanes) { -1 }

    val obstacleType: Array<ObstacleType> = Array(numLanes) { ObstacleType.NONE }
    enum class ObstacleType {
        BOMB,
        FISH,
        NONE
    }


    fun fall() {

        for (lane in 0 until numLanes) {
            if (active[lane]) {
                obstacle[lane]++
                if (obstacle[lane] > steps) {
                    deactivateLane(lane)

                }
            } else {
                if (activeCount < Constants.GameLogic.MAX_ACTIVE_LANES) {
                    if ((0..100).random() < 12) {
                        active[lane] = true
                        obstacle[lane] = 0
                        obstacleType[lane] =
                            if ((0..100).random() < 90) ObstacleType.BOMB else ObstacleType.FISH
                        activeCount++
                    }
                }
            }
        }
    }


    fun deactivateLane(lane: Int) {
        if (lane in 0 until numLanes && active[lane]) {
            active[lane] = false
            obstacle[lane] = -1
            obstacleType[lane]= ObstacleType.NONE
            activeCount--
        }
    }


    fun isActive(lane: Int) = lane in 0 until numLanes && active[lane]


}