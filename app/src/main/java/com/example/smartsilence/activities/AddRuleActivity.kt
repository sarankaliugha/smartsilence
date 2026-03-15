package com.example.smartsilence.activities

import android.app.AlertDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartsilence.R
import com.example.smartsilence.adapters.TimetableAdapter
import com.example.smartsilence.models.SilenceRule
import com.example.smartsilence.models.TimetableEntry
import com.example.smartsilence.viewmodels.AddRuleViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText

class AddRuleActivity : AppCompatActivity() {

    private lateinit var viewModel: AddRuleViewModel
    private var ruleId: Int = 0

    // UI Elements
    private lateinit var tvStartTime: TextView
    private lateinit var tvEndTime: TextView
    private lateinit var cardSilent: MaterialCardView
    private lateinit var cardVibrate: MaterialCardView
    private lateinit var cardNormal: MaterialCardView
    private lateinit var etRuleName: TextInputEditText
    private lateinit var btnSave: MaterialButton
    private lateinit var cardLocation: MaterialCardView
    private lateinit var tvLocationName: TextView
    private lateinit var tvLocationAddress: TextView
    
    private lateinit var rvTimetable: RecyclerView
    private lateinit var btnAddTimetableEntry: ImageButton
    private lateinit var timetableAdapter: TimetableAdapter

    // Day buttons
    private lateinit var dayButtons: List<TextView>
    private val selectedDays = mutableListOf(1, 1, 1, 1, 1, 0, 0) // Mon-Fri active

    companion object {
        private const val MAP_PICKER_REQUEST_CODE = 1001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_rule)

        setupViewModel()
        setupViews()
        setupListeners()
        loadExistingRule()
        observeViewModel()
    }

    private fun setupViews() {
        tvStartTime = findViewById(R.id.tvStartTime)
        tvEndTime = findViewById(R.id.tvEndTime)
        cardSilent = findViewById(R.id.cardSilent)
        cardVibrate = findViewById(R.id.cardVibrate)
        cardNormal = findViewById(R.id.cardNormal)
        etRuleName = findViewById(R.id.etRuleName)
        btnSave = findViewById(R.id.btnSaveRule)
        rvTimetable = findViewById(R.id.rvTimetable)
        btnAddTimetableEntry = findViewById(R.id.btnAddTimetableEntry)
        cardLocation = findViewById(R.id.cardLocation)
        tvLocationName = findViewById(R.id.tvLocationName)
        tvLocationAddress = findViewById(R.id.tvLocationAddress)

        // Day buttons
        dayButtons = listOf(
            findViewById(R.id.tvMon),
            findViewById(R.id.tvTue),
            findViewById(R.id.tvWed),
            findViewById(R.id.tvThu),
            findViewById(R.id.tvFri),
            findViewById(R.id.tvSat),
            findViewById(R.id.tvSun)
        )

        setupTimetableRecyclerView()
        updateDayButtons()
    }

    private fun setupTimetableRecyclerView() {
        timetableAdapter = TimetableAdapter(emptyList()) { entry ->
            viewModel.deleteTimetableEntry(entry)
        }
        rvTimetable.layoutManager = LinearLayoutManager(this)
        rvTimetable.adapter = timetableAdapter
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[AddRuleViewModel::class.java]
    }

    private fun setupListeners() {
        tvStartTime.setOnClickListener { showTimePicker(true) }
        tvEndTime.setOnClickListener { showTimePicker(false) }

        dayButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                selectedDays[index] = if (selectedDays[index] == 1) 0 else 1
                updateDayButtons()
                viewModel.updateDays(selectedDays)
            }
        }

        cardSilent.setOnClickListener { selectRingerMode(0) }
        cardVibrate.setOnClickListener { selectRingerMode(1) }
        cardNormal.setOnClickListener { selectRingerMode(2) }

        btnSave.setOnClickListener { saveRule() }
        btnAddTimetableEntry.setOnClickListener { showAddTimetableDialog() }
        
        cardLocation.setOnClickListener {
            val intent = Intent(this, MapPickerActivity::class.java)
            startActivityForResult(intent, MAP_PICKER_REQUEST_CODE)
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == MAP_PICKER_REQUEST_CODE && resultCode == RESULT_OK) {
            val lat = data?.getDoubleExtra("lat", 0.0) ?: 0.0
            val lng = data?.getDoubleExtra("lng", 0.0) ?: 0.0
            val address = data?.getStringExtra("address") ?: ""
            
            viewModel.updateLocation(lat, lng, address)
            tvLocationName.text = "Location Selected"
            tvLocationAddress.text = address
        }
    }

    private fun showAddTimetableDialog() {
        if (ruleId == 0) {
            Toast.makeText(this, "Please save the rule first before adding timetable entries", Toast.LENGTH_SHORT).show()
            return
        }

        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_timetable, null)
        val etName = dialogView.findViewById<EditText>(R.id.etEntryName)
        val tvStart = dialogView.findViewById<TextView>(R.id.tvEntryStart)
        val tvEnd = dialogView.findViewById<TextView>(R.id.tvEntryEnd)
        val rgMode = dialogView.findViewById<RadioGroup>(R.id.rgEntryMode)

        var sH = 9; var sM = 0; var eH = 10; var eM = 0

        tvStart.setOnClickListener {
            TimePickerDialog(this, { _, h, m ->
                sH = h; sM = m
                tvStart.text = String.format("%02d:%02d", h, m)
            }, sH, sM, false).show()
        }

        tvEnd.setOnClickListener {
            TimePickerDialog(this, { _, h, m ->
                eH = h; eM = m
                tvEnd.text = String.format("%02d:%02d", h, m)
            }, eH, eM, false).show()
        }

        AlertDialog.Builder(this)
            .setTitle("Add Timetable Entry")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val name = etName.text.toString()
                if (name.isNotEmpty()) {
                    val mode = when (rgMode.checkedRadioButtonId) {
                        R.id.rbSilent -> 0
                        R.id.rbVibrate -> 1
                        else -> 2
                    }
                    val entry = TimetableEntry(
                        ruleId = ruleId,
                        entryName = name,
                        startHour = sH,
                        startMinute = sM,
                        endHour = eH,
                        endMinute = eM,
                        ringerMode = mode
                    )
                    viewModel.addTimetableEntry(entry)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun loadExistingRule() {
        val rule = intent.getSerializableExtra("rule") as? SilenceRule
        if (rule != null) {
            ruleId = rule.id
            viewModel.setRule(rule)

            tvStartTime.text = rule.getStartTimeString()
            tvEndTime.text = rule.getEndTimeString()
            etRuleName.setText(rule.ruleName)
            
            if (rule.locationName.isNotEmpty() && rule.locationName != "College") {
                tvLocationName.text = "Location Selected"
                tvLocationAddress.text = rule.locationName
            }

            rule.getDaysList().forEachIndexed { index, value -> selectedDays[index] = value }
            updateDayButtons()
            selectRingerMode(rule.ringerMode)

            // Observe timetable for this specific rule
            viewModel.getTimetable(ruleId).observe(this) { entries ->
                timetableAdapter.updateEntries(entries)
            }
        }
    }

    private fun showTimePicker(isStart: Boolean) {
        val hour = if (isStart) viewModel.rule.value?.startHour ?: 9 else viewModel.rule.value?.endHour ?: 17
        val minute = if (isStart) viewModel.rule.value?.startMinute ?: 0 else viewModel.rule.value?.endMinute ?: 0

        TimePickerDialog(this, { _, h, m ->
            val timeStr = String.format("%02d:%02d", h, m)
            if (isStart) {
                tvStartTime.text = timeStr
                viewModel.updateTime(h, m, viewModel.rule.value?.endHour ?: 17, viewModel.rule.value?.endMinute ?: 0)
            } else {
                tvEndTime.text = timeStr
                viewModel.updateTime(viewModel.rule.value?.startHour ?: 9, viewModel.rule.value?.startMinute ?: 0, h, m)
            }
        }, hour, minute, false).show()
    }

    private fun updateDayButtons() {
        dayButtons.forEachIndexed { index, button ->
            button.setBackgroundResource(if (selectedDays[index] == 1) R.drawable.day_button_selected else R.drawable.day_button_unselected)
        }
    }

    private fun selectRingerMode(mode: Int) {
        cardSilent.setCardBackgroundColor(getColor(if (mode == 0) R.color.light_red else android.R.color.white))
        cardVibrate.setCardBackgroundColor(getColor(if (mode == 1) R.color.light_purple else android.R.color.white))
        cardNormal.setCardBackgroundColor(getColor(if (mode == 2) R.color.light_green else android.R.color.white))
        viewModel.updateRingerMode(mode)
    }

    private fun saveRule() {
        viewModel.updateRuleName(etRuleName.text.toString())
        viewModel.saveRule()
    }

    private fun observeViewModel() {
        viewModel.saveComplete.observe(this) { complete ->
            if (complete == true) {
                Toast.makeText(this, "Rule saved successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
