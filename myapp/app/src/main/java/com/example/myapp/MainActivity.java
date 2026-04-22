package com.example.myapp;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail;
    RadioGroup radioGroup;
    CheckBox cbJava, cbPython;
    Spinner spCountry;
    ToggleButton toggleSubscribe;
    RatingBar ratingBar;
    ProgressBar progressBar;
    Button btnSubmit;
    TextView tvResult;

    String[] countries = {"Select Country", "India", "USA", "UK", "Canada"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        radioGroup = findViewById(R.id.radioGroup);
        cbJava = findViewById(R.id.cbJava);
        cbPython = findViewById(R.id.cbPython);
        spCountry = findViewById(R.id.spCountry);
        toggleSubscribe = findViewById(R.id.toggleSubscribe);
        ratingBar = findViewById(R.id.ratingBar);
        progressBar = findViewById(R.id.progressBar);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, countries);
        spCountry.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();

            int selectedId = radioGroup.getCheckedRadioButtonId();
            String gender = selectedId != -1 ?
                    ((RadioButton) findViewById(selectedId)).getText().toString()
                    : "Not Selected";

            String skills = "";
            if (cbJava.isChecked()) skills += "Java ";
            if (cbPython.isChecked()) skills += "Python ";

            String country = spCountry.getSelectedItem().toString();
            String subscribe = toggleSubscribe.isChecked() ? "Yes" : "No";

            float rating = ratingBar.getRating();
            progressBar.setProgress((int) (rating * 20));

            String result =
                    "Name: " + name +
                            "\nEmail: " + email +
                            "\nGender: " + gender +
                            "\nSkills: " + skills +
                            "\nCountry: " + country +
                            "\nSubscribed: " + subscribe +
                            "\nRating: " + rating;

            new AlertDialog.Builder(this)
                    .setTitle("Confirm Registration")
                    .setMessage("Submit this data?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        tvResult.setText(result);
                        Toast.makeText(this,
                                "Registration Successful!",
                                Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }
}