package com.example.learneasy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView txtCourse, txtQuestion;
    RadioGroup radioGroup;
    RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    Button btnNext, btnBack;

    int questionNumber = 0;
    int score = 0;
    int courseIndex;
    String[] questions;
    String[][] options;
    int[] answers;
    String[][] allQuestions = {

            // Java
            {
                    "What is Java?",
                    "Which keyword declares an integer variable?",
                    "Which OOP concept allows code reuse?",
                    "Which method is the entry point of Java?",
                    "Java is maintained by?"
            },

            // Android
            {
                    "Who developed Android?",
                    "Which language is used for Android UI?",
                    "What is an Activity?",
                    "What is an Intent used for?",
                    "Android apps are declared in?"
            },

            // Database
            {
                    "What does DBMS stand for?",
                    "Which language is used for databases?",
                    "Rows and columns form a?",
                    "Which JOIN returns matching records?",
                    "Which key uniquely identifies a record?"
            },

            // AI
            {
                    "What does AI stand for?",
                    "Machine Learning is a part of?",
                    "Which algorithm is used in AI?",
                    "Neural Networks are inspired by?",
                    "ChatGPT is an example of?"
            }
    };
    String[][][] allOptions = {

            // Java
            {
                    {"Programming Language", "Database", "Browser", "Operating System"},
                    {"int", "float", "String", "char"},
                    {"Inheritance", "Loop", "Array", "Variable"},
                    {"main()", "start()", "run()", "init()"},
                    {"Oracle", "Microsoft", "Google", "Apple"}
            },

            // Android
            {
                    {"Google", "Microsoft", "Apple", "Oracle"},
                    {"XML", "HTML", "CSS", "Python"},
                    {"A Screen", "A Database", "A Button", "A File"},
                    {"Move between Activities", "Store Data", "Delete Files", "Play Music"},
                    {"AndroidManifest.xml", "index.html", "style.css", "config.txt"}
            },

            // Database
            {
                    {"Database Management System", "Data Backup System", "Digital Management System", "Database Machine Service"},
                    {"SQL", "HTML", "Java", "XML"},
                    {"Table", "Array", "Class", "Method"},
                    {"INNER JOIN", "FOR LOOP", "IF", "SELECT"},
                    {"Primary Key", "Foreign Key", "Candidate Key", "Alternate Key"}
            },

            // Artificial Intelligence
            {
                    {"Artificial Intelligence", "Automatic Internet", "Artificial Internet", "Advanced Intelligence"},
                    {"Artificial Intelligence", "Database", "Networking", "Operating System"},
                    {"Decision Tree", "Bubble Sort", "Linear Search", "Stack"},
                    {"Human Brain", "CPU", "Database", "Monitor"},
                    {"AI Chatbot", "Compiler", "Browser", "Calculator"}
            }

    };
    int[][] allAnswers = {

            {0, 0, 0, 0, 0},   // Java
            {0, 0, 0, 0, 0},   // Android
            {0, 0, 0, 0, 0},   // Database
            {0, 0, 0, 0, 0}    // AI

    };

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
        btnBack = findViewById(R.id.btnBack);

        courseIndex = getIntent().getIntExtra("courseIndex", 0);
        questions = allQuestions[courseIndex];
        options = allOptions[courseIndex];
        answers = allAnswers[courseIndex];

        txtCourse.setText("Course Quiz");
        showQuestion();
        btnNext.setOnClickListener(v -> {

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }


            int selectedAnswer = 0;

            if (selectedId == R.id.rbOption1) selectedAnswer = 0;
            else if (selectedId == R.id.rbOption2) selectedAnswer = 1;
            else if (selectedId == R.id.rbOption3) selectedAnswer = 2;
            else if (selectedId == R.id.rbOption4) selectedAnswer = 3;

            if (selectedAnswer == answers[questionNumber]) {
                score++;
            }

            // move to next question
            questionNumber++;

            if (questionNumber < questions.length) {
                showQuestion();
            } else {

                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("score", score);
                intent.putExtra("total", questions.length);
                startActivity(intent);
                finish();
            }
        });
        btnBack.setOnClickListener(v -> {
            finish();
        });

    }
    private void showQuestion() {

        txtCourse.setText("Question " + (questionNumber + 1) + " of " + questions.length);

        txtQuestion.setText(questions[questionNumber]);

        rbOption1.setText(options[questionNumber][0]);
        rbOption2.setText(options[questionNumber][1]);
        rbOption3.setText(options[questionNumber][2]);
        rbOption4.setText(options[questionNumber][3]);

        radioGroup.clearCheck();
        if (questionNumber == questions.length - 1) {
            btnNext.setText("Finish Quiz");
        } else {
            btnNext.setText("Next");
        }
    }
}