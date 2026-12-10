package com.example.myproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ServiceDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service);

        Button btnStartService = findViewById(R.id.btnStartService);

        btnStartService.setOnClickListener(v -> {
            Toast.makeText(this, "הפעלת Foreground Service: הנגן ימשיך לפעול גם שהמסך כבוי", Toast.LENGTH_LONG).show();
            // בהמשך תפעלי כאן את ה-Service האמיתי עם Intent
        });
    }
}
