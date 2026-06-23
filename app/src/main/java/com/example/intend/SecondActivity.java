package com.example.intend;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    int img1Res, img2Res, img3Res, img4Res;

    ImageView img1, img2, img3, img4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);

        img1 = findViewById(R.id.img1);
        img2 = findViewById(R.id.img2);
        img3 = findViewById(R.id.img3);
        img4 = findViewById(R.id.img4);

        String brand = getIntent().getStringExtra("BRAND");

        if (brand.equals("bmw")) {

            img1Res = R.drawable.bmw;
            img2Res = R.drawable.bmw1;
            img3Res = R.drawable.bmw2;
            img4Res = R.drawable.bmw3;

        } else if (brand.equals("mercedes")) {

            img1Res = R.drawable.mercedes;
            img2Res = R.drawable.mercedes1;
            img3Res = R.drawable.mercedes2;
            img4Res = R.drawable.mercedes3;

        } else if (brand.equals("porsche")) {

            img1Res = R.drawable.porsche;
            img2Res = R.drawable.porsche1;
            img3Res = R.drawable.porsche2;
            img4Res = R.drawable.porsche3;

        } else {

            img1Res = R.drawable.skyline;
            img2Res = R.drawable.skyline1;
            img3Res = R.drawable.skyline2;
            img4Res = R.drawable.skyline3;
        }

        img1.setImageResource(img1Res);
        img2.setImageResource(img2Res);
        img3.setImageResource(img3Res);
        img4.setImageResource(img4Res);

        img1.setOnClickListener(v -> sendImage(img1Res));
        img2.setOnClickListener(v -> sendImage(img2Res));
        img3.setOnClickListener(v -> sendImage(img3Res));
        img4.setOnClickListener(v -> sendImage(img4Res));
    }

    public void sendImage(int imageId) {

        Intent intent = new Intent();
        intent.putExtra("IMAGE_ID", imageId);

        setResult(RESULT_OK, intent);
        finish();
    }
}