package com.example.doctorsearch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DoctorAdapter(private var doctorList: List<Doctor>) :
    RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder>() {

    class DoctorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvDoctorName)
        val tvSpecialty: TextView = itemView.findViewById(R.id.tvDoctorSpecialty)
        val tvHospital: TextView = itemView.findViewById(R.id.tvDoctorHospital)
        val tvExp: TextView = itemView.findViewById(R.id.tvDoctorExp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_doctor, parent, false)
        return DoctorViewHolder(view)
    }

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {
        val doc = doctorList[position]
        holder.tvName.text = doc.name
        holder.tvSpecialty.text = doc.specialty
        holder.tvHospital.text = doc.hospital
        holder.tvExp.text = "Experience: ${doc.experience}"
    }

    override fun getItemCount(): Int = doctorList.size

    fun updateList(newList: List<Doctor>) {
        doctorList = newList
        notifyDataSetChanged()
    }
}