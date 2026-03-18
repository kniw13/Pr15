package com.example.imitation;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Sign_in extends AppCompatActivity {

    private EditText txtEmail;
    private EditText txtPassword;
    private Button btnVoiti;
    private Button btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in); // убедитесь, что имя файла совпадает

        // Инициализация элементов
        txtEmail = findViewById(R.id.txt_email);
        txtPassword = findViewById(R.id.txt_password);
        btnVoiti = findViewById(R.id.btn_voiti);
        btnProfile = findViewById(R.id.btn_profile);

        // Обработчик для кнопки "Войти"
        btnVoiti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateFields()) {
                    // Переход на следующую активность (например, HomeActivity)
                    Intent intent = new Intent(Sign_in.this, Main_user_page.class);
                    startActivity(intent);
                    finish(); // опционально закрыть текущую активность
                }
            }
        });

        // Обработчик для кнопки "Профиль" (если тоже требует валидации)
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateFields()) {
                    // Переход на активность профиля
                    Intent intent = new Intent(Sign_in.this, Main_user_page.class);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }


    private boolean validateFields() {
        String email = txtEmail.getText().toString().trim();
        String password = txtPassword.getText().toString().trim();

        if (email.isEmpty()) {
            Toast.makeText(this, "Введите email", Toast.LENGTH_SHORT).show();
            txtEmail.requestFocus();
            return false;
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Введите пароль", Toast.LENGTH_SHORT).show();
            txtPassword.requestFocus();
            return false;
        }


        return true;
    }
}