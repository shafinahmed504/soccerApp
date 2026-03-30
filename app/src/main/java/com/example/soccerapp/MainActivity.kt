package com.example.soccerapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.LinearLayout

import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.soccerapp.adapter.TeamAdapter
import com.example.soccerapp.data.DataProvider
import com.example.soccerapp.model.Team

class MainActivity : ComponentActivity() {

    private lateinit var adapter: TeamAdapter
    private lateinit var allTeams: List<Team>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val search = EditText(this)
        search.hint = "Search teams..."

        val recyclerView = RecyclerView(this)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 🔥 LOAD DATA DIRECTLY (NO REPOSITORY BUGS)
        allTeams = DataProvider().createSampleTeams()

        adapter = TeamAdapter(allTeams)
        recyclerView.adapter = adapter

        // 🔥 WORKING FILTER (SIMPLE + RELIABLE)
        search.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().lowercase()

                val filtered = allTeams.filter {
                    it.getName().lowercase().contains(query)
                }

                adapter.updateList(filtered)
            }
        })

        layout.addView(search)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0
        )
        params.weight = 1f

        layout.addView(recyclerView, params)

        setContentView(layout)
    }
}