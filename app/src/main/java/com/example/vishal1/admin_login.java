package com.example.vishal1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class admin_login extends AppCompatActivity {
    private EditText adminUserName, adminPassword ;
    private Button loginButton;

    final String correctUsername = "admin";
    final String correctPassword = "password123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        adminUserName = findViewById(R.id.adminusername);
        adminPassword = findViewById(R.id.adminpassword);
        loginButton = findViewById(R.id.adminloginButton);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (adminUserName.getText().toString().equals(correctUsername) && adminPassword.getText().toString().equals(correctPassword)) {
                    // Correct login
                    Toast.makeText(admin_login.this, "Login Successful", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(admin_login.this, Admin_home.class));
                    finish();
                } else {
                    // Incorrect login
                    Toast.makeText(admin_login.this, "Login Failed", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }
}