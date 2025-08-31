package com.example.hw_3_8

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.hw_3_8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var counter = 0
    private lateinit var binding:ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val countTextView: TextView = binding.myTextView
        val increaseButton: Button = binding.myButton


        countTextView.text = counter.toString()


        increaseButton.setOnClickListener {
            counter++
            countTextView.text = counter.toString()
        }
    }
}
