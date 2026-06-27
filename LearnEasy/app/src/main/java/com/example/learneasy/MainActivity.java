package com.example.learneasy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnStart, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(v -> {
            Intent intent =
                    new Intent(MainActivity.this,
                            CourseActivity.class);

            startActivity(intent);
        });
        btnProfile = findViewById(R.id.btnProfile);

        btnProfile.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, ProgressActivity.class);
            startActivity(intent);

        });
    }
}