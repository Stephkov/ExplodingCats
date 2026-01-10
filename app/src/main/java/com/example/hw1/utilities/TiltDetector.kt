package com.example.hw1.utilities

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import com.example.hw1.interfaces.TiltCallback
import kotlin.math.abs

class TiltDetector(context: Context, private val tiltCallback: TiltCallback) {

    private val sensorManager = context.getSystemService(
        Context.SENSOR_SERVICE
    ) as SensorManager

    private val sensor = sensorManager.getDefaultSensor(
        Sensor.TYPE_ACCELEROMETER
    )

    private var timestamp: Long = 0L

    private lateinit var sensorEventListener: SensorEventListener


    init {
        initEventListener()
    }

    private fun initEventListener() {
        sensorEventListener = object : SensorEventListener {
            override fun onAccuracyChanged(p0: Sensor?, p1: Int) {
                // Pass
            }

            override fun onSensorChanged(event: SensorEvent) {
                val x = event.values[0]
                calculateTile(x)
            }

        }
    }

    private fun calculateTile(x: Float) {
        if (System.currentTimeMillis() - timestamp >= 500) {
            timestamp = System.currentTimeMillis()
            if (x >= 1.5) {
                Log.d("Tilt in X-Axis", "tilt left")
                tiltCallback?.tiltRight()
            }

            if (x < -1.5f) {
                Log.d("Tilt in -X-Axis", "tilt right" )
                tiltCallback?.tiltLeft()
            }

        }
    }

    fun start() {
        sensorManager
            .registerListener(
                sensorEventListener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
    }


    fun stop() {
        sensorManager
            .unregisterListener(
                sensorEventListener,
                sensor
            )
    }


}