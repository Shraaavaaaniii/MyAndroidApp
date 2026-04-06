package com.example.myfirstapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;
import android.os.Bundle;

public class LayoutActivity extends AppCompatActivity {
    TextView txtLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_layout);

        txtLayout = findViewById(R.id.txtLayout);

        String layoutType = getIntent().getStringExtra("layoutType");
        txtLayout.setText("Selected Layout: " + layoutType);
    }
}