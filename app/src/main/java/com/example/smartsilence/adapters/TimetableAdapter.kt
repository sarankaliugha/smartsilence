package com.example.smartsilence.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartsilence.R
import com.example.smartsilence.models.TimetableEntry

class TimetableAdapter(
    private var entries: List<TimetableEntry>,
    private val onDeleteClick: (TimetableEntry) -> Unit
) : RecyclerView.Adapter<TimetableAdapter.TimetableViewHolder>() {

    class TimetableViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivIcon: ImageView = itemView.findViewById(R.id.ivEntryIcon)
        val tvName: TextView = itemView.findViewById(R.id.tvEntryName)
        val tvTime: TextView = itemView.findViewById(R.id.tvEntryTime)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDeleteEntry)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimetableViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_timetable, parent, false)
        return TimetableViewHolder(view)
    }

    override fun onBindViewHolder(holder: TimetableViewHolder, position: Int) {
        val entry = entries[position]
        holder.tvName.text = entry.entryName
        holder.tvTime.text = "${entry.getStartTimeString()} - ${entry.getEndTimeString()}"

        val iconRes = when (entry.ringerMode) {
            0 -> R.drawable.ic_silent
            1 -> R.drawable.ic_vibrate
            else -> R.drawable.ic_normal
        }
        holder.ivIcon.setImageResource(iconRes)

        holder.btnDelete.setOnClickListener { onDeleteClick(entry) }
    }

    override fun getItemCount() = entries.size

    fun updateEntries(newEntries: List<TimetableEntry>) {
        entries = newEntries
        notifyDataSetChanged()
    }
}
