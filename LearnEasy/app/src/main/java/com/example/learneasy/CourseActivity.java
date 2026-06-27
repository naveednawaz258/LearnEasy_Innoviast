package com.example.learneasy;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class CourseActivity extends AppCompatActivity {

    ListView listView;
    Button btnBack;
    String[] courses = {
            "Java Programming",
            "Android Development",
            "Database Systems",
            "Artificial Intelligence"
    };
    String[] description = {
            "Learn Java basics",
            "Build Android apps using XML",
            "Learn Database Systems",
            "Introduction to AI"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course);

        listView = findViewById(R.id.listCourses);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        courses);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(CourseActivity.this, StartCourseActivity.class);
            intent.putExtra("course", courses[position]);
            intent.putExtra("courseIndex", position);
            startActivity(intent);

        });
    }
}