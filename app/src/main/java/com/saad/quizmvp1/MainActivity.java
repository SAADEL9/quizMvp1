package com.saad.quizmvp1;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private TextView tvQuestion, tvScore;
    private Button btn1, btn2, btn3, btn4, btnNext;
    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private String correctAnswer;
    private boolean isAnswered = false;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        mAuth = FirebaseAuth.getInstance();
        if (mAuth.getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btnNext = findViewById(R.id.btnNext);

        db = FirebaseFirestore.getInstance();
        questionList = new ArrayList<>();

        loadQuestions();

        btn1.setOnClickListener(v -> checkAnswer(btn1));
        btn2.setOnClickListener(v -> checkAnswer(btn2));
        btn3.setOnClickListener(v -> checkAnswer(btn3));
        btn4.setOnClickListener(v -> checkAnswer(btn4));

        btnNext.setOnClickListener(v -> {
            currentQuestionIndex++;
            if (currentQuestionIndex < questionList.size()) {
                displayQuestion();
            } else {
                navigateToScorePage();
            }
        });
        
        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void loadQuestions() {
        db.collection("question")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        questionList.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Question q = document.toObject(Question.class);
                            questionList.add(q);
                        }
                        if (!questionList.isEmpty()) {
                            displayQuestion();
                        } else {
                            tvQuestion.setText("No questions found.");
                        }
                    } else {
                        Log.e(TAG, "Error getting documents: ", task.getException());
                    }
                });
    }

    private void displayQuestion() {
        isAnswered = false;
        resetButtonColors();
        btnNext.setVisibility(View.GONE);

        Question q = questionList.get(currentQuestionIndex);
        tvQuestion.setText(q.getQuestion());
        btn1.setText(q.getChoix1());
        btn2.setText(q.getChoix2());
        btn3.setText(q.getChoix3());
        btn4.setText(q.getChoix4());
        correctAnswer = q.getReponse();
        
        tvScore.setText("Score: " + score);
    }

    private void checkAnswer(Button selectedBtn) {
        if (isAnswered) return;
        isAnswered = true;

        if (selectedBtn.getText().toString().equals(correctAnswer)) {
            selectedBtn.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.correct_green)));
            score++;
        } else {
            selectedBtn.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.wrong_red)));
            highlightCorrectAnswer();
        }
        btnNext.setVisibility(View.VISIBLE);
        tvScore.setText("Score: " + score);
    }

    private void highlightCorrectAnswer() {
        if (btn1.getText().toString().equals(correctAnswer)) btn1.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.correct_green)));
        else if (btn2.getText().toString().equals(correctAnswer)) btn2.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.correct_green)));
        else if (btn3.getText().toString().equals(correctAnswer)) btn3.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.correct_green)));
        else if (btn4.getText().toString().equals(correctAnswer)) btn4.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.correct_green)));
    }

    private void resetButtonColors() {
        ColorStateList defaultTint = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.colorPrimary));
        btn1.setBackgroundTintList(defaultTint);
        btn2.setBackgroundTintList(defaultTint);
        btn3.setBackgroundTintList(defaultTint);
        btn4.setBackgroundTintList(defaultTint);
    }

    private void navigateToScorePage() {
        Intent intent = new Intent(MainActivity.this, ScoreActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("total", questionList.size());
        startActivity(intent);
        finish();
    }
}
