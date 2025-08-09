package com.ztech.webapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;

public class MainActivity extends AppCompatActivity {


    WebView mWebview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mWebview = findViewById(R.id.mWebview);
        mWebview.getSettings().setJavaScriptEnabled(true);
        mWebview.loadUrl("https://zeliot71.github.io/E-commerceProject/");

    }
}