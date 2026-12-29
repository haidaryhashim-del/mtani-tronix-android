
package com.mtani.tronix

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding
import com.google.firebase.firestore.FirebaseFirestore
import com.mtani.tronix.databinding.ActivityMainBinding
import com.google.android.material.card.MaterialCardView
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val db = FirebaseFirestore.getInstance()
    private val phoneNumber = "255693132937"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadProducts()

        binding.btnAddPostProduct.setOnClickListener {
            Toast.makeText(
                this,
                "Product management will be added next.",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.btnCallPhone.setOnClickListener {
            openLink("tel:0693132937")
        }

        binding.btnWhatsApp.setOnClickListener {
            openLink("https://wa.me/$phoneNumber")
        }

        binding.btnWhatsAppGroup.setOnClickListener {
            openLink("https://chat.whatsapp.com/LD5dconHCIDBMyfdQYBrrL")
        }

        binding.btnInstagram.setOnClickListener {
            openLink("https://www.instagram.com/mtanitronix")
        }

        binding.btnTikTok.setOnClickListener {
            openLink("https://www.tiktok.com/@mtani_electronics")
        }

        binding.btnSubmitReview.setOnClickListener {
            val review = binding.etCustomerOpinion.text.toString().trim()

            if (review.isNotEmpty()) {
                Toast.makeText(
                    this,
                    "Thank you for your review!",
                    Toast.LENGTH_SHORT
                ).show()
                binding.etCustomerOpinion.text.clear()
            } else {
                Toast.makeText(
                    this,
                    "Please write a review first",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun loadProducts() {
        db.collection("products")
            .whereEqualTo("available", true)
            .get()
            .addOnSuccessListener { documents ->

                val container = binding.productContainer
                container.removeAllViews()

                if (documents.isEmpty) {
                    showMessage("No products available yet.")
                    return@addOnSuccessListener
                }

                for (document in documents) {
                    val name = document.getString("name") ?: "Unnamed Product"
                    val category = document.getString("category") ?: "Electronics"
                    val description = document.getString("description") ?: ""
                    val price = document.getDouble("price") ?: 0.0

                    addProductCard(
                        name,
                        category,
                        description,
                        price
                    )
                }
            }
            .addOnFailureListener { error ->
                showMessage("Unable to load products. Check internet and Firebase rules.")
                Toast.makeText(
                    this,
                    error.localizedMessage ?: "Firebase error",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

    private fun addProductCard(
        name: String,
        category: String,
        description: String,
        price: Double
    ) {
        val card = MaterialCardView(this).apply {
            radius = 14f
            cardElevation = 3f
            setCardBackgroundColor(Color.WHITE)
            layoutParams = GridLayout.LayoutParams().apply {
                width = 0
                height = ViewGroup.LayoutParams.WRAP_CONTENT
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(5, 5, 5, 5)
            }
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12)
        }

        val imagePlaceholder = TextView(this).apply {
            text = "MTANI TRONIX"
            textSize = 18f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(20, 38, 83))
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                125
            )
        }

        val productName = TextView(this).apply {
            text = name
            textSize = 15f
            setTextColor(Color.rgb(20, 38, 83))
            setPadding(0, 12, 0, 4)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        val productCategory = TextView(this).apply {
            text = category
            textSize = 12f
            setTextColor(Color.GRAY)
        }

        val productDescription = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(Color.DKGRAY)
            setPadding(0, 5, 0, 5)
        }

        val productPrice = TextView(this).apply {
            text = "TSh " + NumberFormat.getNumberInstance(Locale.US)
                .format(price)
            textSize = 16f
            setTextColor(Color.rgb(212, 155, 37))
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 8, 0, 8)
        }

        val orderButton = Button(this).apply {
            text = "Order Now"
            setTextColor(Color.WHITE)
            setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                    Color.rgb(20, 38, 83)
                )
            )
            setOnClickListener {
                orderProduct(name, price)
            }
        }

        content.addView(imagePlaceholder)
        content.addView(productName)
        content.addView(productCategory)
        content.addView(productDescription)
        content.addView(productPrice)
        content.addView(orderButton)

        card.addView(content)
        binding.productContainer.addView(card)
    }

    private fun showMessage(message: String) {
        binding.productContainer.removeAllViews()

        val text = TextView(this).apply {
            this.text = message
            textSize = 14f
            setTextColor(Color.DKGRAY)
            setPadding(16)
        }

        binding.productContainer.addView(text)
    }

    private fun orderProduct(name: String, price: Double) {
        val formattedPrice = NumberFormat.getNumberInstance(Locale.US)
            .format(price)

        val message = """
            Hello MTANI TRONIX!

            I would like to order:
            Product: $name
            Price: TSh $formattedPrice

            Please provide more details.
        """.trimIndent()

        openLink("https://wa.me/$phoneNumber?text=${Uri.encode(message)}")
    }

    private fun openLink(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Unable to open this link",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
