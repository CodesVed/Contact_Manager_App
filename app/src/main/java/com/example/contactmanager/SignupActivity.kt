package com.example.contactmanager

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivitySignupBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import java.util.Objects
import kotlin.math.sign
class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private var db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSignup.setOnClickListener {
            val userName = binding.editName.text.toString()
            val userEmail = binding.editEmail.text.toString()
            val userID = binding.editUID.text.toString()

            val user = Users(userName, userEmail, userID)

            if (userName.isNotBlank() && userEmail.isNotBlank() && userID.isNotBlank()){
                db.collection("users").document(userID).set(user).addOnSuccessListener {
                    Toast.makeText(this, "User Registered", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                }.addOnFailureListener {
                    Toast.makeText(this, "Error registering", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Empty Input", Toast.LENGTH_SHORT).show()
            }

            binding.editName.text?.clear()
            binding.editEmail.text?.clear()
            binding.editUID.text?.clear()
        }

        val fullText = binding.txtRedirectSignin.text.toString()
        val signText = "Sign In"
        val spannableString = SpannableString(fullText)

        val clickableSpan = object: ClickableSpan(){
            override fun onClick(widget: View) {
                val intent = Intent(this@SignupActivity, LoginActivity::class.java)
                startActivity(intent)
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = true
                ds.color =Color.BLUE
            }
        }

        val startIndex = fullText.indexOf(signText)
        val endIndex = startIndex + signText.length

        if (startIndex != -1){
            spannableString.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }

        binding.txtRedirectSignin.text = spannableString
        binding.txtRedirectSignin.movementMethod = LinkMovementMethod.getInstance()
    }
}