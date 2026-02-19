package com.example.prototype;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    private EditText emailEditText, passwordEditText, confirmPasswordEditText;
    private EditText fullNameEditText, phoneEditText, birthDateEditText;
    private Button registerButton, backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initViews();

        // Обработка кнопки регистрации
        registerButton.setOnClickListener(v -> {
            if (validateInput()) {
                Intent intent = new Intent(this, LoginActivity.class);
                intent.putExtra("email", emailEditText.getText().toString().trim())
                        .putExtra("fullName", fullNameEditText.getText().toString().trim())
                        .putExtra("phone", phoneEditText.getText().toString().trim())
                        .putExtra("birthDate", birthDateEditText.getText().toString().trim())
                        .putExtra("password", passwordEditText.getText().toString().trim());
                startActivity(intent);
                finish();
            }
        });

        // Обработка кнопки "Назад"
        backButton.setOnClickListener(v -> {
            // Возвращаемся на предыдущий экран (LoginActivity)
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Закрываем текущую активность
        });
    }

    private void initViews() {
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        fullNameEditText = findViewById(R.id.fullNameEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        birthDateEditText = findViewById(R.id.birthDateEditText);
        registerButton = findViewById(R.id.registerButton);
        backButton = findViewById(R.id.backButton);
    }

    private boolean validateInput() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();
        String fullName = fullNameEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();
        String birthDate = birthDateEditText.getText().toString().trim();

        if (email.isEmpty()) {
            emailEditText.setError("Введите почту");
            return false;
        }
        if (!email.contains("@") || !email.contains(".")) {
            emailEditText.setError("Введите корректный email");
            return false;
        }

        if (password.isEmpty()) {
            passwordEditText.setError("Введите пароль");
            return false;
        }
        if (password.length() < 6) {
            passwordEditText.setError("Пароль должен быть не менее 6 символов");
            return false;
        }
        if (!password.equals(confirmPassword)) {
            confirmPasswordEditText.setError("Пароли не совпадают");
            return false;
        }

        if (fullName.isEmpty()) {
            fullNameEditText.setError("Введите ФИО");
            return false;
        }
        if (fullName.matches(".*\\d.*")) {
            fullNameEditText.setError("ФИО не должно содержать цифры");
            return false;
        }

        if (phone.isEmpty()) {
            phoneEditText.setError("Введите телефон");
            return false;
        }
        if (phone.replaceAll("[^0-9]", "").length() != 11) {
            phoneEditText.setError("Телефон должен содержать 11 цифр");
            return false;
        }

        if (birthDate.isEmpty()) {
            birthDateEditText.setError("Введите дату рождения");
            return false;
        }
        if (!birthDate.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
            birthDateEditText.setError("Введите дату в формате ДД.ММ.ГГГГ");
            return false;
        }

        return true;
    }

    // Обработка системной кнопки "Назад"
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}