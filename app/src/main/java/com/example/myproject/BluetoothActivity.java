package com.example.myproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BluetoothActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth);

        Button btnBluetooth = findViewById(R.id.btnBluetooth);

        btnBluetooth.setOnClickListener(v -> {
            Toast.makeText(this, "סורק התקני Bluetooth מחוברים...", Toast.LENGTH_SHORT).show();
            // כאן יוגדר בעתיד הקישור ל-BluetoothAdapter
        });
    }
}