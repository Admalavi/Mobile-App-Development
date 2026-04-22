package com.example.registration;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName, etRoll, etCourse;
    CheckBox cbAgree;
    RadioGroup radioGroup;
    ToggleButton toggleHostel;
    Button btnSubmit;
    ListView listView;

    ArrayList<String> studentList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);
        etCourse = findViewById(R.id.etCourse);
        cbAgree = findViewById(R.id.cbAgree);
        radioGroup = findViewById(R.id.radioGroup);
        toggleHostel = findViewById(R.id.toggleHostel);
        btnSubmit = findViewById(R.id.btnSubmit);
        listView = findViewById(R.id.listView);

        // List setup
        studentList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                studentList);
        listView.setAdapter(adapter);

        // Button Click Event
        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String roll = etRoll.getText().toString().trim();
            String course = etCourse.getText().toString().trim();

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (name.isEmpty() || roll.isEmpty() || course.isEmpty()) {
                Toast.makeText(this, "Fill all text fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedId == -1) {
                Toast.makeText(this, "Select Gender", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!cbAgree.isChecked()) {
                Toast.makeText(this, "Please agree to terms", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadio = findViewById(selectedId);
            String gender = selectedRadio.getText().toString();

            String hostelStatus = toggleHostel.isChecked() ? "Hostel: Yes" : "Hostel: No";

            String details = "Name: " + name +
                    " | Roll: " + roll +
                    " | Course: " + course +
                    " | Gender: " + gender +
                    " | " + hostelStatus;

            studentList.add(details);
            adapter.notifyDataSetChanged();

            Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();

            // Clear fields
            etName.setText("");
            etRoll.setText("");
            etCourse.setText("");
            radioGroup.clearCheck();
            cbAgree.setChecked(false);
            toggleHostel.setChecked(false);
        });
    }
}