package com.example.AndroidStudio

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.mobile.R

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val image = findViewById<ImageView>(R.id.carImage)
        val name = findViewById<TextView>(R.id.carName)
        val basePriceText = findViewById<TextView>(R.id.basePrice)
        val totalPrice = findViewById<TextView>(R.id.totalPrice)

        val standard = findViewById<RadioButton>(R.id.standard)
        val express = findViewById<RadioButton>(R.id.express)

        val standardRow = findViewById<LinearLayout>(R.id.standardRow)
        val expressRow = findViewById<LinearLayout>(R.id.expressRow)

        val payBtn = findViewById<Button>(R.id.payBtn)

        val carName = intent.getStringExtra("name") ?: ""
        val carPrice = intent.getIntExtra("price", 0)
        val carImage = intent.getIntExtra("image", 0)

        val discountedPrice = (carPrice * 0.95).toInt()

        image.setImageResource(carImage)
        name.text = carName
        basePriceText.text = "$$discountedPrice"

        var extra = 0

        fun updateTotal() {
            totalPrice.text = "Total: $${discountedPrice + extra}"
        }

        // default selection
        standard.isChecked = true
        updateTotal()

        standardRow.setOnClickListener {
            standard.isChecked = true
            express.isChecked = false
            extra = 0
            updateTotal()
        }

        expressRow.setOnClickListener {
            express.isChecked = true
            standard.isChecked = false
            extra = 1700
            updateTotal()
        }

        payBtn.setOnClickListener {
            val intent = Intent(this, DoneActivity::class.java)
            startActivity(intent)
        }
    }
}