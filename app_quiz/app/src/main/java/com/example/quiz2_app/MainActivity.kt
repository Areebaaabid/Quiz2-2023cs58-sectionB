package com.example.quiz2_app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    lateinit var etName: EditText
    lateinit var etRoll: EditText
    lateinit var etTitle: EditText
    lateinit var etDescription: EditText
    lateinit var spCategory: Spinner
    lateinit var spPriority: Spinner
    lateinit var btnSubmit: Button
    lateinit var recyclerView: RecyclerView
    lateinit var txtEmpty: TextView

    lateinit var adapter: ComplaintAdapter
    val list = ArrayList<Complaint>()

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etRoll = findViewById(R.id.etRoll)
        etTitle = findViewById(R.id.etTitle)
        etDescription = findViewById(R.id.etDescription)
        spCategory = findViewById(R.id.spCategory)
        spPriority = findViewById(R.id.spPriority)
        btnSubmit = findViewById(R.id.btnSubmit)
        recyclerView = findViewById(R.id.recyclerView)
        txtEmpty = findViewById(R.id.txtEmpty)

        val categories = arrayOf(
            "IT","Library","Transport","Hostel",
            "Accounts","Examination","Cafeteria","Administration"
        )

        val priorities = arrayOf("Low","Medium","High","Urgent")

        spCategory.adapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_dropdown_item, categories)

        spPriority.adapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_dropdown_item, priorities)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ComplaintAdapter(list)
        recyclerView.adapter = adapter

        btnSubmit.setOnClickListener {

            val name = etName.text.toString()
            val roll = etRoll.text.toString()
            val title = etTitle.text.toString()
            val desc = etDescription.text.toString()

            if(name.isEmpty() || roll.isEmpty() || title.isEmpty() || desc.isEmpty()){
                Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val complaint = Complaint(
                name,
                roll,
                title,
                spCategory.selectedItem.toString(),
                spPriority.selectedItem.toString(),
                desc,
                "Pending",
                System.currentTimeMillis().toString()
            )

            db.collection("Complaints")
                .add(complaint)
                .addOnSuccessListener {

                    Toast.makeText(this,"Complaint Submitted",Toast.LENGTH_SHORT).show()

                    etName.text.clear()
                    etRoll.text.clear()
                    etTitle.text.clear()
                    etDescription.text.clear()

                    loadData()
                }
        }

        loadData()
    }

    private fun loadData() {

        db.collection("Complaints")
            .get()
            .addOnSuccessListener {

                list.clear()

                for(doc in it){
                    val complaint = doc.toObject(Complaint::class.java)
                    list.add(0, complaint)
                }

                adapter.notifyDataSetChanged()

                txtEmpty.visibility =
                    if(list.isEmpty()) TextView.VISIBLE
                    else TextView.GONE
            }
    }
}