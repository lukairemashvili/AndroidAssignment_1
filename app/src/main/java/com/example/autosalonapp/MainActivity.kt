package com.example.autosalonapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ვპოულობთ ელემენტებს XML-დან
        val bmw = findViewById<LinearLayout>(R.id.itemBMW)
        val mercedes = findViewById<LinearLayout>(R.id.itemMercedes)
        val porsche = findViewById<LinearLayout>(R.id.itemPorsche)
        val ferrari = findViewById<LinearLayout>(R.id.itemFerrari)

        // BMW-ზე დაჭერა
        bmw.setOnClickListener {
            openSecondPage("BMW M3 (F80 generation)", 38000.0)
        }

        // Mercedes-ზე დაჭერა
        mercedes.setOnClickListener {
            openSecondPage("Mercedes-Benz CLA-Class", 46400.0)
        }

        // Porsche-ზე დაჭერა
        porsche.setOnClickListener {
            openSecondPage("Porsche 911 GT3 RS", 189000.0)
        }

        // Ferrari-ზე დაჭერა
        ferrari.setOnClickListener {
            openSecondPage("Ferrari 488 Spider", 260000.0)
        }
    }

    private fun openSecondPage(name: String, price: Double) {
        // Intent-ით გადავცემთ მონაცემებს მეორე გვერდზე
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("car_name", name)
        intent.putExtra("car_price", price)
        startActivity(intent)
    }
}