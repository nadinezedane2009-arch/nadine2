package com.example.myapplication3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    private TextView count;
    private Button bu, bd, bl, br;
    private ImageView img1;
    private int c;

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
                img1.setY(img1.getY() -25);
                img1.setImageResource(R.drawable.s);

                if (img1.getY()<=200) {
                    img1.setImageResource(R.drawable.ppsad);
                    c++;
                    count.setText(c+"");
                }
            }
        });

        bl.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img1.setX(img1.getX() - 25);
                img1.setImageResource(R.drawable.s);

                if (img1.getX()<=20) {
                    img1.setImageResource(R.drawable.ppsad);
                    c++;
                    count.setText(c+"");
                }

            }

        });
        br.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img1.setX(img1.getX() + 25);
                img1.setImageResource(R.drawable.s);

                if (img1.getX()>=600) {
                    img1.setImageResource(R.drawable.ppsad);
                    c++;
                    count.setText(c+"");
                }
            }
        });
        bd.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img1.setY(img1.getY()+25);
                if (img1.getY()>=900) {
                    img1.setImageResource(R.drawable.ppsad);
                    c++;
                    count.setText(c+"");
                }
            }

        });

    }
}