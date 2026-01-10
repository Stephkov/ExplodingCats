package com.example.hw1.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.R
import com.example.hw1.databinding.ScoreItemBinding
import com.example.hw1.interfaces.Callback_HighScoreClicked
import com.example.hw1.model.ScoreRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class ScoreAdapter(
    private val scores: List<ScoreRecord>
) : RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder>() {

    var callback: Callback_HighScoreClicked? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreViewHolder {
        val binding = ScoreItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ScoreViewHolder(binding)
    }


    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
        with(holder) {
            with(getItem(position)) {
                binding.itemLBLName.text = name
                binding.itemLBLScore.text = "Score: $score"
                binding.itemLBLDistance.text = "Distance: $distance"
                binding.itemLBLTime.text = "Time: " + timeFormatter.format(Date(createdAt))
                val color = ContextCompat.getColor(binding.root.context, R.color.indigo)
                binding.root.setBackgroundColor(color)
                setCurrentItem(this)
            }
        }
    }


    override fun getItemCount(): Int = scores.size
    private fun getItem(position: Int): ScoreRecord = scores[position]

    private val timeFormatter = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

    inner class ScoreViewHolder(val binding: ScoreItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private var currentItem: ScoreRecord? = null

        fun setCurrentItem(item: ScoreRecord) {
            currentItem = item
        }

        init {
            binding.root.setOnClickListener {
                val item = currentItem ?: return@setOnClickListener
                val lat = item.lat
                val lon = item.lon
                if (lat != null && lon != null) {
                    callback?.highScoreItemClicked(lat, lon)
                }
            }
        }
    }
}
