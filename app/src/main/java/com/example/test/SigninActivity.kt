package com.example.test

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.google.android.material.textfield.TextInputEditText
import com.loopj.android.http.RequestParams


class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // access the views from the layout file by their ids
        val email = findViewById<TextInputEditTextEditText>(R.id.email)
        val password = findViewById<TextInputEditText>(R.id.password)

        val signinBtn = findViewById<Button>(R.id.signin)

        // set a listener to the button clicks
        signinBtn.setOnClickListener {
            // API endpoint
            val api = "https://fezzim.alwaysdata.net/api/signin"

            // create an object to store user input data before submission
            val data = RequestParams()

            // add user data inside the data
            data.put("email", email.text.toString().trim())
            data.put("password", password.text.toString().trim())

            // create an object of the class Apihelper to allow access to API
            val helper = ApiHelper(applicationContext)

            // post the data to the api
            helper.post(api, params = data)

        }

    }
}