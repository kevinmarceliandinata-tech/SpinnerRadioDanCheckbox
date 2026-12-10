package com.example.kirimdataantaractivityhtp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    ImageView imgSplashLogo, imgGedungHtp;
    Button btnLanjutBiodata;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        imgSplashLogo = findViewById(R.id.img_splash_logo);
        imgGedungHtp = findViewById(R.id.img_gedung_htp);
        btnLanjutBiodata = findViewById(R.id.btn_lanjut_biodata);

        btnLanjutBiodata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
