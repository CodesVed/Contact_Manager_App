package com.example.contactmanager

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivityAddContactBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class AddContactActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddContactBinding
    private var db = Firebase.firestore

    private lateinit var dialogSuccess: Dialog
    private lateinit var dialogFailure: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddContactBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        intent.getStringExtra(LoginActivity.KEY1)
        intent.getStringExtra(LoginActivity.KEY2)
        val uid = intent.getStringExtra(LoginActivity.KEY3)

        dialogSuccess = Dialog(this)
        dialogSuccess.setContentView(R.layout.contact_add_success_dialog)
        dialogSuccess.window?.setBackgroundDrawable(getDrawable(R.drawable.bg_custom_dialog))

        dialogFailure = Dialog(this)
        dialogFailure.setContentView(R.layout.contact_add_failure_dialog)
        dialogFailure.window?.setBackgroundDrawable(getDrawable(R.drawable.bg_custom_dialog))

        val btnOkSuccess = dialogSuccess.findViewById<Button>(R.id.btnOK)
        val btnOkFailure = dialogFailure.findViewById<Button>(R.id.btnOK)

        btnOkSuccess.setOnClickListener {
            dialogSuccess.dismiss()
        }
        btnOkFailure.setOnClickListener {
            dialogSuccess.dismiss()
        }

        binding.btnAdd.setOnClickListener {
            val contactName = binding.editName.text.toString()
            val contactNumber = binding.editPhone.text.toString()
            val contactEmail = binding.editEmail.text.toString()

            if (contactName.isNotBlank() && contactNumber.isNotBlank() && contactEmail.isNotBlank()){
                val userContact = Contacts(contactName, contactEmail, contactNumber)

                db.collection("users").document(uid.toString()).collection("contacts").document().set(userContact).addOnSuccessListener {
                    dialogSuccess.show()

                    binding.editName.text?.clear()
                    binding.editPhone.text?.clear()
                    binding.editEmail.text?.clear()
                }.addOnFailureListener {
                    dialogFailure.show()

                    binding.editName.text?.clear()
                    binding.editPhone.text?.clear()
                    binding.editEmail.text?.clear()
                }
            } else {
                Toast.makeText(this, "Empty Input", Toast.LENGTH_SHORT).show()
            }
        }
    }
}