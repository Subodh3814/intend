package com.example.intend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.intend.R;

public class MainActivity extends AppCompatActivity {

    ImageView mainImageView;

    Button btnBmw, btnMercedes, btnPorsche, btnSkyline;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainImageView = findViewById(R.id.mainImageView);

        btnBmw = findViewById(R.id.btnBmw);
        btnMercedes = findViewById(R.id.btnMercedes);
        btnPorsche = findViewById(R.id.btnPorsche);
        btnSkyline = findViewById(R.id.btnSkyline);

        btnBmw.setOnClickListener(v -> openGallery("bmw"));

        btnMercedes.setOnClickListener(v -> openGallery("mercedes"));

        btnPorsche.setOnClickListener(v -> openGallery("porsche"));

        btnSkyline.setOnClickListener(v -> openGallery("skyline"));
    }

    public void openGallery(String brand) {
        Intent intent = new Intent(MainActivity.this, com.example.intend.SecondActivity.class);
        intent.putExtra("BRAND", brand);
        startActivityForResult(intent, 1);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            int imageId = data.getIntExtra("IMAGE_ID", 0);
            mainImageView.setImageResource(imageId);
        }
    }
}