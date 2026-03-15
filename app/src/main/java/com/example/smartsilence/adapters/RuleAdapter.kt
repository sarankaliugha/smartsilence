package com.example.smartsilence.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartsilence.R
import com.example.smartsilence.models.SilenceRule

class RuleAdapter(
    private var rules: List<SilenceRule>,
    private val onItemClick: (SilenceRule) -> Unit,
    private val onToggleClick: (SilenceRule) -> Unit
) : RecyclerView.Adapter<RuleAdapter.RuleViewHolder>() {

    class RuleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardRule)
        val ivIcon: ImageView = itemView.findViewById(R.id.ivRuleIcon)
        val tvName: TextView = itemView.findViewById(R.id.tvRuleName)
        val tvLocation: TextView = itemView.findViewById(R.id.tvLocation)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val ivToggle: ImageView = itemView.findViewById(R.id.ivToggle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RuleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rule, parent, false)
        return RuleViewHolder(view)
    }

    override fun onBindViewHolder(holder: RuleViewHolder, position: Int) {
        val rule = rules[position]

        holder.tvName.text = rule.ruleName.ifEmpty { rule.locationName }
        holder.tvLocation.text = rule.locationName
        holder.tvTime.text = "${rule.getStartTimeString()} - ${rule.getEndTimeString()}"

        // Set icon based on ringer mode
        val iconRes = when (rule.ringerMode) {
            0 -> R.drawable.ic_silent
            1 -> R.drawable.ic_vibrate
            else -> R.drawable.ic_normal
        }
        holder.ivIcon.setImageResource(iconRes)

        // Set status
        holder.tvStatus.text = if (rule.isActive) "Active" else "Inactive"
        holder.tvStatus.setTextColor(holder.itemView.context.getColor(
            if (rule.isActive) android.R.color.holo_green_dark else android.R.color.darker_gray
        ))

        // Set toggle icon
        holder.ivToggle.setImageResource(
            if (rule.isActive) R.drawable.ic_toggle_on else R.drawable.ic_toggle_off
        )

        holder.cardView.setOnClickListener { onItemClick(rule) }
        holder.ivToggle.setOnClickListener { onToggleClick(rule) }
    }

    override fun getItemCount() = rules.size

    fun updateRules(newRules: List<SilenceRule>) {
        rules = newRules
        notifyDataSetChanged()
    }
}
