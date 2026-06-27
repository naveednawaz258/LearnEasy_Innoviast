package com.example.learneasy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.view.View;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class LessonActivity extends AppCompatActivity {
    int courseIndex;

    TextView txtHeading, txtLesson;
    Button btnNext, btnBack, btnScreenBack, btnQuiz;

    int lessonNumber = 1;

    String courseName;

    String[][] courseLessons = {
            // Java Programming
            {
                    "Java Lesson 1: Introduction to Java",
                    "Java Lesson 2: Variables and Data Types",
                    "Java Lesson 3: OOP Concepts",
                    "Java Lesson 4: Methods and Classes",
                    "Java Lesson 5: Final Project Basics"
            },

            // Android Development
            {
                    "Android Lesson 1: Introduction to Android",
                    "Android Lesson 2: XML Layouts",
                    "Android Lesson 3: Activities",
                    "Android Lesson 4: Intents",
                    "Android Lesson 5: Simple App Project"
            },

            // Database Systems
            {
                    "DB Lesson 1: Introduction to Databases",
                    "DB Lesson 2: SQL Basics",
                    "DB Lesson 3: Tables and Queries",
                    "DB Lesson 4: Joins",
                    "DB Lesson 5: Mini Project"
            },

            // AI
            {
                    "AI Lesson 1: Introduction to AI",
                    "AI Lesson 2: Machine Learning Basics",
                    "AI Lesson 3: Algorithms",
                    "AI Lesson 4: Neural Networks",
                    "AI Lesson 5: AI Project Idea"
            }
    };
    String[][] lessonContent = {

            // Java Programming
            {
                    "Definition:\n" +
                            "Java is a high-level, object-oriented programming language developed by Sun Microsystems and now maintained by Oracle.\n\n" +

                            "Key Features:\n" +
                            "• Platform Independent\n" +
                            "• Object-Oriented\n" +
                            "• Secure\n" +
                            "• Robust\n" +
                            "• Portable\n\n" +

                            "Applications:\n" +
                            "• Android Apps\n" +
                            "• Desktop Applications\n" +
                            "• Web Applications\n" +
                            "• Enterprise Software",

                    "Variables:\n" +
                            "A variable is a named memory location used to store data.\n\n" +

                            "Common Data Types:\n" +
                            "• int\n" +
                            "• double\n" +
                            "• float\n" +
                            "• char\n" +
                            "• boolean\n" +
                            "• String\n\n" +

                            "Example:\n" +
                            "int age = 20;\n" +
                            "String name = \"Ali\";",

                    "Object-Oriented Programming (OOP):\n\n" +

                            "Main Concepts:\n" +
                            "• Class\n" +
                            "• Object\n" +
                            "• Encapsulation\n" +
                            "• Inheritance\n" +
                            "• Polymorphism\n" +
                            "• Abstraction\n\n" +

                            "Advantages:\n" +
                            "• Code Reusability\n" +
                            "• Easy Maintenance\n" +
                            "• Better Security",

                    "Classes and Methods:\n\n" +

                            "Class:\n" +
                            "A class is a blueprint used to create objects.\n\n" +

                            "Method:\n" +
                            "A method performs a specific task.\n\n" +

                            "Benefits:\n" +
                            "• Reusable Code\n" +
                            "• Better Program Structure\n" +
                            "• Easy Testing",

                    "Mini Java Project:\n\n" +

                            "A simple Java project combines:\n" +
                            "• Variables\n" +
                            "• Methods\n" +
                            "• Classes\n" +
                            "• Objects\n" +
                            "• User Input\n\n" +

                            "Example Projects:\n" +
                            "• Student Management System\n" +
                            "• Calculator\n" +
                            "• Library Management System"
            },

            // Android Development
            {
                    "Definition:\n" +
                            "Android is a mobile operating system developed by Google. It is used to build applications for smartphones, tablets, smart TVs, and wearable devices.\n\n" +

                            "Features:\n" +
                            "• Open Source\n" +
                            "• User-Friendly\n" +
                            "• Supports Multiple Devices\n" +
                            "• Large App Ecosystem\n\n" +

                            "Applications:\n" +
                            "• Mobile Apps\n" +
                            "• Smart TV Apps\n" +
                            "• Smart Watch Apps",

                    "XML Layouts:\n\n" +

                            "XML (Extensible Markup Language) is used to design the user interface of Android applications.\n\n" +

                            "Common UI Components:\n" +
                            "• TextView\n" +
                            "• EditText\n" +
                            "• Button\n" +
                            "• ImageView\n" +
                            "• ListView\n\n" +

                            "Layouts:\n" +
                            "• LinearLayout\n" +
                            "• RelativeLayout\n" +
                            "• ConstraintLayout",

                    "Activities:\n\n" +

                            "An Activity represents a single screen in an Android application.\n\n" +

                            "Activity Life Cycle:\n" +
                            "• onCreate()\n" +
                            "• onStart()\n" +
                            "• onResume()\n" +
                            "• onPause()\n" +
                            "• onStop()\n" +
                            "• onDestroy()\n\n" +

                            "Every Android app contains one or more activities.",

                    "Intents:\n\n" +

                            "An Intent is used to move from one Activity to another and to pass data between screens.\n\n" +

                            "Types of Intents:\n" +
                            "• Explicit Intent\n" +
                            "• Implicit Intent\n\n" +

                            "Example:\n" +
                            "Passing a course name from one activity to another.",

                    "Mini Android Project:\n\n" +

                            "To create a simple Android application you need:\n" +
                            "• XML Layouts\n" +
                            "• Java Code\n" +
                            "• Activities\n" +
                            "• Intents\n" +
                            "• AndroidManifest.xml\n\n" +

                            "Example Projects:\n" +
                            "• LearnEasy App\n" +
                            "• Calculator\n" +
                            "• Student Portal\n" +
                            "• Notes App"
            },

            // Database Systems
            {
                    "Definition:\n" +
                            "A database is an organized collection of data that can be stored, managed, and retrieved efficiently. A Database Management System (DBMS) is software used to manage databases.\n\n" +

                            "Advantages:\n" +
                            "• Organized Data Storage\n" +
                            "• Fast Data Retrieval\n" +
                            "• Data Security\n" +
                            "• Data Sharing\n" +
                            "• Backup and Recovery",

                    "SQL (Structured Query Language):\n\n" +

                            "SQL is the standard language used to communicate with databases.\n\n" +

                            "Common SQL Commands:\n" +
                            "• SELECT - Retrieve data\n" +
                            "• INSERT - Add new records\n" +
                            "• UPDATE - Modify existing records\n" +
                            "• DELETE - Remove records\n" +
                            "• CREATE - Create tables and databases",

                    "Tables and Queries:\n\n" +

                            "A table stores information in rows and columns.\n\n" +

                            "Important Terms:\n" +
                            "• Row (Record)\n" +
                            "• Column (Field)\n" +
                            "• Primary Key\n" +
                            "• Foreign Key\n\n" +

                            "Queries are used to search, filter, and organize data stored in tables.",

                    "Joins:\n\n" +

                            "Joins combine data from two or more related tables.\n\n" +

                            "Types of Joins:\n" +
                            "• INNER JOIN\n" +
                            "• LEFT JOIN\n" +
                            "• RIGHT JOIN\n" +
                            "• FULL JOIN\n\n" +

                            "Joins help retrieve related information from multiple tables.",

                    "Mini Database Project:\n\n" +

                            "A simple database project includes:\n" +
                            "• Creating a Database\n" +
                            "• Creating Tables\n" +
                            "• Inserting Records\n" +
                            "• Writing SQL Queries\n" +
                            "• Generating Reports\n\n" +

                            "Example Projects:\n" +
                            "• Library Management System\n" +
                            "• Student Record System\n" +
                            "• Hospital Management System\n" +
                            "• Inventory Management System"
            },

            // Artificial Intelligence
            {
                    "Definition:\n" +
                            "Artificial Intelligence (AI) is a branch of computer science that enables machines to perform tasks that normally require human intelligence.\n\n" +

                            "Goals of AI:\n" +
                            "• Learning\n" +
                            "• Reasoning\n" +
                            "• Problem Solving\n" +
                            "• Decision Making\n" +
                            "• Understanding Natural Language\n\n" +

                            "Applications:\n" +
                            "• Virtual Assistants\n" +
                            "• Self-Driving Cars\n" +
                            "• Medical Diagnosis\n" +
                            "• Robotics",

                    "Machine Learning:\n\n" +

                            "Machine Learning (ML) is a subset of AI that allows computers to learn from data without being explicitly programmed.\n\n" +

                            "Types of Machine Learning:\n" +
                            "• Supervised Learning\n" +
                            "• Unsupervised Learning\n" +
                            "• Reinforcement Learning\n\n" +

                            "Examples:\n" +
                            "• Email Spam Detection\n" +
                            "• Movie Recommendations\n" +
                            "• Face Recognition",

                    "AI Algorithms:\n\n" +

                            "Algorithms are step-by-step procedures used to solve problems and make predictions.\n\n" +

                            "Popular AI Algorithms:\n" +
                            "• Decision Tree\n" +
                            "• K-Nearest Neighbors (KNN)\n" +
                            "• Naive Bayes\n" +
                            "• Support Vector Machine (SVM)\n\n" +

                            "Each algorithm is suitable for different types of problems.",

                    "Neural Networks:\n\n" +

                            "Neural Networks are inspired by the structure of the human brain and are widely used in deep learning.\n\n" +

                            "Applications:\n" +
                            "• Image Recognition\n" +
                            "• Speech Recognition\n" +
                            "• Language Translation\n" +
                            "• Chatbots\n\n" +

                            "Deep learning models contain multiple hidden layers that improve learning accuracy.",

                    "AI Project Ideas:\n\n" +

                            "A simple AI project usually involves:\n" +
                            "• Collecting Data\n" +
                            "• Training a Model\n" +
                            "• Testing the Model\n" +
                            "• Evaluating Accuracy\n\n" +

                            "Example Projects:\n" +
                            "• Chatbot\n" +
                            "• Recommendation System\n" +
                            "• Handwritten Digit Recognition\n" +
                            "• Face Detection System"
            },
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);
        courseIndex = getIntent().getIntExtra("courseIndex", 0);
        SharedPreferences prefs = getSharedPreferences("LearnEasy", MODE_PRIVATE);
        lessonNumber = prefs.getInt("course_" + courseIndex, 1);


        txtHeading = findViewById(R.id.txtHeading);
        txtLesson = findViewById(R.id.txtLesson);
        btnNext = findViewById(R.id.btnNext);
        btnQuiz = findViewById(R.id.btnQuiz);
        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(LessonActivity.this, QuizActivity.class);
            intent.putExtra("courseIndex", courseIndex);
            SharedPreferences.Editor editor = prefs.edit();

            int lessonsCompleted = prefs.getInt("lessonsCompleted", 0);
            editor.putInt("lessonsCompleted", lessonsCompleted + 5);

            editor.apply();
            startActivity(intent);
        });
        btnBack = findViewById(R.id.btnBack);
        btnScreenBack = findViewById(R.id.btnScreenBack);

        btnScreenBack.setOnClickListener(v -> {
            finish();
        });

        courseName = getIntent().getStringExtra("course");

        showLesson();

        btnNext.setOnClickListener(v -> {
            if (lessonNumber < 5) {
                lessonNumber++;

                SharedPreferences.Editor editor = prefs.edit();

                editor.putInt("course_" + courseIndex, lessonNumber);
                editor.apply();

                showLesson();
            } else {

                SharedPreferences.Editor editor = prefs.edit();

                editor.putInt("course_" + courseIndex, 1);
                editor.apply();

                Intent intent = new Intent(LessonActivity.this, CourseActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }

        });

        btnBack.setOnClickListener(v -> {
            if (lessonNumber > 1) {
                lessonNumber--;
                showLesson();
            } else {
                Toast.makeText(this, "This is the first lesson", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showLesson() {

        txtHeading.setText(courseLessons[courseIndex][lessonNumber - 1]);
        txtLesson.setText(lessonContent[courseIndex][lessonNumber - 1]);

        // Hide Previous button on Lesson 1
        if (lessonNumber == 1) {
            btnBack.setVisibility(Button.GONE);
        } else {
            btnBack.setVisibility(Button.VISIBLE);
        }

        // Hide Next button on the last lesson
        if (lessonNumber == 5) {

            btnNext.setText("Finish Course");
            btnQuiz.setVisibility(View.VISIBLE);

        } else {

            btnNext.setText("Next Lesson");
            btnQuiz.setVisibility(View.GONE);

        }
    }
}