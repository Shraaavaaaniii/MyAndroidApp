package com.example.myfirstapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.io.*;

public class FileHandlingActivity extends AppCompatActivity {

    EditText editText;
    TextView textView;
    Button save, read;
    String filename = "myfile.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_handling);

        editText = findViewById(R.id.editText);
        textView = findViewById(R.id.textView);
        save = findViewById(R.id.saveBtn);
        read = findViewById(R.id.readBtn);

        save.setOnClickListener(v -> {
            try {
                FileOutputStream fos = openFileOutput(filename, MODE_PRIVATE);
                fos.write(editText.getText().toString().getBytes());
                fos.close();
                Toast.makeText(FileHandlingActivity.this,"File Saved",Toast.LENGTH_SHORT).show();
            } catch(Exception e) {
                e.printStackTrace();
            }
        });

        read.setOnClickListener(v -> {
            try {
                FileInputStream fis = openFileInput(filename);
                int c;
                String temp="";
                while((c=fis.read())!=-1){
                    temp = temp + Character.toString((char)c);
                }
                textView.setText(temp);
                fis.close();
            } catch(Exception e) {
                e.printStackTrace();
            }
        });
    }
}