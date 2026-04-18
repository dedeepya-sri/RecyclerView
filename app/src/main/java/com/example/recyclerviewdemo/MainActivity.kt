package com.example.recyclerviewdemo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var adapter: StudentAdapter
    lateinit var list: ArrayList<Student>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        list = arrayListOf(
            Student("Jagadeesh", "101"),
            Student("Rahul", "102"),
            Student("Sneha", "103"),
            Student("Priya", "104"),
            Student("Kiran", "105"),
            Student("Anil", "106"),
            Student("Divya", "107"),
            Student("Ravi", "108"),
            Student("Pooja", "109"),
            Student("Arjun", "110"),
            Student("Meena", "111"),
            Student("Vikas", "112"),
            Student("Nikhil", "113"),
            Student("Sanjay", "114"),
            Student("Neha", "115"),
            Student("Amit", "116"),
            Student("Kavya", "117"),
            Student("Ramesh", "118"),
            Student("Teja", "119"),
            Student("Suresh", "120")
        )

        adapter = StudentAdapter(list)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}