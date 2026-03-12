package com.example.handson2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    var counter = 0

    class RecyclerViewAdapter(private val dataSet: MutableList<String>) :
        RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val textView: TextView
            init {
                textView = view.findViewById(R.id.judul_lagu)
            }
        }

        override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(viewGroup.context)
                .inflate(R.layout.lagu_item, viewGroup, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
            viewHolder.textView.text = dataSet[position]
        }

        override fun getItemCount() = dataSet.size
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        val button = findViewById<Button>(R.id.counter_button)
//
//        val counterText = findViewById<TextView>(R.id.counter)
//
//        button.setOnClickListener {
//            counter++
//            counterText.text = counter.toString()
//        }

        val data = mutableListOf<String>("All Rise", "Dark Horse", "Run the World!!", "Suffering")
        val adapter = RecyclerViewAdapter(data)
        val recylerView = findViewById<RecyclerView>(R.id.lagu_view)
        recylerView.layoutManager = LinearLayoutManager(this)
        recylerView.adapter = adapter

        val inputBox = findViewById<EditText>(R.id.input_lagu)
        val inputButton = findViewById<Button>(R.id.input_lagu_btn)

        inputButton.setOnClickListener {
            val judulLagu = inputBox.text.toString()
            data.add(judulLagu)
            adapter.notifyItemInserted(adapter.getItemCount()-1)
            inputBox.text.clear()
        }

    }
}