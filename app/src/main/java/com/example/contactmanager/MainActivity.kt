package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val name = intent.getStringExtra(LoginActivity.KEY1)

        binding.txtWelcome.text = "Welcome, $name"

        if (name.isNullOrBlank()){
            binding.txtNullUser.visibility = View.VISIBLE
            binding.layout1.visibility = View.VISIBLE
        } else {
            binding.txtNullUser.visibility = View.GONE
            binding.layout1.visibility = View.GONE
        }

        binding.btnContactList.setOnClickListener {
            intent = Intent(this, ContactListActivity::class.java)
            startActivity(intent)
        }

        binding.btnAddContact.setOnClickListener {
            intent = Intent(this, AddContactActivity::class.java)
            startActivity(intent)
        }

        binding.btnSignup.setOnClickListener {
            intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }

        binding.btnLogin.setOnClickListener {
            intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}