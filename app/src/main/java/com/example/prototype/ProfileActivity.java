package com.example.prototype;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    private TextView notificationsTextView, fullNameTextView, birthDateTextView;
    private TextView phoneTextView, emailTextView;
    private Button referralButton, backToCatalogButton;

    private String userFullName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        initViews();
        displayUserData();

        referralButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, ReferralActivity.class);
            intent.putExtra("fullName", userFullName);
            startActivity(intent);
        });

        backToCatalogButton.setOnClickListener(v -> finish());
    }

    private void initViews() {
        notificationsTextView = findViewById(R.id.notificationsTextView);
        fullNameTextView = findViewById(R.id.fullNameTextView);
        birthDateTextView = findViewById(R.id.birthDateTextView);
        phoneTextView = findViewById(R.id.phoneTextView);
        emailTextView = findViewById(R.id.emailTextView);
        referralButton = findViewById(R.id.referralButton);
        backToCatalogButton = findViewById(R.id.backToCatalogButton);
    }

    private void displayUserData() {
        Intent intent = getIntent();
        userFullName = intent.getStringExtra("fullName");
        String phone = intent.getStringExtra("phone");
        String birthDate = intent.getStringExtra("birthDate");
        String email = intent.getStringExtra("email");

        notificationsTextView.setText(userFullName != null && !userFullName.isEmpty() ?
                "Добро пожаловать, " + userFullName + "!" : "Добро пожаловать!");

        setTextWithDefault(fullNameTextView, "ФИО", userFullName);
        setTextWithDefault(birthDateTextView, "Дата рождения", birthDate);
        setTextWithDefault(phoneTextView, "Телефон", phone);
        setTextWithDefault(emailTextView, "Email", email);
    }

    private void setTextWithDefault(TextView textView, String label, String value) {
        if (value != null && !value.isEmpty()) {
            textView.setText(label + ": " + value);
        } else {
            textView.setText(label + ": не указано");
        }
    }
}