package com.mycompany.bozhko15;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ThirdActivity extends AppCompatActivity {

    private TextView tvUserData;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        tvUserData = findViewById(R.id.tvUserData);
        btnBack = findViewById(R.id.btnBack);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            User user = (User) extras.getSerializable(MainActivity.KEY_USER);
            if (user != null) {
                String displayText = "Получен объект User (Serializable):\n" +
                        "Имя: " + user.getName() + "\n" +
                        "Компания: " + user.getCompany() + "\n" +
                        "Возраст: " + user.getAge();
                tvUserData.setText(displayText);
            } else {
                tvUserData.setText("Объект User не получен");
            }
        }

        btnBack.setOnClickListener(v -> finish());
    }
}