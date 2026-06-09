package com.example.test

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.google.android.material.textfield.TextInputEditText
import com.loopj.android.http.RequestParams
import org.w3c.dom.Text

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener( findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // extract the user input
        val username = findViewById<TextInputEditText>(R.id.username)
        val email = findViewById<TextInputEditText>(R.id.email)
        val phone = findViewById<TextInputEditText>(R.id.phone)
        val password = findViewById<TextInputEditText>(R.id.password)
        val signup_btn = findViewById<Button>(R.id.signup)

        // set a listener for the button
        signup_btn.setOnClickListener {
            // api endpoint
            val api = "https://fezzim.alwaysdata.net/api/signup"

            val data = RequestParams()
            data.put("username", username.text.toString())
            data.put("email", email.text.toString())
            data.put("phone", phone.text.toString())
            data.put("password", password.text.toString())



            val helper = ApiHelper(applicationContext)
            helper.post(api, params = data)

        }
    }
}