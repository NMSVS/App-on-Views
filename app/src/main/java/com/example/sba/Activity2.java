package com.example.sba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {

    EditText editName, editPin, editEmail;
    RadioGroup radioGender;
    CheckBox c1, c2, c3, c4, c5;
    Spinner spinnerYear;
    Button btnPrevious, btnNext, btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        editName = findViewById(R.id.editName);
        editPin = findViewById(R.id.editPin);
        editEmail = findViewById(R.id.editEmail);

        radioGender = findViewById(R.id.radioGender);

        c1 = findViewById(R.id.checkCloudComputing);
        c2 = findViewById(R.id.checkHCI);
        c3 = findViewById(R.id.checkQuantumComputing);
        c4 = findViewById(R.id.checkDSA);
        c5 = findViewById(R.id.checkCyberSecurity);

        spinnerYear = findViewById(R.id.spinnerYear);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);
        btnSubmit = findViewById(R.id.submit);

        String[] years = {"2022", "2023", "2024", "2025", "2026"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, years);
        spinnerYear.setAdapter(adapter);

        btnPrevious.setOnClickListener(v -> finish());

        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2.this, Activity3.class);
            startActivity(intent);
        });

        btnSubmit.setOnClickListener(v -> {
            // Animate button click (fade and scale)
            v.animate()
                    .alpha(0.7f)
                    .scaleX(0.95f)
                    .scaleY(0.95f)
                    .setDuration(150)
                    .withEndAction(() -> v.animate()
                            .alpha(1f)
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(150)
                            .start())
                    .start();

            String name = editName.getText().toString().trim();
            String pin = editPin.getText().toString().trim();
            String email = editEmail.getText().toString().trim();

            int genderId = radioGender.getCheckedRadioButtonId();
            if (genderId == -1) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
                return;
            }
            String gender = ((android.widget.RadioButton) findViewById(genderId)).getText().toString();

            StringBuilder selectedCourses = new StringBuilder();
            if (c1.isChecked()) selectedCourses.append("Cloud Computing, ");
            if (c2.isChecked()) selectedCourses.append("HCI, ");
            if (c3.isChecked()) selectedCourses.append("Quantum Computing, ");
            if (c4.isChecked()) selectedCourses.append("DSA, ");
            if (c5.isChecked()) selectedCourses.append("Cyber Security, ");
            if (selectedCourses.length() > 0)
                selectedCourses.delete(selectedCourses.length() - 2, selectedCourses.length());

            String year = spinnerYear.getSelectedItem().toString();

            if (name.isEmpty() || pin.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "All fields required!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Show success toast before navigation
            Toast.makeText(Activity2.this, "Form successfully submitted", Toast.LENGTH_SHORT).show();

            // Create intent and pass data to Activity3
            Intent intent = new Intent(Activity2.this, Activity3.class);
            intent.putExtra("name", name);
            intent.putExtra("pin", pin);
            intent.putExtra("email", email);
            intent.putExtra("gender", gender);
            intent.putExtra("courses", selectedCourses.toString());
            intent.putExtra("year", year);
            startActivity(intent);
        });
    }
}
