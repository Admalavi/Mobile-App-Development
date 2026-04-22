package com.example.explicitintent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Activity_main2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main2);

        Button buttonReturn = findViewById(R.id.button11);
        buttonReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Return to MainActivity
                Intent i = new Intent(Activity_main2.this, MainActivity.class);
                startActivity(i);
                // Optional: call finish() to close this activity
                finish();
            }
        });
    }
}