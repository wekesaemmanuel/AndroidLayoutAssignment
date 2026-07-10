package com.example.project1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtName: EditText
    private lateinit var btnSubmit: Button
    private lateinit var txtFloatingName: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtName = findViewById(R.id.edtName)
        btnSubmit = findViewById(R.id.btnSubmit)
        txtFloatingName = findViewById(R.id.txtFloatingName)

        btnSubmit.setOnClickListener {
            val name = edtName.text.toString().trim()

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
            } else {
                txtFloatingName.text = name
                Toast.makeText(this, "Welcome $name", Toast.LENGTH_SHORT).show()
            }
        }
    }
}