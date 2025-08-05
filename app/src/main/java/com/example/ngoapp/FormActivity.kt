package com.example.ngoapp

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import android.widget.Button
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

class FormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge layout
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContentView(R.layout.activity_form)

        // Apply insets to avoid overlapping status/nav bars
        val rootView = findViewById<View>(R.id.form_root)
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(
                top = systemBars.top,
                bottom = systemBars.bottom
            )
            insets
        }

        val nameField = findViewById<EditText>(R.id.editName)
        val contactField = findViewById<EditText>(R.id.editContact)
        val cityField = findViewById<EditText>(R.id.editCity)
        val submitBtn = findViewById<Button>(R.id.btnSubmit)
val back =findViewById<ImageView>(R.id.topAppBar)
        submitBtn.setOnClickListener {
            val name = nameField.text.toString()
            val contact = contactField.text.toString()
            val city = cityField.text.toString()

            if (name.isNotEmpty() && contact.isNotEmpty() && city.isNotEmpty()) {
                Toast.makeText(this, "Thank you for volunteering!", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
        back.setOnClickListener {
            finish()
        }
    }
}
