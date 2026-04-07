package com.example.autosalonapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private var basePrice: Double = 0.0
    private var discountedPrice: Double = 0.0
    private val expressShippingCost = 1700.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // ელემენტების პოვნა
        val tvDescription = findViewById<TextView>(R.id.tvCarDescription)
        val tvItemPrice = findViewById<TextView>(R.id.tvItemPrice)
        val tvFinalTotal = findViewById<TextView>(R.id.tvFinalTotal)
        val btnPayFinal = findViewById<Button>(R.id.btnPayFinal)
        val cbStandard = findViewById<CheckBox>(R.id.cbStandard)
        val cbExpress = findViewById<CheckBox>(R.id.cbExpress)
        val ivSelectedCar = findViewById<ImageView>(R.id.ivSelectedCar)

        // მონაცემების მიღება Intent-დან
        val name = intent.getStringExtra("car_name") ?: "Unknown Car"
        basePrice = intent.getDoubleExtra("car_price", 0.0)

        // მონაცემების ასახვა
        tvDescription.text = name
        tvItemPrice.text = "$${String.format("%,.0f", basePrice)}"

        // სურათის შეცვლა არჩეული მანქანის მიხედვით
        updateCarImage(name, ivSelectedCar)

        // 5% ფასდაკლების გამოთვლა
        discountedPrice = basePrice * 0.95

        updateTotal(tvFinalTotal, cbExpress.isChecked)

        // CheckBox-ების ლოგიკა (რომ ორივე ერთად არ მოინიშნოს)
        cbStandard.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                cbExpress.isChecked = false
                updateTotal(tvFinalTotal, false)
            }
        }

        cbExpress.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                cbStandard.isChecked = false
                updateTotal(tvFinalTotal, true)
            }
        }

        // გადახდის ღილაკი
        btnPayFinal.setOnClickListener {

            // გადავიდეთ მესამე გვერდზე
            val intent = Intent(this, ThirdActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateTotal(textView: TextView, isExpress: Boolean) {
        val finalPrice = if (isExpress) {
            discountedPrice + expressShippingCost
        } else discountedPrice
        textView.text = "$${String.format("%,.0f", finalPrice)}"
    }

    private fun updateCarImage(name: String, imageView: ImageView) {
        when {
            name.contains("BMW") -> imageView.setImageResource(R.drawable.bmw_m3)
            name.contains("Mercedes") -> imageView.setImageResource(R.drawable.merc_cla)
            name.contains("Porsche") -> imageView.setImageResource(R.drawable.porsche_911)
            name.contains("Ferrari") -> imageView.setImageResource(R.drawable.ferrari_488)
        }
    }
}