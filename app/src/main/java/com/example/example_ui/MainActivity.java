package com.example.example_ui;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity {
    // Student tag for easy filtering in Logcat
    String tag = "EVH_Demo: ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(tag, tag + "onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(tag, tag + "onStart()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(tag, tag + "onRestart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(tag, tag + "onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(tag, tag + "onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(tag, tag + "onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(tag, tag + "onDestroy()");
    }
}