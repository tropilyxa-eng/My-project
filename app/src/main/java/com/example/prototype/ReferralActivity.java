package com.example.prototype;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ReferralActivity extends AppCompatActivity {
    private TextView userNameTextView;
    private Button backToProfileButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_referral);

        initViews();
        setupUserData();
        backToProfileButton.setOnClickListener(v -> finish());
    }

    private void initViews() {
        userNameTextView = findViewById(R.id.userNameTextView);
        backToProfileButton = findViewById(R.id.backToProfileButton);
    }

    private void setupUserData() {
        String fullName = getIntent().getStringExtra("fullName");
        userNameTextView.setText(fullName != null && !fullName.isEmpty() ? fullName : "Пользователь");
    }
}