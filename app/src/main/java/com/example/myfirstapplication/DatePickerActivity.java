package com.example.myfirstapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.widget.Button;
import android.widget.TextView;
import java.util.Calendar;

public class DatePickerActivity extends AppCompatActivity {

    Button btnDate;
    TextView tvDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date_picker);

        btnDate = findViewById(R.id.button12);
        tvDate = findViewById(R.id.textView);

        btnDate.setOnClickListener(v -> {

            Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(
                    DatePickerActivity.this,
                    (view, y, m, d) -> tvDate.setText(d + "/" + (m+1) + "/" + y),
                    year, month, day);

            dpd.show();

        });
    }
}