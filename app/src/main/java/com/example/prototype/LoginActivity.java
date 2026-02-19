package com.example.prototype;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText emailEditText, passwordEditText;
    private Button loginButton, registerButton;

    private String userEmail = "", userFullName = "", userPhone = "",
            userBirthDate = "", userPassword = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        getUserDataFromIntent();


        loginButton.setOnClickListener(v -> attemptLogin());
        registerButton.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void initViews() {
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.registerButton);
    }

    private void getUserDataFromIntent() {
        Intent intent = getIntent();
        if (intent.hasExtra("email")) {
            userEmail = intent.getStringExtra("email");
            userFullName = intent.getStringExtra("fullName");
            userPhone = intent.getStringExtra("phone");
            userBirthDate = intent.getStringExtra("birthDate");
            userPassword = intent.getStringExtra("password");
        }
    }

    private void attemptLogin() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty()) {
            emailEditText.setError("Введите почту");
        } else if (password.isEmpty()) {
            passwordEditText.setError("Введите пароль");
        } else if (email.equals(userEmail) && password.equals(userPassword)) {

            Intent intent = new Intent(this, CatalogActivity.class);
            intent.putExtra("fullName", userFullName)
                    .putExtra("phone", userPhone)
                    .putExtra("birthDate", userBirthDate)
                    .putExtra("email", userEmail);
            startActivity(intent);
            finish();
        } else {
            emailEditText.setError("Неверная почта или пароль");
            passwordEditText.setError("Неверная почта или пароль");
        }
    }
}