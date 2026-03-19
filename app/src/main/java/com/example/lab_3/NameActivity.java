package com.example.lab_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NameActivity extends AppCompatActivity {

    TextView textViewWelcome;
    Button buttonThankYou;
    Button buttonDontCallMe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_name);

        textViewWelcome = findViewById(R.id.textViewWelcome);
        buttonThankYou = findViewById(R.id.buttonThankYou);
        buttonDontCallMe = findViewById(R.id.buttonDontCallMe);


        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        textViewWelcome.setText("Welcome " + name + "!");

        // Thank You click
        buttonThankYou.setOnClickListener(v -> {
            setResult(1);
            finish();
        });

        // Don't call me click
        buttonDontCallMe.setOnClickListener(v -> {
            setResult(0);
            finish();
        });
    }
}