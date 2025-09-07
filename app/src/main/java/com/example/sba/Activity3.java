
package com.example.sba;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity3 extends AppCompatActivity {
    TextView tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity3);

        tvDetails = findViewById(R.id.tvDetails);

        String name = getIntent().getStringExtra("name");
        String pin = getIntent().getStringExtra("pin");
        String email = getIntent().getStringExtra("email");
        String gender = getIntent().getStringExtra("gender");
        String courses = getIntent().getStringExtra("courses");
        String year = getIntent().getStringExtra("year");

        String details = "Name: " + name + "\n"
                + "PIN: " + pin + "\n"
                + "Email: " + email + "\n"
                + "Gender: " + gender + "\n"
                + "Courses: " + courses + "\n"
                + "Year: " + year;

        tvDetails.setText(details);
    }
}
