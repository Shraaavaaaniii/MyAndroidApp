package com.example.myfirstapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;

public class MultiThreadingActivity extends AppCompatActivity {

    BallView ballView;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multi_threading);

        ballView = findViewById(R.id.ballView);
        Button btn = findViewById(R.id.btnBall);

        btn.setOnClickListener(v -> {

            if(count < 5){
                ballView.addBall(count);
                count++;
            }
        });
    }
}