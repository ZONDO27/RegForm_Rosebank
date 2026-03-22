package com.example.registrationform

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main);


       // EditText fullname = (EditText) findViewById(R.id.fullname);

        val fullname = findViewById<EditText>(R.id.fullname)

        val name = fullname.text.toString()

        // MaterialButton regbtn = (MaterialButton) findViewById(R.id.signupbtn);

        val regbtn = findViewById<MaterialButton>(R.id.signupbtn)

        regbtn.setOnClickListener {
            Toast.makeText(this, "Full Name is", Toast.LENGTH_SHORT).show()
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}