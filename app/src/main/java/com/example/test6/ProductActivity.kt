package com.example.test6

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class ProductActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCT_PRICE = "product_price"
        const val PRODUCT_PRICE = 120
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        // add to cart button
        val addToCartButton: Button = findViewById(R.id.btn_add_to_cart)
        addToCartButton.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java).apply {
                putExtra(EXTRA_PRODUCT_PRICE, PRODUCT_PRICE)
            }
            startActivity(intent)
        }

        // back to cart button
        val topCartButton: ImageButton = findViewById(R.id.btn_cart_top)
        topCartButton.setOnClickListener {
            finish()
        }

        // home button
        val homeButton: ImageButton = findViewById(R.id.btn_home)
        homeButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // call button
        val callButton: ImageButton = findViewById(R.id.btn_call)
        callButton.setOnClickListener {
            val phoneNumber = "tel:+1234"
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse(phoneNumber))
            startActivity(intent)
        }

        // cross old price
        val oldPriceTextView: TextView = findViewById(R.id.product_price_old)
        oldPriceTextView.paintFlags =
            oldPriceTextView.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
    }
}
