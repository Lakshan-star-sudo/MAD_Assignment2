package com.example.mad_assignement2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Lesson2Activity extends AppCompatActivity {

    EditText txtName, txtEmail, txtMobile;
    Button btnSubmit, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lesson2);

        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);
        txtMobile = findViewById(R.id.txtMobile);

        btnSubmit = findViewById(R.id.btnSubmit);
        btnClear = findViewById(R.id.btnClear);

        // Clear Button
        btnClear.setOnClickListener(v -> {
            txtName.setText("");
            txtEmail.setText("");
            txtMobile.setText("");
        });

        // Submit Button
        btnSubmit.setOnClickListener(v -> {

            String name = txtName.getText().toString();
            String email = txtEmail.getText().toString();
            String mobile = txtMobile.getText().toString();

            if (name.isEmpty()) {
                txtName.setError("Enter Name");
                return;
            }

            if (email.isEmpty()) {
                txtEmail.setError("Enter Email");
                return;
            }

            if (mobile.isEmpty()) {
                txtMobile.setError("Enter Mobile");
                return;
            }

            Intent intent = new Intent(
                    Lesson2Activity.this,
                    ResultActivity.class);

            intent.putExtra("name", name);
            intent.putExtra("email", email);
            intent.putExtra("mobile", mobile);

            startActivity(intent);
        });
    }
}