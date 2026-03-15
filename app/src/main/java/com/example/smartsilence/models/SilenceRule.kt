package com.example.smartsilence.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable
import java.util.Calendar

@Entity(tableName = "silence_rules")
data class SilenceRule(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var ruleName: String = "",
    var locationName: String = "College",
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    var radius: Float = 100f, // in meters
    var startHour: Int = 9,
    var startMinute: Int = 0,
    var endHour: Int = 17,
    var endMinute: Int = 0,
    var days: String = "1111100", // Mon-Fri active, Sat-Sun off
    var ringerMode: Int = 0, // 0 = Silent, 1 = Vibrate, 2 = Normal
    var isActive: Boolean = true,
    var description: String = ""
) : Serializable {

    fun getStartTimeString(): String {
        return String.format("%02d:%02d %s",
            if (startHour > 12) startHour - 12 else if (startHour == 0) 12 else startHour,
            startMinute,
            if (startHour >= 12) "PM" else "AM"
        )
    }

    fun getEndTimeString(): String {
        return String.format("%02d:%02d %s",
            if (endHour > 12) endHour - 12 else if (endHour == 0) 12 else endHour,
            endMinute,
            if (endHour >= 12) "PM" else "AM"
        )
    }

    fun isDayActive(dayOfWeek: Int): Boolean {
        val index = when (dayOfWeek) {
            Calendar.MONDAY -> 0
            Calendar.TUESDAY -> 1
            Calendar.WEDNESDAY -> 2
            Calendar.THURSDAY -> 3
            Calendar.FRIDAY -> 4
            Calendar.SATURDAY -> 5
            Calendar.SUNDAY -> 6
            else -> 0
        }
        return days.length > index && days[index] == '1'
    }

    fun getDaysList(): List<Int> {
        return days.map { it.toString().toInt() }
    }
}
