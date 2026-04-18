package com.example.financeapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ეს ნაწილი ეკრანზე თავდაპირველად ტვირთავს პირველ ფრაგმენტს (InputFragment)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.nt_fragment_container, InputFragment())
                .commit()
        }
    }
}