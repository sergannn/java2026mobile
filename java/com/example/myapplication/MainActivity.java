package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;

import androidx.navigation.ui.AppBarConfiguration;


public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private int x = 0; // поле класса, а не локальная переменная
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        FloatingActionButton fab = findViewById(R.id.fab);
        EditText someText = findViewById(R.id.someText);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               someText.setText(String.valueOf(x));
               x++;
//                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG).show();

            }
        });
    }
}