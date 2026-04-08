package com.example.AndroidStudio

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.LinearLayout
import com.example.mobile.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val porsche = findViewById<LinearLayout>(R.id.m5Layout)
        val audi = findViewById<LinearLayout>(R.id.m4Layout)
        val lexus = findViewById<LinearLayout>(R.id.m3Layout)
        val ferrari = findViewById<LinearLayout>(R.id.m2Layout)

        porsche.setOnClickListener {
            openPayment("BNW M5", 250000, R.drawable.img)
        }

        audi.setOnClickListener {
            openPayment("BNW M4", 200000, R.drawable.img_1)
        }

        lexus.setOnClickListener {
            openPayment("BNW M3", 180000, R.drawable.img_2)
        }

        ferrari.setOnClickListener {
            openPayment("BNW M2", 150000, R.drawable.img_3)
        }
    }

    private fun openPayment(name: String, price: Int, image: Int) {
        val intent = Intent(this, PaymentActivity::class.java)
        intent.putExtra("name", name)
        intent.putExtra("price", price)
        intent.putExtra("image", image)
        startActivity(intent)
    }
}