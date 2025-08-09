package com.ztech.videozoo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {
    LinearLayout Lay1,Lay2,Lay3,Lay4,Lay5,Lay6;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Lay1 = findViewById(R.id.Lay1);
        Lay2 = findViewById(R.id.Lay2);
        Lay3 = findViewById(R.id.Lay3);
        Lay4 = findViewById(R.id.Lay4);
        Lay5 = findViewById(R.id.Lay5);
        Lay6 = findViewById(R.id.Lay6);

        Lay1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                com.ztech.videozoo.MediaPlayer video_url = "https://www.youtube.com/embed/PLbj12whCP4ws7vVzHxvvZ4UsGXkk4jLkX";
                Intent myIntent = new Intent(MainActivity.this, com.ztech.videozoo.MediaPlayer.class);
                startActivity(myIntent);
            }
        });

        Lay2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(MainActivity.this, com.ztech.videozoo.MediaPlayer.class);
                startActivity(myIntent);
            }
        });

        Lay3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(MainActivity.this, com.ztech.videozoo.MediaPlayer.class);
                startActivity(myIntent);
            }
        });

        Lay4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(MainActivity.this, com.ztech.videozoo.MediaPlayer.class);
                startActivity(myIntent);
            }
        });

        Lay5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(MainActivity.this, com.ztech.videozoo.MediaPlayer.class);
                startActivity(myIntent);
            }
        });

        Lay6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(MainActivity.this, com.ztech.videozoo.MediaPlayer.class);
                startActivity(myIntent);
            }
        });

    }
}