package com.example.k_map;   // ✅ add your package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText usernameEt, passwordEt;
    Button loginBtn, signupBtn;

    // Default 10 users
    String[][] users = {
            {"user1", "pass1"},
            {"user2", "pass2"},
            {"user3", "pass3"},
            {"user4", "pass4"},
            {"user5", "pass5"},
            {"user6", "pass6"},
            {"user7", "pass7"},
            {"user8", "pass8"},
            {"user9", "pass9"},
            {"user10", "pass10"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);  // ✅ make sure you created activity_login.xml

        usernameEt = findViewById(R.id.username);   // these IDs must exist in activity_login.xml
        passwordEt = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);
        signupBtn = findViewById(R.id.signupBtn);

        loginBtn.setOnClickListener(v -> {
            String user = usernameEt.getText().toString().trim();
            String pass = passwordEt.getText().toString().trim();

            boolean isValid = false;
            for (String[] u : users) {
                if (u[0].equals(user) && u[1].equals(pass)) {
                    isValid = true;
                    break;
                }
            }

            if (isValid) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                // clear all previous activities
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
            else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });

        signupBtn.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, SignupActivity.class)));
    }
}
