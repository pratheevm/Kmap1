    package com.example.k_map;  // ✅ must match your namespace in build.gradle

    import android.content.SharedPreferences;
    import android.os.Bundle;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.Toast;

    import androidx.appcompat.app.AppCompatActivity;

    public class SignupActivity extends AppCompatActivity {
        EditText newUser, newPass;
        Button registerBtn;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_signup); // ✅ make sure you have activity_signup.xml in res/layout

            newUser = findViewById(R.id.newUsername);
            newPass = findViewById(R.id.newPassword);
            registerBtn = findViewById(R.id.registerBtn);

            registerBtn.setOnClickListener(v -> {
                String user = newUser.getText().toString();
                String pass = newPass.getText().toString();

                if (!user.isEmpty() && !pass.isEmpty()) {
                    SharedPreferences sp = getSharedPreferences("UserData", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString(user, pass);
                    editor.apply();

                    Toast.makeText(this, "User Registered!", Toast.LENGTH_SHORT).show();
                    finish(); // go back to login
                } else {
                    Toast.makeText(this, "Enter details", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
