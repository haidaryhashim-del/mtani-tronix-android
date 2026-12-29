
package com.mtani.tronix

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mtani.tronix.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val phoneNumber = "255693132937"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Add Product / Post
        binding.btnAddPostProduct.setOnClickListener {
            Toast.makeText(
                this,
                "Product management coming next!",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Product 1 ordering
        binding.btnOrderProduct1.setOnClickListener {
            orderProduct(
                "SolarMax SP-858 Speaker",
                "TSh 120,000"
            )
        }

        // Product 2 ordering
        binding.btnOrderProduct2.setOnClickListener {
            orderProduct(
                "Silver Crest Blender",
                "TSh 45,000"
            )
        }

        // Phone call
        binding.btnCallPhone.setOnClickListener {
            openLink("tel:0693132937")
        }

        // WhatsApp
        binding.btnWhatsApp.setOnClickListener {
            openLink("https://wa.me/$phoneNumber")
        }

        // WhatsApp Group
        binding.btnWhatsAppGroup.setOnClickListener {
            openLink(
                "https://chat.whatsapp.com/LD5dconHCIDBMyfdQYBrrL"
            )
        }

        // Instagram
        binding.btnInstagram.setOnClickListener {
            openLink("https://www.instagram.com/mtanitronix")
        }

        // TikTok
        binding.btnTikTok.setOnClickListener {
            openLink("https://www.tiktok.com/@mtani_electronics")
        }

        // Customer reviews
        binding.btnSubmitReview.setOnClickListener {
            val review = binding.etCustomerOpinion.text
                .toString().trim()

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

    // Send selected product to WhatsApp
    private fun orderProduct(name: String, price: String) {

        val message = """
            Hello MTANI TRONIX!
            
            I would like to order:
            
            Product: $name
            Price: $price
            
            Please provide more details.
        """.trimIndent()

        val url = "https://wa.me/$phoneNumber?text=${Uri.encode(message)}"

        openLink(url)
    }

    // Open external links safely
    private fun openLink(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Unable to open this link",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
