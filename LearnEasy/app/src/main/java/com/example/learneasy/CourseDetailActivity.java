package com.example.learneasy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailActivity extends AppCompatActivity {

    TextView txtCourse, txtDesc;
    Button btnStart;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });

        txtCourse = findViewById(R.id.txtCourse);
        txtDesc = findViewById(R.id.txtDesc);
        btnStart = findViewById(R.id.btnStart);

        String courseName = getIntent().getStringExtra("course");
        String desc = getIntent().getStringExtra("desc");

        if (courseName != null) {
            txtCourse.setText(courseName);
        }
        if (desc != null) {
            txtDesc.setText(desc);
        }
        btnStart.setOnClickListener(v->{
            Intent intent=new Intent(CourseDetailActivity.this, com.example.learneasy.StartCourseActivity.class);
            intent.putExtra("course",courseName);
            startActivity(intent);
        });
    }
}