package com.example.doctorsearch

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var adapter: DoctorAdapter
    private val fullDoctorList = mutableListOf<Doctor>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewDoctors)
        tvEmpty = findViewById(R.id.tvEmptyState)
        val searchView: SearchView = findViewById(R.id.searchView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        populateInitialData()

        adapter = DoctorAdapter(fullDoctorList)
        recyclerView.adapter = adapter

        searchView.queryHint = "Search by name, specialty, or hospital..."
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterDoctors(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterDoctors(newText)
                return true
            }
        })
    }

    private fun populateInitialData() {
        fullDoctorList.addAll(
            listOf(
                Doctor("Dr. Rajesh Verma", "Cardiologist", "Apollo Hospital", "14 yrs"),
                Doctor("Dr. Neha Sharma", "Dermatologist", "Fortis Healthcare", "8 yrs"),
                Doctor("Dr. Arvind Patel", "Neurologist", "Max Super Speciality", "16 yrs"),
                Doctor("Dr. Priya Nair", "Pediatrician", "Rainbow Children's Hospital", "9 yrs"),
                Doctor("Dr. Vikram Malhotra", "Orthopedic Surgeon", "Manipal Hospital", "12 yrs"),
                Doctor("Dr. Sunita Rao", "General Physician", "AIIMS", "11 yrs")
            )
        )
    }

    private fun filterDoctors(query: String?) {
        val cleanQuery = query?.trim()?.lowercase().orEmpty()

        val filtered = if (cleanQuery.isEmpty()) {
            fullDoctorList
        } else {
            fullDoctorList.filter { doc ->
                doc.name.lowercase().contains(cleanQuery) ||
                        doc.specialty.lowercase().contains(cleanQuery) ||
                        doc.hospital.lowercase().contains(cleanQuery)
            }
        }

        adapter.updateList(filtered)
        tvEmpty.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
    }
}