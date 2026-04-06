package com.example.myfirstapplication;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCall, btnSms ,btnNetwork, btnLayouts, btnRating, btnSeekBar, btnCamera, btnDatePicker, btnFileHandling, btnMenu, btnNotification, btnMultiThreading, btnDatabase;
    ListView listView;

    String[] layouts = {"Linear Layout", "Relative Layout", "Table Layout", "Frame Layout"};

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCall = findViewById(R.id.btnCall);
        btnSms = findViewById(R.id.btnSms);
        btnNetwork = findViewById(R.id.btnNetwork);
        btnLayouts = findViewById(R.id.btnLayouts);
        listView = findViewById(R.id.listView);
        btnRating = findViewById(R.id.btnRating);
        btnSeekBar = findViewById(R.id.seekBar);
        btnCamera = findViewById(R.id.camera);
        btnDatePicker = findViewById(R.id.date);
        btnFileHandling = findViewById(R.id.fileHandling);
        btnMenu = findViewById(R.id.btnMenu);
        btnNotification = findViewById(R.id.btnNotification);
        btnMultiThreading = findViewById(R.id.btnMultiThreading);
        btnDatabase = findViewById(R.id.btnDatabase);

        // Call
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:1234567890"));
            startActivity(intent);
        });

        // SMS
        btnSms.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:234567890"));
            intent.putExtra("sms_body","Hello from implicit intent");
            startActivity(intent);
        });

        // Network settings
        btnNetwork.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_WIRELESS_SETTINGS);
            startActivity(intent);
        });

        // ListView adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, layouts);
        listView.setAdapter(adapter);
        btnLayouts.setOnClickListener(v -> listView.setVisibility(View.VISIBLE));
        listView.setOnItemClickListener((parent, view, position, id) -> {
            if(layouts[position].equals("Linear Layout")){
                startActivity(new Intent(MainActivity.this, LinearLayoutActivity.class));
            }else if(layouts[position].equals("Relative Layout")){
                startActivity(new Intent(MainActivity.this, RelativeLayoutActivity.class));
            }else if(layouts[position].equals("Frame Layout")){
                startActivity(new Intent(MainActivity.this, FrameLayoutActivity.class));
            }else if(layouts[position].equals("Table Layout")){
                startActivity(new Intent(new Intent(MainActivity.this, TableLayoutActivity.class)));
            }
        });

        btnRating.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RatingBarActivity.class)));
        btnDatePicker.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DatePickerActivity.class)));

        btnCamera.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CameraActivity.class)));

        btnSeekBar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SeekbarActivity.class)));

        btnFileHandling.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FileHandlingActivity.class)));

        btnMenu.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MenuActivity.class)));

        btnNotification.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, NotificationActivity.class)));

        btnMultiThreading.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MultiThreadingActivity.class)));

        btnDatabase.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DatabaseHandlingActivity.class)));
    }
}
//    protected void onStart(){
//        super.onStart();
//        Toast.makeText(getApplicationContext(), "onStart Called", Toast.LENGTH_LONG).show();
//    }
//
//    @Override
//    protected void onRestart() {
//        super.onRestart();
//        Toast.makeText(getApplicationContext(), "onRestart Called", Toast.LENGTH_LONG).show();
//    }
//
//    protected void onPause() {
//        super.onPause();
//        Toast.makeText(getApplicationContext(), "onPause Called", Toast.LENGTH_LONG).show();
//    }
//
//    protected void onResume() {
//        super.onResume();
//        Toast.makeText(getApplicationContext(), "onResume Called", Toast.LENGTH_LONG).show();
//    }
//
//    protected void onStop() {
//        super.onStop();
//        Toast.makeText(getApplicationContext(), "onStop Called", Toast.LENGTH_LONG).show();
//    }
//
//    protected void onDestroy() {
//        super.onDestroy();
//        Toast.makeText(getApplicationContext(), "onDestroy Called", Toast.LENGTH_LONG).show();
//    }
//}