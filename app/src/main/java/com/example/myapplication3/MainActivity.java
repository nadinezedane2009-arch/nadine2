package com.example.myapplication3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    private TextView count;
    private Button bu, bd, bl, br;
    private ImageView img1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        count = findViewById(R.id.textView);
        bu = findViewById(R.id.button);
        bl = findViewById(R.id.button2);
        br = findViewById(R.id.button3);
        bd = findViewById(R.id.button4);
        img1 = findViewById(R.id.imageView);
        bu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setY(img1.getY() + 5);
            }
        });

        bl.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img1.setX(img1.getX() + 5);
            }

        });

    }
}
