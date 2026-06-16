package com.example.mad_assignement2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lesson1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lesson1);


        EditText txtName;
        Button btnShow;

        txtName = findViewById(R.id.txtName);
        btnShow = findViewById(R.id.btnShow);

        btnShow.setOnClickListener(v -> {

            String name = txtName.getText().toString();

            Toast.makeText(
                    Lesson1Activity.this,
                    "Hello " + name,
                    Toast.LENGTH_SHORT
            ).show();

        });

    }
}