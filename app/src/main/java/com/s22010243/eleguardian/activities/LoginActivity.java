package com.s22010243.eleguardian.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.s22010243.eleguardian.R;
import com.s22010243.eleguardian.database.DatabaseHelper;

public class LoginActivity extends AppCompatActivity {

    EditText username, password;
    Button loginBtn;
    TextView tvRegister;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DatabaseHelper(this);

        username = findViewById(R.id.etUsername);
        password = findViewById(R.id.etPassword);

        loginBtn = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        loginBtn.setOnClickListener(v -> {

            String user =
                    username.getText().toString().trim();

            String pass =
                    password.getText().toString().trim();

            if(user.isEmpty() || pass.isEmpty()) {

                Toast.makeText(
                        LoginActivity.this,
                        "Enter Username and Password",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean valid =
                    db.loginUser(user, pass);

            if(valid) {

                Toast.makeText(
                        LoginActivity.this,
                        "Login Successful",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent =
                        new Intent(
                                LoginActivity.this,
                                DashboardActivity.class);

                startActivity(intent);

                finish();

            } else {

                Toast.makeText(
                        LoginActivity.this,
                        "Invalid Username or Password",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });

        tvRegister.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class);

            startActivity(intent);

        });

    }
}