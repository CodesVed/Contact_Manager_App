package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.LoginActivity.Companion.KEY1
import com.example.contactmanager.LoginActivity.Companion.KEY2
import com.example.contactmanager.LoginActivity.Companion.KEY3
import com.example.contactmanager.databinding.ActivityLoginBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    internal var db = Firebase.firestore

    companion object{
        const val KEY1 ="com.example.contactmanager.LoginActivity.KEY1"
        const val KEY2 ="com.example.contactmanager.LoginActivity.KEY2"
        const val KEY3 ="com.example.contactmanager.LoginActivity.KEY3"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSignin.setOnClickListener {
            val userId = binding.editSignID.text.toString()

            if (userId.isNotBlank()){
                signin(userId)
                binding.editSignID.text?.clear()
            } else {
                Toast.makeText(this, "Empty ID entered", Toast.LENGTH_SHORT).show()
                binding.editSignID.text?.clear()
            }
        }
    }
}

private fun LoginActivity.signin(userId: String) {
    db.collection("users").document(userId).get().addOnSuccessListener {
        if (it.exists()){
            val name = it.get("name").toString()
            val email = it.get("email").toString()
            val uid = it.get("uid").toString()

            val intent = Intent(this, MainActivity::class.java)

            intent.putExtra(KEY1, name)
            intent.putExtra(KEY2, email)
            intent.putExtra(KEY3, uid)

            startActivity(intent)
        } else {
            Toast.makeText(this, "No such user exists", Toast.LENGTH_SHORT).show()
        }
    }.addOnFailureListener {
        Toast.makeText(this, "Failed Operation", Toast.LENGTH_SHORT).show()
    }
}
