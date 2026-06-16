package com.example.mad_assignement2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

            TextView tvName;
            TextView tvEmail;
            TextView tvMobile;

            tvName = findViewById(R.id.tvName);
            tvEmail = findViewById(R.id.tvEmail);
            tvMobile = findViewById(R.id.tvMobile);

            String name =
                    getIntent().getStringExtra("name");

            String email =
                    getIntent().getStringExtra("email");

            String mobile =
                    getIntent().getStringExtra("mobile");

            tvName.setText("Name : " + name);

            tvEmail.setText("Email : " + email);

            tvMobile.setText("Mobile : " + mobile);

        }
    }
