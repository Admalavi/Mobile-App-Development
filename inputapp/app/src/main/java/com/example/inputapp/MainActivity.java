package com.example.inputapp;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    ToggleButton toggleButton;
    CheckBox checkBox;
    RadioGroup radioGroup;
    RatingBar ratingBar;
    ProgressBar progressBar;
    Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toggleButton = findViewById(R.id.toggleButton);
        checkBox = findViewById(R.id.checkBox);
        radioGroup = findViewById(R.id.radioGroup);
        ratingBar = findViewById(R.id.ratingBar);
        progressBar = findViewById(R.id.progressBar);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Toggle Status
                String toggleStatus = toggleButton.isChecked() ? "ON" : "OFF";

                // Checkbox
                String checkStatus = checkBox.isChecked() ? "Accepted" : "Not Accepted";

                // Radio Button
                int selectedId = radioGroup.getCheckedRadioButtonId();
                RadioButton radioButton = findViewById(selectedId);
                String gender = (radioButton != null) ? radioButton.getText().toString() : "Not Selected";

                // Rating
                float rating = ratingBar.getRating();

                // Progress Bar
                progressBar.setProgress((int) (rating * 20));

                // Toast
                Toast.makeText(MainActivity.this,
                        "Toggle: " + toggleStatus +
                                "\nTerms: " + checkStatus +
                                "\nGender: " + gender +
                                "\nRating: " + rating,
                        Toast.LENGTH_LONG).show();

                // Alert Dialog
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Confirmation")
                        .setMessage("Submit Data?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                Toast.makeText(MainActivity.this,
                                        "Submitted Successfully",
                                        Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("No", null);

                builder.create().show();
            }
        });
    }
}