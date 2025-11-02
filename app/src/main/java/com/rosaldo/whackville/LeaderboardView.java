package com.rosaldo.whackville;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.bumptech.glide.Glide;

import java.util.List;

public class LeaderboardView extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.leaderboard_view);

            MusicManager.startMusic(this);

            // Retrieve the difficulty from the intent extras
            String difficulty = getIntent().getStringExtra("difficulty");

            // Set the title image based on the difficulty
            ImageView difficultyTitleImageView = findViewById(R.id.difficultyTitleImageView);
            switch (difficulty.toUpperCase()) {
                case "EASY":
                    difficultyTitleImageView.setImageResource(R.drawable.easyleaderboardtext);
                    break;
                case "MEDIUM":
                    difficultyTitleImageView.setImageResource(R.drawable.mediumleaderboardtext);
                    break;
                case "HARD":
                    difficultyTitleImageView.setImageResource(R.drawable.hardleaderboardtext);
                    break;
            }

            // Retrieve the leaderboard database from the database
            Database database = new Database(this);
            List<String> leaderboard = database.getLeaderboard(difficulty);

            // Get the LinearLayout to add leaderboard items
            LinearLayout scrollContent = findViewById(R.id.scrollContent);

            // Inflate the CardView layout for each leaderboard entry
            for (int i = 0; i < leaderboard.size(); i++) {
                String item = leaderboard.get(i);
                // Inflate the leaderboard entry CardView layout
                View entryView = LayoutInflater.from(this).inflate(R.layout.leaderboard_item, scrollContent, false);

                // Find the CardView by its ID
                CardView cardView = entryView.findViewById(R.id.cardViewItems);

                // Set background color based on difficulty
                if (difficulty.equalsIgnoreCase("EASY")) {
                    cardView.setCardBackgroundColor(getResources().getColor(R.color.easy_color));
                } else if (difficulty.equalsIgnoreCase("MEDIUM")) {
                    cardView.setCardBackgroundColor(getResources().getColor(R.color.medium_color));
                } else if (difficulty.equalsIgnoreCase("HARD")) {
                    cardView.setCardBackgroundColor(getResources().getColor(R.color.hard_color));
                }

                // Find TextViews inside the CardView layout
                TextView entryNumberTextView = entryView.findViewById(R.id.entryNumberTextView);
                TextView usernameTextView = entryView.findViewById(R.id.usernameTextView);
                TextView scoreTextView = entryView.findViewById(R.id.scoreTextView);
                // Set values to TextViews
                entryNumberTextView.setText(String.valueOf(i + 1));
                String[] parts = item.split(": ");
                usernameTextView.setText(parts[0]);
                scoreTextView.setText(parts[1]);
                // Add the entryView to the LinearLayout
                scrollContent.addView(entryView);

                @SuppressLint({"MissingInflatedId", "LocalSuppress"})
                ImageView imageView = findViewById(R.id.backgroundGif);


                Glide.with(this)
                        .load(R.drawable.characterselectbg)
                        .into(imageView);
            }


}
    public void goBackToMainMenu(View v) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);
        Intent i = new Intent(this, MenuPage.class);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
    }
    private boolean doubleBackToExitPressed = false;

    @Override
    public void onBackPressed() {
        if (doubleBackToExitPressed) {
            super.onBackPressed();
            MusicManager.stopMusic(); // Stop music
            finishAffinity(); // Finish all activities
            System.exit(0);
            return;
        }

        this.doubleBackToExitPressed = true;
        Toast.makeText(this, "Press again to exit", Toast.LENGTH_SHORT).show();

        new Handler().postDelayed(() -> doubleBackToExitPressed=false, 2000);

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
//    @Override
//    protected void onStop() {
//        super.onStop();
//        MusicManager.stopMusic(); // Stop music
//    }
}
