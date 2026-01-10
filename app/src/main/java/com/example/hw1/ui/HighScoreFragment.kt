package com.example.hw1.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.R
import com.example.hw1.adapters.ScoreAdapter
import com.example.hw1.interfaces.Callback_HighScoreClicked
import com.example.hw1.utilities.ScoreStorage

class HighScoreFragment : Fragment(R.layout.fragment_high_score) {

    private lateinit var recyclerView: RecyclerView

    companion object {
        var highScoreItemClicked: Callback_HighScoreClicked? = null
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_high_score, container, false)
        recyclerView = view.findViewById(R.id.leaderboard_RV_list)

        val scores = ScoreStorage.loadScoreboard().scores

        val adapter = ScoreAdapter(scores)
        adapter.callback = highScoreItemClicked

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        return view
    }
}
