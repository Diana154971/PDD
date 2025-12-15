package com.example.pdd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    private Button option1, option2, option3, option4;
    private boolean correctAnswerSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        option1 = findViewById(R.id.button2);
        option2 = findViewById(R.id.button3);
        option3 = findViewById(R.id.button4);
        option4 = findViewById(R.id.button5);

        option1.setOnClickListener(this::monkey1Clicked);
        option2.setOnClickListener(this::monkey2Clicked);
        option3.setOnClickListener(this::thirdAssertionClicked);
        option4.setOnClickListener(this::fourthAssertionClicked);
    }

    public void monkey1Clicked(View view) {
        showToast("Первое утверждение НЕ ВЕРНО");
        changeButtonColor(option1, false);
    }

    public void monkey2Clicked(View view) {
        showToast("Второе утверждение НЕ ВЕРНО");
        changeButtonColor(option2, false);
    }

    public void thirdAssertionClicked(View view) {
        showToast("Третье утверждение ВЕРНО");
        changeButtonColor(option3, true);
        correctAnswerSelected = true;
        option3.postDelayed(this::goToNextActivity, 1000);
    }

    public void fourthAssertionClicked(View view) {
        showToast("Четвертое утверждение НЕ ВЕРНО");
        changeButtonColor(option4, false);
    }

    private void goToNextActivity() {
        Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
        startActivity(intent);
        finish();
    }

    public void button2(View view) {
    }

    public void buttonClicked(View view) {
    }

    private void showToast(String message) {
        Toast.makeText(MainActivity3.this, message, Toast.LENGTH_SHORT).show();
    }

    private void changeButtonColor(Button button, boolean isCorrect) {
        resetButtonColors();

        if (isCorrect) {
            button.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
        } else {
            button.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
        }
    }

    private void resetButtonColors() {
        int defaultColor = getResources().getColor(android.R.color.darker_gray);

        option1.setBackgroundColor(defaultColor);
        option2.setBackgroundColor(defaultColor);
        option3.setBackgroundColor(defaultColor);
        option4.setBackgroundColor(defaultColor);
    }
}