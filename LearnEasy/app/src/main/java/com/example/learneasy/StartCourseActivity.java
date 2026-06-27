package com.example.learneasy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StartCourseActivity extends AppCompatActivity {

    TextView txtStart, txtStatus, txtLesson;
    Button btnProgress;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start_course);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });

        txtStart = findViewById(R.id.txtStart);
        txtStatus = findViewById(R.id.txtStatus);
        txtLesson = findViewById(R.id.txtLesson);

        btnProgress = findViewById(R.id.btnProgress);

        String courseName = getIntent().getStringExtra("course");

        txtStart.setText(courseName);

        // Start Learning → open new screen
        btnProgress.setOnClickListener(v -> {
            Intent intent = new Intent(StartCourseActivity.this, LessonActivity.class);

            intent.putExtra("course", courseName);
            intent.putExtra("courseIndex", getIntent().getIntExtra("courseIndex", 0));

            startActivity(intent);
        });
    }
}