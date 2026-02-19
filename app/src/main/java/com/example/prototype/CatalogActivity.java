package com.example.prototype;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class CatalogActivity extends AppCompatActivity {
    private Button profileButton;
    private LinearLayout mainContainer;

    private String userFullName = "", userPhone = "", userBirthDate = "", userEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalog);

        getUserDataFromIntent();

        profileButton = findViewById(R.id.profileButton);
        mainContainer = findViewById(R.id.mainContainer);

        setupItemClickListeners();
        profileButton.setOnClickListener(v -> openProfile());
    }
    private void getUserDataFromIntent() {
        Intent intent = getIntent();
        if (intent.hasExtra("fullName")) {
            userFullName = intent.getStringExtra("fullName");
            userPhone = intent.getStringExtra("phone");
            userBirthDate = intent.getStringExtra("birthDate");
            userEmail = intent.getStringExtra("email");
        }
    }
    private void setupItemClickListeners() {
        for (int i = 0; i < mainContainer.getChildCount(); i++) {
            View item = mainContainer.getChildAt(i);
            if (item instanceof LinearLayout) {
                item.setOnClickListener(v ->
                        startActivity(new Intent(this, ReviewsActivity.class)));
            }
        }
    }
    private void openProfile() {
        Intent intent = new Intent(this, ProfileActivity.class);
        intent.putExtra("fullName", userFullName)
                .putExtra("phone", userPhone)
                .putExtra("birthDate", userBirthDate)
                .putExtra("email", userEmail);
        startActivity(intent);
    }
}