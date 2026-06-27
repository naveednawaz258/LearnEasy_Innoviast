package com.example.learneasy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity {

    TextView txtTitle, txtLessons, txtQuiz;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        txtTitle = findViewById(R.id.txtTitle);
        txtLessons = findViewById(R.id.txtLessons);
        txtQuiz = findViewById(R.id.txtQuiz);
        btnBack = findViewById(R.id.btnBack);

        txtTitle.setText("My Progress");

        SharedPreferences prefs = getSharedPreferences("LearnEasy", MODE_PRIVATE);

        int lessonsCompleted = prefs.getInt("lessonsCompleted", 0);
        int quizzesCompleted = prefs.getInt("quizzesCompleted", 0);

        txtLessons.setText("Lessons Completed: " + lessonsCompleted);
        txtQuiz.setText("Quizzes Completed: " + quizzesCompleted);

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(ProgressActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}