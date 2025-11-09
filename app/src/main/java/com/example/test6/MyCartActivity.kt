package com.example.test6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var productPrice: Int = 0
    private var currentQuantity: Int = 1
    private lateinit var tvItemPrice: TextView
    private lateinit var tvItemQuantity: TextView
    private lateinit var tvTotalPrice: TextView
    private lateinit var subtotalLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        tvItemPrice = findViewById(R.id.tv_item_price)
        tvItemQuantity = findViewById(R.id.tv_item_quantity)
        tvTotalPrice = findViewById(R.id.tv_total_price)
        subtotalLabel = findViewById(R.id.subtotal_label)

        val btnIncrement: ImageButton = findViewById(R.id.btn_increment)
        val btnDecrement: ImageButton = findViewById(R.id.btn_decrement)
        val btnDelete: ImageButton = findViewById(R.id.btn_delete)
        val btnPlaceOrder: Button = findViewById(R.id.btn_place_order)
        val btnBack: ImageButton = findViewById(R.id.btn_back)

        productPrice = intent.getIntExtra(ProductActivity.EXTRA_PRODUCT_PRICE, 0)

        updateUI()

        btnIncrement.setOnClickListener {
            currentQuantity++
            updateUI()
        }

        btnDecrement.setOnClickListener {
            if (currentQuantity > 1) {
                currentQuantity--
                updateUI()
            }
        }

        btnDelete.setOnClickListener {
            finish()
        }

        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessfullyPopActivity::class.java)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun updateUI() {
        tvItemPrice.text = "$productPrice $"
        tvItemQuantity.text = currentQuantity.toString()
        val total = productPrice * currentQuantity
        val subtotalText = getString(R.string.subtotal_format, currentQuantity)
        subtotalLabel.text = subtotalText
        tvTotalPrice.text = "$total $"
    }
}