package com.rosaldo.whackville;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;

import org.w3c.dom.Text;

import java.util.List;

public class MenuLeaderBoardView extends AppCompatActivity {
    private LinearLayout scrollContent; // Changed variable type to LinearLayout
    private Database database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.menu_leaderboardview);

        // Initialize views
        scrollContent = findViewById(R.id.scrollContent);
        database = new Database(this);

        // Display Easy leaderboard by default
        displayLeaderboard("EASY");

        // Button for Easy Leaderboard
        ImageView easyLeaderboardButton = findViewById(R.id.easyLeaderboardButton);
        easyLeaderboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayLeaderboard("EASY");
                animateButtonClick(v);
            }
        });

        // Button for Medium Leaderboard
        ImageView normalLeaderboardButton = findViewById(R.id.mediumLeaderboardButton);
        normalLeaderboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayLeaderboard("MEDIUM");
                animateButtonClick(v);
            }
        });

        // Button for Hard Leaderboard
        ImageView hardLeaderboardButton = findViewById(R.id.hardLeaderboardButton);
        hardLeaderboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayLeaderboard("HARD");
                animateButtonClick(v);
            }
        });
    }

    private void animateButtonClick(View v) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation2);
        v.startAnimation(animation);
    }

        // Button for resetting data
//        ImageView deleteDataButton = findViewById(R.id.deleteDataButton);
//        deleteDataButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // Call the deleteAllData() method to delete all data from all tables
//                database.deleteAllData();
//                // Optionally, you can show a toast or perform any other action to indicate that the data has been deleted
//                Toast.makeText(MenuLeaderBoardView.this, "All data deleted successfully", Toast.LENGTH_SHORT).show();
//            }
//        });

//        @SuppressLint({"MissingInflatedId", "LocalSuppress"})
//        ImageView imageView1 = findViewById(R.id.backgroundGif);
//
//        Glide.with(this)
//                .load(R.drawable.leaderboardbg)
//                .into(imageView1);


    // Method to display the leaderboard for the given difficulty level
    private void displayLeaderboard(String difficulty) {
        // Clear existing leaderboard data
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        scrollContent.removeAllViews();


        // Retrieve the leaderboard data from the database
        List<String> leaderboard = database.getLeaderboard(difficulty);

        //Check if leaderboard is empty
        if (leaderboard.isEmpty()){
            //If leaderboard is empty, show a message
            TextView textview = new TextView(this);
            textview.setText("No scores to show. Be the first one!");

            //Set layout parameters to center the TextView
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            params.gravity = Gravity.CENTER;
            textview.setLayoutParams(params);

            scrollContent.addView(textview);
        } else {

            // Inflate the layout containing the CardView and other UI elements
            LayoutInflater inflater = LayoutInflater.from(this);
            for (int i = 0; i < leaderboard.size(); i++) {
                String item = leaderboard.get(i);
                // Inflate the layout for each leaderboard entry
                View entryView = inflater.inflate(R.layout.leaderboard_item, scrollContent, false);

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

                // Find TextViews inside the inflated layout
                TextView entryNumberTextView = entryView.findViewById(R.id.entryNumberTextView);
                TextView usernameTextView = entryView.findViewById(R.id.usernameTextView);
                TextView scoreTextView = entryView.findViewById(R.id.scoreTextView);

                // Set values to TextViews
                entryNumberTextView.setText(String.valueOf(i + 1));
                String[] parts = item.split(": ");
                usernameTextView.setText(parts[0]);
                scoreTextView.setText(parts[1]);

                // Add the entryView to the parent LinearLayout
                scrollContent.addView(entryView);
            }
        }
    }


    public void goToDifficultyPage(View v) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);
        Intent i = new Intent(this, DifficultyPage.class);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        finish();

    }

    public void goToMenuPage(View v) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);
        v.startAnimation(animation);
        Intent i = new Intent(this, MenuPage.class);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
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
