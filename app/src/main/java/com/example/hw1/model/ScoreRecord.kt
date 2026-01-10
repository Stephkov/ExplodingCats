

package com.example.hw1.model

data class ScoreRecord(
    val name: String,
    val score: Int,
    val distance: Int,
    val createdAt: Long = System.currentTimeMillis(),
    val lat: Double? = null,
    val lon: Double? = null
) {
    class Builder(
        var name: String = "Player",
        var score: Int = 0,
        var distance: Int = 0,
        var lat: Double? = null,
        var lon: Double? = null
    ) {
        fun name(name: String) = apply { this.name = name }
        fun score(score: Int) = apply { this.score = score }
        fun distance(distance: Int) = apply { this.distance = distance }
        fun location(lat: Double, lon: Double) = apply { this.lat = lat; this.lon = lon }

        fun build(): ScoreRecord =
            ScoreRecord(name, score, distance, System.currentTimeMillis(), lat, lon)
    }
}

