package com.example.imaget;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView im;
    ToggleButton tg;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        im=(ImageView)findViewById(R.id.im);
        tg=(ToggleButton)findViewById(R.id.tg);

        im.setVisibility(View.INVISIBLE);
        tg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tg.isChecked()){
                    im.setVisibility(View.VISIBLE);
                }
                else {
                    im.setVisibility(View.INVISIBLE);
                }
            }
        });

    }
}