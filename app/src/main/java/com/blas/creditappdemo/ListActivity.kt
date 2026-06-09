package com.blas.creditappdemo

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.blas.creditappdemo.list.CustomAdapter

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {
                v, insets -> val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val dummyData = arrayOf(
            "Kendaraan 1",
            "Kendaraan 2",
            "Kendaraan 3",
            "Kendaraan 4",
        )
        val adapter = CustomAdapter(dummyData) { namaKendaraan ->
            Toast.makeText(this, "Anda memilih: $namaKendaraan", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter

        val fabAdd: com.google.android.material.floatingactionbutton.FloatingActionButton = findViewById(R.id.fabAdd)
        fabAdd.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}