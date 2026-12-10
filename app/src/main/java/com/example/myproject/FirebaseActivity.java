package com.example.myproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FirebaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_firebase);

        Button btnFirebase = findViewById(R.id.btnFirebase);

        btnFirebase.setOnClickListener(v -> {
            Toast.makeText(this, "מתחבר לענן Firebase לשליפת פלייליסטים...", Toast.LENGTH_SHORT).show();
            // כאן יוגדר בעתיד חיבור ל-Firebase SDK
        });
    }
}