package com.example.marmar;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class BedIcuMonitoringActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bed_icu_monitoring);

        Button btnGoIcu = findViewById(R.id.btnGoIcu);
        btnGoIcu.setOnClickListener(v -> {
            Intent intent = new Intent(BedIcuMonitoringActivity.this, GoIcuActivity.class);
            startActivity(intent);
        });
    }
}
