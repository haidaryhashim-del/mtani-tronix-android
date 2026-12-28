package com.mtani.tronix

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mtani.tronix.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Add Post & Product Button
        binding.btnAddPostProduct.setOnClickListener {
            Toast.makeText(this, "Opening Add New Product / Post dialog...", Toast.LENGTH_SHORT).show()
        }

        // Call Phone Link
        binding.btnCallPhone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0693132937"))
            startActivity(intent)
        }

        // WhatsApp Link
        binding.btnWhatsApp.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/255693132937"))
            startActivity(intent)
        }

        // WhatsApp Group
        binding.btnWhatsAppGroup.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://chat.whatsapp.com/LD5dconHCIDBMyfdQYBrrL"))
            startActivity(intent)
        }

        // Instagram Link
        binding.btnInstagram.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/mtanitronix"))
            startActivity(intent)
        }

        // TikTok Link
        binding.btnTikTok.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.tiktok.com/@mtani_electronics"))
            startActivity(intent)
        }

        // Customer opinion submit
        binding.btnSubmitReview.setOnClickListener {
            val review = binding.etCustomerOpinion.text.toString()
            if (review.isNotEmpty()) {
                Toast.makeText(this, "Review submitted! Thank you.", Toast.LENGTH_SHORT).show()
                binding.etCustomerOpinion.text.clear()
            } else {
                Toast.makeText(this, "Please write a review first", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
