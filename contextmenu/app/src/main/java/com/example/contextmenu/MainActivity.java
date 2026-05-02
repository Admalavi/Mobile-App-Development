package com.example.contextmenu;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View; // Required for onCreateContextMenu
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView textView;
    RelativeLayout r;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = (TextView) findViewById(R.id.text);
        r = (RelativeLayout) findViewById(R.id.rel);

        // CRITICAL STEP: Register the view that should trigger the menu
        registerForContextMenu(textView);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Choose a color");

        // Groups: 0, ID: v.getId(), Order: 0, Title: String
        menu.add(0, v.getId(), 0, "Yellow");
        menu.add(0, v.getId(), 0, "Gray");
        menu.add(0, v.getId(), 0, "Cyan");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        String title = item.getTitle().toString();

        // Use .equals() for string comparison in Java
        if (title.equals("Yellow")) {
            r.setBackgroundColor(Color.YELLOW);
            return true;
        } else if (title.equals("Gray")) {
            r.setBackgroundColor(Color.GRAY);
            return true;
        } else if (title.equals("Cyan")) {
            r.setBackgroundColor(Color.CYAN);
            return true;
        }

        return super.onContextItemSelected(item);
    }
}