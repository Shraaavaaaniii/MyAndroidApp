package com.example.myfirstapplication;

import android.content.Context;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DatabaseHandlingActivity extends AppCompatActivity {
    Button insertBtn, displayBtn;
    SQLiteDatabase db;
    TextView display;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_database_handling);

        insertBtn = (Button)findViewById(R.id.btnInsert);
        displayBtn = (Button)findViewById(R.id.btnDisplay);
        display = (TextView)findViewById(R.id.displayData);

        try{
            db = openOrCreateDatabase("StudentDB", Context.MODE_PRIVATE, null);
            db.execSQL("create table Student(id integer, name text)");

        }catch(SQLException e){

        }

        insertBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                EditText eroll = (EditText)findViewById(R.id.eRollNo);
                EditText ename = (EditText)findViewById(R.id.eName);
                ContentValues values = new ContentValues();
                values.put("id", eroll.getText().toString());
                values.put("name", ename.getText().toString());

                if((db.insert("Student", null, values)) != -1){
                    Toast.makeText(DatabaseHandlingActivity.this, "Record successfully inserted", Toast.LENGTH_LONG).show();
                }else{
                    Toast.makeText(DatabaseHandlingActivity.this, "Insert Error", Toast.LENGTH_LONG).show();
                }
            }
        });

        displayBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Cursor cursor = db.rawQuery("select * from Student", null);
                cursor.moveToFirst();
                String data = "";
                while(!cursor.isAfterLast()){
                    data = data + cursor.getString(0)+ cursor.getString(1);
                    cursor.moveToNext();
                }

                display.setText(data);
                cursor.close();
            }
        });

    }
}