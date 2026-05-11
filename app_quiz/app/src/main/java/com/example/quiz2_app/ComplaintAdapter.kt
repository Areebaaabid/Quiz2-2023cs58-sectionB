package com.example.quiz2_app

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ComplaintAdapter(
    private val list: ArrayList<Complaint>
) : RecyclerView.Adapter<ComplaintAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
        val txtName: TextView = itemView.findViewById(R.id.txtName)
        val txtRoll: TextView = itemView.findViewById(R.id.txtRoll)
        val txtCategory: TextView = itemView.findViewById(R.id.txtCategory)
        val txtPriority: TextView = itemView.findViewById(R.id.txtPriority)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_complaint, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val complaint = list[position]

        holder.txtTitle.text = complaint.title
        holder.txtName.text = complaint.studentName
        holder.txtRoll.text = complaint.rollNo
        holder.txtCategory.text = complaint.category
        holder.txtPriority.text = complaint.priority

        holder.itemView.setOnClickListener {

            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("title", complaint.title)
            intent.putExtra("name", complaint.studentName)
            intent.putExtra("roll", complaint.rollNo)
            intent.putExtra("category", complaint.category)
            intent.putExtra("priority", complaint.priority)
            intent.putExtra("description", complaint.description)
            intent.putExtra("date", complaint.date)

            holder.itemView.context.startActivity(intent)
        }
    }
}