package com.example.test

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.google.android.material.textfield.TextInputEditText
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // retrieves the product name and cost
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)
        // find the name and cost views and replace the values
        val txtName : TextView = findViewById(R.id.ProductName)
        val txtCost : TextView = findViewById(R.id.txtProductCost)

        // update the values passed via the intent
        txtName.text = name
        txtCost.text = "Ksh. $cost"

        // find the pay button
        val btnPay : Button = findViewById(R.id.pay)

        // find the phone number
        val edtPhone : TextInputEditText = findViewById(R.id.phone)

       // set onclick listener
        btnPay.setOnClickListener {
            // set api endpoint
            val api = "https://fezzim.alwaysdata.net/api/make_payment"

            // phone number get
            val phone = edtPhone.text.toString().trim()

            // create dta object using requestparams and put phone and cost as key-value pairs
            val data = RequestParams()

            data.put("amount", cost)
            data.put("phone", phone)

            // post values to api
            // create api helper
            val helper = ApiHelper(applicationContext)
            helper.post(api, data)
        }
    }
}