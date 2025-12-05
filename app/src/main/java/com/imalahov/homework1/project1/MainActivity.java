package com.imalahov.homework1.project1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.*;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private SeekBar SRed, SGreen, SBlue;
    private TextView Red, Green, Blue;
    private Button Button;
    private int r = 0, g = 0, b = 0;
    final static String red = "RED", green = "GREEN", blue = "BLUE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SRed = findViewById(R.id.SeekBarRed);
        SGreen = findViewById(R.id.SeekBarGreen);
        SBlue = findViewById(R.id.SeekBarBlue);
        Red = findViewById(R.id.TextViewRed);
        Green = findViewById(R.id.TextViewGreen);
        Blue = findViewById(R.id.TextViewBlue);
        Button = findViewById(R.id.Button);

        SRed.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                r = progress;
                updateRed(progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        SGreen.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                g = progress;
                updateGreen(progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        SBlue.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                b = progress;
                updateBlue(progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        Button.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ColorActivity.class);

            intent.putExtra(red, r);
            intent.putExtra(green, g);
            intent.putExtra(blue, b);

            startActivity(intent);
        });
    }
    private void updateRed(int value) {
        Red.setText(String.valueOf(value));
    }

    private void updateGreen(int value) {
        Green.setText(String.valueOf(value));
    }

    private void updateBlue(int value) {
        Blue.setText(String.valueOf(value));
    }
}
