package com.s22010243.eleguardian.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.s22010243.eleguardian.R;
import com.s22010243.eleguardian.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    EditText fullname, username, email,
            password, confirmPassword;

    Button registerBtn;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);

        fullname = findViewById(R.id.etFullName);
        username = findViewById(R.id.etUsername);
        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        confirmPassword = findViewById(R.id.etConfirmPassword);

        registerBtn = findViewById(R.id.btnRegister);

        registerBtn.setOnClickListener(v -> {

            String full = fullname.getText().toString();
            String user = username.getText().toString();
            String mail = email.getText().toString();
            String pass = password.getText().toString();
            String confirm = confirmPassword.getText().toString();

            if(full.isEmpty() ||
                    user.isEmpty() ||
                    mail.isEmpty() ||
                    pass.isEmpty()){

                Toast.makeText(this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if(!pass.equals(confirm)){

                Toast.makeText(this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted =
                    db.registerUser(full,user,mail,pass);

            if(inserted){

                Toast.makeText(this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT).show();

                finish();

            }else{

                Toast.makeText(this,
                        "Registration Failed",
                        Toast.LENGTH_SHORT).show();
            }

        });
    }
}