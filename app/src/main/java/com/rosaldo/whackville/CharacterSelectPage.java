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
public class CharacterSelectPage extends AppCompatActivity {

    ImageView selectCharacterLabel;
    ImageView chickButton;
    ImageView whackVilleLogo;
    ImageView backgroundGif;
    ImageView bunnyButton;
    ImageView clownButton;
    String difficulty;

    String previousDifficulty;

    int moleGenerationSpeed;
    int gameDuration;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.character_select);

        MusicManager.startMusic(this);

        //FOR GIF
        // @SuppressLint({"MissingInflatedId", "LocalSuppress"})
//        selectCharacterLabel = findViewById(R.id.selectCharacter);
        chickButton = findViewById(R.id.chickButton);
//        whackVilleLogo = findViewById(R.id.whackvilleLogo);
        backgroundGif = findViewById(R.id.backgroundGif);
        bunnyButton = findViewById(R.id.bunnyButton);
        clownButton = findViewById(R.id.clownButton);

//        Glide.with(this)
//                .load(R.drawable.characterselectbg)
//                .into(selectCharacterLabel);
//        Glide.with(this)
//                .load(R.drawable.whackvillelogo)
//                .into(whackVilleLogo);
        Glide.with(this)
                .load(R.drawable.characterselectbg)
                .into(backgroundGif);
        Glide.with(this)
                .load(R.drawable.chickgif)
                .into(chickButton);
        Glide.with(this)
                .load(R.drawable.bunnygif)
                .into(bunnyButton);
        Glide.with(this)
                .load(R.drawable.clowngif)
                .into(clownButton);


        // Retrieve parameters from Intent
        Intent intent = getIntent();
        if (intent != null) {
            difficulty = intent.getStringExtra("DIFFICULTY");
            moleGenerationSpeed = intent.getIntExtra("MOLE GENERATION SPEED", 0);
            gameDuration = intent.getIntExtra("GAME_DURATION", 0);

        }

        chickButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                goToGamePage(v,"chick");
            }
        });

        bunnyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                goToGamePage(v,"bunny");
            }
        });

        clownButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                goToGamePage(v,"clown");
            }
        });


    }

    public void goToGamePage(View v, String selectedTheme) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);
        Intent intent = new Intent(this, GamePage.class);
        intent.putExtra("THEME", selectedTheme);
        intent.putExtra("DIFFICULTY", difficulty);
        intent.putExtra("MOLE GENERATION SPEED", moleGenerationSpeed);
        intent.putExtra("GAME_DURATION", gameDuration);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    public void goToDifficulty(View v) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);
        Intent i = new Intent(this, DifficultyPage.class);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent i = new Intent(this, DifficultyPage.class);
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
