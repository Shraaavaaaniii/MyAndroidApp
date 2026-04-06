package com.example.myfirstapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import android.view.View;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.ToggleButton;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;



public class RatingBarActivity extends AppCompatActivity {
    RatingBar r;
    Button b, btnStart, btnDialog;
    ProgressBar horizontalProgress, circularProgress;
    int progress = 0;
    Handler handler = new Handler();
    Spinner spinner;
    ToggleButton toggleButton;


    String[] items = {"Apple", "Banana", "Mango", "Orange"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rating_bar);
        r = (RatingBar)findViewById(R.id.ratingBar);
        b = (Button)findViewById(R.id.button4);

        b.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View arg0){
                String rating = String.valueOf(r.getRating());
                Toast.makeText(getApplicationContext(), rating, Toast.LENGTH_LONG).show();
            }

        });

        circularProgress = findViewById(R.id.circularProgress);
        horizontalProgress = findViewById(R.id.horizontalProgress);
        btnStart = findViewById(R.id.btnStart);
        btnDialog = findViewById(R.id.btnDialog);

        spinner = findViewById(R.id.spinner);
        toggleButton = findViewById(R.id.toggleButton);

        // Start Progress Button
        btnStart.setOnClickListener(v -> {
            circularProgress.setVisibility(View.VISIBLE);
            horizontalProgress.setVisibility(View.VISIBLE);
            progress = 0;

            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    progress += 10;
                    horizontalProgress.setProgress(progress);

                    if (progress < 100) {
                        handler.postDelayed(this, 500);
                    } else {
                        circularProgress.setVisibility(View.GONE);
                    }
                }
            }, 500);
        });

        // Alert Dialog Button
        btnDialog.setOnClickListener(v -> showAlertDialog());

        spinner = findViewById(R.id.spinner);
        toggleButton = findViewById(R.id.toggleButton);

        // Spinner Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        // Spinner Item Selected Listener
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = items[position];
                Toast.makeText(RatingBarActivity.this,
                        "Selected: " + selectedItem,
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // ToggleButton Listener
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(RatingBarActivity.this,
                        "Toggle is ON",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(RatingBarActivity.this,
                        "Toggle is OFF",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Alert");
        builder.setMessage("This is an Alert Dialog example");
        builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}