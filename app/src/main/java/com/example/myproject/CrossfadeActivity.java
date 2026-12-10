package com.example.myproject;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CrossfadeActivity extends AppCompatActivity {

    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crossfade);

        tvStatus = findViewById(R.id.tvStatus);
        Button btnCrossfade = findViewById(R.id.btnCrossfade);

        btnCrossfade.setOnClickListener(v -> startCrossfadeProcess());
    }

    private void startCrossfadeProcess() {
        Toast.makeText(this, "מתחיל Crossfade...", Toast.LENGTH_SHORT).show();

        // שימוש ב-CountDownTimer (דרישה 10) למשך 4 שניות
        new CountDownTimer(4000, 1000) {
            int step = 0;

            @Override
            public void onTick(long millisUntilFinished) {
                step++;
                tvStatus.setText("מבצע מעבר (Fade-in / Fade-out)... שלב " + step);
            }

            @Override
            public void onFinish() {
                tvStatus.setText("השיר החדש מנגן ב-100% ווליום!");
                Toast.makeText(CrossfadeActivity.this, "המעבר הושלם בהצלחה!", Toast.LENGTH_SHORT).show();
            }
        }.start();
    }
}