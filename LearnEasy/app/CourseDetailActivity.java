package com.example.learneasy;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailActivity extends AppCompatActivity {

    TextView txtCourse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        txtCourse = findViewById(R.id.txtCourse);

        String courseName = getIntent().getStringExtra("course");

        txtCourse.setText(courseName);
    }
}