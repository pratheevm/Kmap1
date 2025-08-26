package com.example.k_map;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button mapBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        mapBtn = findViewById(R.id.mapBtn);

        mapBtn.setOnClickListener(v -> {
            // Open Google Maps link
            String url = "https://www.google.com/maps/d/edit?mid=1UhPD5uXVNoI5Zt_vCN29btFSgx3e2DU&ll=11.0791488121567%2C76.98718524706376&z=17";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });
    }
}
