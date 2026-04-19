package com.mycompany.bozhko15;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private TextView tvDisplayData;
    private Button btnSendSuccess, btnSendCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvDisplayData = findViewById(R.id.tvDisplayData);
        btnSendSuccess = findViewById(R.id.btnSendSuccess);
        btnSendCancel = findViewById(R.id.btnSendCancel);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString(MainActivity.KEY_NAME);
            String company = extras.getString(MainActivity.KEY_COMPANY);
            int age = extras.getInt(MainActivity.KEY_AGE);

            String displayText = "Полученные данные:\n" +
                    "Имя: " + (name != null ? name : "не указано") + "\n" +
                    "Компания: " + (company != null ? company : "не указана") + "\n" +
                    "Возраст: " + age;
            tvDisplayData.setText(displayText);
        } else {
            tvDisplayData.setText("Данные не получены");
        }

        btnSendSuccess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra(MainActivity.RESULT_MESSAGE, "Данные успешно обработаны в SecondActivity!");
                setResult(Activity.RESULT_OK, resultIntent);
                finish();
            }
        });

        btnSendCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(Activity.RESULT_CANCELED);
                finish();
            }
        });
    }
}