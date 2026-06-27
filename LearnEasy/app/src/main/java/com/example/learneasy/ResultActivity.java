package com.example.learneasy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView txtResult, txtScore, txtDetails;
    Button btnCourses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        SharedPreferences prefs = getSharedPreferences("LearnEasy", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        int quizzesCompleted = prefs.getInt("quizzesCompleted", 0);
        editor.putInt("quizzesCompleted", quizzesCompleted + 1);

        editor.apply();

        txtResult = findViewById(R.id.txtResult);
        txtScore = findViewById(R.id.txtScore);
        txtDetails = findViewById(R.id.txtDetails);
        btnCourses = findViewById(R.id.btnCourses);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 5);

        int wrong = total - score;

        txtScore.setText("Score: " + score + " / " + total);

        txtDetails.setText("Correct: " + score + "\nIncorrect: " + wrong);

        if (score >= 4) {
            txtResult.setText("🎉 Excellent!");
        } else if (score >= 2) {
            txtResult.setText("👍 Good Job!");
        } else {
            txtResult.setText("📚 Keep Practicing!");
        }

        btnCourses.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, CourseActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}