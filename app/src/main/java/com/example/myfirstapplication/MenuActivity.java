package com.example.myfirstapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

public class MenuActivity extends AppCompatActivity {

    TextView text;
    Button popupBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        text = findViewById(R.id.textView);
        popupBtn = findViewById(R.id.popupBtn);

        // Register Context Menu
        registerForContextMenu(text);

        // Popup Menu
        popupBtn.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(MenuActivity.this, popupBtn);
            popup.getMenuInflater().inflate(R.menu.pop_up_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                Toast.makeText(MenuActivity.this,
                        item.getTitle()+" selected",
                        Toast.LENGTH_SHORT).show();
                return true;
            });

            popup.show();
        });
    }

//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        getMenuInflater().inflate(R.menu.option_menu, menu);
//        return true;
//    }
//
//    @Override
//    public boolean onOptionsItemSelected(MenuItem item) {
//        switch (item.getItemId()) {
//            case R.id.menu_settings:
//                Toast.makeText(this, "Settings Clicked", Toast.LENGTH_SHORT).show();
//                return true;
//
//            case R.id.menu_about:
//                Toast.makeText(this, "About Clicked", Toast.LENGTH_SHORT).show();
//                return true;
//
//            case R.id.menu_logout:
//                Toast.makeText(this, "Logout Clicked", Toast.LENGTH_SHORT).show();
//                return true;
//        }
//        return super.onOptionsItemSelected(item);
//    }

    // Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Toast.makeText(this,
                item.getTitle()+" selected",
                Toast.LENGTH_SHORT).show();
        return true;
    }
}