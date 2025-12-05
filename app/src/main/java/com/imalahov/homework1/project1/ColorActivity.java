package com.imalahov.homework1.project1;


import android.os.Bundle;

import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.*;

public class ColorActivity extends AppCompatActivity {

    private TextView Color;
    private ConstraintLayout LL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.color_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.color), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LL = findViewById(R.id.color);
        Color = findViewById(R.id.Color);
        Intent intent = getIntent();
        int red = intent.getIntExtra("RED", 0);
        int green = intent.getIntExtra("GREEN", 0);
        int blue = intent.getIntExtra("BLUE", 0);
        setBackgroundColor(red, green, blue);
        Color.setText("RGB(" + red + ", " + green + ", " + blue + ")");
    }

    private void setBackgroundColor(int red, int green, int blue) {
        int RGB = android.graphics.Color.rgb(red, green, blue);
        LL.setBackgroundColor(RGB);
    }
}
