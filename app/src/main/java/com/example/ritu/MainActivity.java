package com.example.ritu;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {
     ImageView imageload;
     Button button;
     LottieAnimationView animationView;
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

        imageload=findViewById(R.id.imageload);
        button=findViewById(R.id.button);
        animationView=findViewById(R.id.animationView);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             //click event
                Glide.with(MainActivity.this)
                        .load("https://tntribune.com/wp-content/uploads/2021/08/feat_30d48d6e-7b84-4dfe-bf22-6306f8a2d403.jpg")
                        .error(R.drawable.images)
                        .placeholder(R.drawable.a)
                        .into(imageload);
            }
        });

button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
         animationView.setAnimation(R.raw.load);
         animationView.playAnimation();
         animationView.setRepeatCount(6);
    }
});

    }
}