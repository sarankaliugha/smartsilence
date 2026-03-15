package com.example.smartsilence.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(
    tableName = "timetable_entries",
    foreignKeys = [
        ForeignKey(
            entity = SilenceRule::class,
            parentColumns = ["id"],
            childColumns = ["ruleId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class TimetableEntry(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var ruleId: Int = 0,
    var entryName: String = "", // e.g., "Math Class", "Lunch Break"
    var startHour: Int = 9,
    var startMinute: Int = 0,
    var endHour: Int = 10,
    var endMinute: Int = 0,
    var ringerMode: Int = 0 // 0 = Silent, 1 = Vibrate, 2 = Normal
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
}
