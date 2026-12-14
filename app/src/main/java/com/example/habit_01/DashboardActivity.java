package com.example.habit_01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class DashboardActivity extends AppCompatActivity {

    private CardView cardHabits, cardGoals, cardAnalytics, cardReminders, cardSettings, cardProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        cardHabits = findViewById(R.id.cardHabits);
        cardGoals = findViewById(R.id.cardGoals);
        cardAnalytics = findViewById(R.id.cardAnalytics);
        cardReminders = findViewById(R.id.cardReminders);
        cardSettings = findViewById(R.id.cardSettings);
        cardProfile = findViewById(R.id.cardProfile);

        cardHabits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Opening Habits", Toast.LENGTH_SHORT).show();
            }
        });

        cardGoals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Opening Goals", Toast.LENGTH_SHORT).show();
            }
        });

        cardAnalytics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Opening Analytics", Toast.LENGTH_SHORT).show();
            }
        });

        cardReminders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Opening Reminders", Toast.LENGTH_SHORT).show();
            }
        });

        cardSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Opening Settings", Toast.LENGTH_SHORT).show();
            }
        });

        cardProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }
}
