package com.example.smartsilence.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartsilence.R
import com.example.smartsilence.adapters.RuleAdapter
import com.example.smartsilence.models.SilenceRule
import com.example.smartsilence.viewmodels.MainViewModel
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: RuleAdapter
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupViews()
        setupViewModel()
        setupRecyclerView()
        observeData()
    }

    private fun setupViews() {
        findViewById<MaterialCardView>(R.id.cardAddRule).setOnClickListener {
            startActivity(Intent(this, AddRuleActivity::class.java))
        }
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
    }

    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.rvRules)
        adapter = RuleAdapter(
            rules = emptyList(),
            onItemClick = { rule -> editRule(rule) },
            onToggleClick = { rule -> toggleRule(rule) }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun observeData() {
        viewModel.allRules.observe(this) { rules ->
            adapter.updateRules(rules)
        }
    }

    private fun editRule(rule: SilenceRule) {
        val intent = Intent(this, AddRuleActivity::class.java)
        intent.putExtra("rule", rule)
        startActivity(intent)
    }

    private fun toggleRule(rule: SilenceRule) {
        viewModel.toggleRuleStatus(rule)
        Toast.makeText(this, "Rule updated", Toast.LENGTH_SHORT).show()
    }
}