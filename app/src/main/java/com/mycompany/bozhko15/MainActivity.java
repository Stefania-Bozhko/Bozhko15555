package com.mycompany.bozhko15;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.Serializable;

public class MainActivity extends AppCompatActivity {

    public static final String KEY_NAME = "KEY_NAME";
    public static final String KEY_COMPANY = "KEY_COMPANY";
    public static final String KEY_AGE = "KEY_AGE";
    public static final String KEY_USER = "KEY_USER";
    public static final String RESULT_MESSAGE = "RESULT_MESSAGE";

    private EditText etName, etCompany, etAge;
    private TextView tvResult;
    private Button btnToSecond, btnToThird, btnToFourth;

    private ActivityResultLauncher<Intent> activityResultLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etCompany = findViewById(R.id.etCompany);
        etAge = findViewById(R.id.etAge);
        tvResult = findViewById(R.id.tvResult);
        btnToSecond = findViewById(R.id.btnToSecond);
        btnToThird = findViewById(R.id.btnToThird);
        btnToFourth = findViewById(R.id.btnToFourth);

        activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == Activity.RESULT_OK) {
                            Intent data = result.getData();
                            if (data != null) {
                                String message = data.getStringExtra(RESULT_MESSAGE);
                                tvResult.setText("Результат: " + message);
                                Toast.makeText(MainActivity.this, "Получен результат: " + message, Toast.LENGTH_LONG).show();
                            }
                        } else if (result.getResultCode() == Activity.RESULT_CANCELED) {
                            tvResult.setText("Результат: Операция отменена");
                            Toast.makeText(MainActivity.this, "Операция отменена", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        btnToSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                String name = etName.getText().toString();
                String company = etCompany.getText().toString();
                int age = 0;
                try {
                    age = Integer.parseInt(etAge.getText().toString());
                } catch (NumberFormatException e) {
                    age = 0;
                }

                intent.putExtra(KEY_NAME, name);
                intent.putExtra(KEY_COMPANY, company);
                intent.putExtra(KEY_AGE, age);

                activityResultLauncher.launch(intent);
            }
        });

        btnToThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                String name = etName.getText().toString();
                String company = etCompany.getText().toString();
                int age = 0;
                try {
                    age = Integer.parseInt(etAge.getText().toString());
                } catch (NumberFormatException e) {
                    age = 0;
                }

                User user = new User(name, company, age);
                // Явное приведение к Serializable
                intent.putExtra(KEY_USER, (Serializable) user);
                startActivity(intent);
            }
        });

        btnToFourth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FourthActivity.class);
                String name = etName.getText().toString();
                String company = etCompany.getText().toString();
                int age = 0;
                try {
                    age = Integer.parseInt(etAge.getText().toString());
                } catch (NumberFormatException e) {
                    age = 0;
                }

                User user = new User(name, company, age);
                // Явное приведение к Parcelable
                intent.putExtra(KEY_USER, (Parcelable) user);
                startActivity(intent);
            }
        });
    }
}