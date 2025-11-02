package com.rosaldo.whackville;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;

public class DifficultyPage extends AppCompatActivity {

    ImageView backgroundGif;
    ImageView easyButton;
    ImageView mediumButton;
    ImageView hardButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.difficulty);
       // @SuppressLint({"MissingInflatedId", "LocalSuppress"})


        backgroundGif = findViewById(R.id.backgroundGif);

        Glide.with(this)
                .load(R.drawable.selectdifficultybg)
                .into(backgroundGif);


        easyButton = findViewById(R.id.easyButton);
        mediumButton = findViewById(R.id.mediumButton);
        hardButton = findViewById(R.id.hardButton);

        easyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                goToCharacterSelect(v,"EASY");
            }
        });

        mediumButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goToCharacterSelect(v,"MEDIUM");
            }
        });

        hardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                goToCharacterSelect(v,"HARD");
            }
        });

    }
    public void goToMenuPage(View v) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);
        Intent i = new Intent(this, MenuPage.class);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
    }
    public void goToCharacterSelect(View v, String difficulty) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);

        Intent intent = new Intent(this, CharacterSelectPage.class);

        // Predefined values for mole generation speed and game duration
        int moleGenerationSpeed = 0;
        int gameDuration = 0;

        // Set mole generation speed and game duration based on the selected difficulty
        switch (difficulty) {
            case "EASY":
                moleGenerationSpeed = 2100;
                gameDuration = 70000;
                break;
            case "MEDIUM":
                moleGenerationSpeed =1000;
                gameDuration = 60000;
                break;
            case "HARD":
                moleGenerationSpeed = 750;
                gameDuration = 50000;
                break;
            default:
                moleGenerationSpeed = 1000;
                gameDuration = 120000;
                break;


        }

        // Pass difficulty parameters to CharacterSelectPage
        intent.putExtra("DIFFICULTY", difficulty);
        intent.putExtra("MOLE GENERATION SPEED", moleGenerationSpeed);
        intent.putExtra("GAME_DURATION", gameDuration);

        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        finish();
    }
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent i = new Intent(this, MenuPage.class);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
        MusicManager.pauseMusic(); // Pause music when activity is paused
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicManager.startMusic(this); // Resume music when activity is resumed
    }

}