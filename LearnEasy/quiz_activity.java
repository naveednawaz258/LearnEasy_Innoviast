package com.example.learneasy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView txtCourse, txtQuestion;
    RadioGroup radioGroup;
    RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    Button btnNext;

    int questionNumber = 0;
    int score = 0;
    int courseIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtCourse = findViewById(R.id.txtCourse);
        txtQuestion = findViewById(R.id.txtQuestion);

        radioGroup = findViewById(R.id.radioGroup);

        rbOption1 = findViewById(R.id.rbOption1);
        rbOption2 = findViewById(R.id.rbOption2);
        rbOption3 = findViewById(R.id.rbOption3);
        rbOption4 = findViewById(R.id.rbOption4);

        btnNext = findViewById(R.id.btnNext);

        courseIndex = getIntent().getIntExtra("courseIndex", 0);

        txtCourse.setText("Course Quiz");

    }
}