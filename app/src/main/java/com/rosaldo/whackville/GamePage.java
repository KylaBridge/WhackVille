package com.rosaldo.whackville;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class GamePage extends AppCompatActivity {
    private ImageView startButton;
    private String selectedDifficulty;
    private String selectedCharacter;
    private int moleGenerationSpeed;
    private int gameDuration;
    private boolean isGameRunning = false;
    private CountDownTimer gameTimer;
    private ImageView moleImageView;
    private GridLayout gridLayout;
    private ImageView[] holeImageViews;
    private ImageView heart1, heart2, heart3, emptyHearts;
    private int lives = 3;
    private TextView difficultyTextView;
    private TextView timeTextView;
    private TextView scoreTextView;
    private int score = 0;
    private boolean moleClicked = true;
    private int normal_mole;
    private int dangerous_mole;
    private MediaPlayer mediaPlayer;

    private MediaPlayer goodMoleSound;
    private MediaPlayer badMoleSound;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.game_page);

        // Initialize view components
        initializeViews();

        MusicManager.pauseMusic();

        // Retrieve parameters from Intent
        Intent intent = getIntent();
        if (intent != null) {
            selectedDifficulty = intent.getStringExtra("DIFFICULTY");
            selectedCharacter = intent.getStringExtra("THEME");
            moleGenerationSpeed = intent.getIntExtra("MOLE GENERATION SPEED", 0);
            gameDuration = intent.getIntExtra("GAME_DURATION", 0);
        }

        // Update difficulty text view
        difficultyTextView.setText("Difficulty: " + selectedDifficulty);
        //display initial time view
        int initialDurationSeconds = gameDuration / 1000;
        timeTextView.setText("Time: " + initialDurationSeconds + " sec.");

        // Get references to all hole ImageViews
        getHoleImageViews();

        // Set game theme
        setGameTheme(selectedCharacter);

        // Set hearts UI
        updateHeartsUI();

        // Set click listener for start button
        startButton = findViewById(R.id.startButton);
        startButton.setVisibility(View.VISIBLE);
        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startButton.setVisibility(View.INVISIBLE);
                if (!isGameRunning) {
                    isGameRunning = true;
                    startGame();
                    startButton.setEnabled(false);
                }
            }
        });

    }

    // Initialize view components
    private void initializeViews() {
        emptyHearts = findViewById(R.id.emptyHearts);
        heart1 = findViewById(R.id.heart1);
        heart2 = findViewById(R.id.heart2);
        heart3 = findViewById(R.id.heart3);
        difficultyTextView = findViewById(R.id.difficultyTextView);
        timeTextView = findViewById(R.id.time_text_view);
        scoreTextView = findViewById(R.id.score_text_view);
        startButton = findViewById(R.id.startButton);
        moleImageView = findViewById(R.id.mole_image_view);
        gridLayout = findViewById(R.id.gridLayout);
        startButton = findViewById(R.id.startButton);
    }

    // Get references to all hole ImageViews
    private void getHoleImageViews() {
        int numHoles = 9;
        int[] holeIds = {R.id.iv_hole_1, R.id.iv_hole_2, R.id.iv_hole_3, R.id.iv_hole_4, R.id.iv_hole_5, R.id.iv_hole_6, R.id.iv_hole_7, R.id.iv_hole_8, R.id.iv_hole_9};
        holeImageViews = new ImageView[numHoles];
        for (int i = 0; i < numHoles; i++) {
            holeImageViews[i] = findViewById(holeIds[i]);
        }
    }

    // Set game theme
    private void setGameTheme(String character) {

        int backgroundResource, holeResource;

        // Initialize hit sound effects
        int goodMoleSoundResource = 0;
        int badMoleSoundResource = 0;

        // Initialize normal mole and dangerous mole resources
        int normalMoleResource, dangerousMoleResource;

        switch (character) {
            case "chick":
                showPopup(R.drawable.chickhint);
                backgroundResource = R.drawable.chickbackground;
                holeResource = R.drawable.chickhole;
                normalMoleResource = R.drawable.chickmole;
                dangerousMoleResource = R.drawable.dangerouschickmole;
                playBackgroundMusic(R.raw.chickbgm);
                goodMoleSoundResource = R.raw.goodchickwhack;
                badMoleSoundResource = R.raw.badchickwhack;

                break;
            case "bunny":
                showPopup(R.drawable.bunnyhint);
                backgroundResource = R.drawable.bunnybackground;
                holeResource = R.drawable.bunnyhole;
                normalMoleResource = R.drawable.bunnymole;
                dangerousMoleResource = R.drawable.dangerousbunnymole;
                playBackgroundMusic(R.raw.bunnybgm);
                goodMoleSoundResource = R.raw.goodbunnywhack;
                badMoleSoundResource = R.raw.evilbunnywhack;
                break;
            case "clown":
                showPopup(R.drawable.clownhint);
                backgroundResource = R.drawable.clownbackground;
                holeResource = R.drawable.clownhole;
                normalMoleResource = R.drawable.clownmole;
                dangerousMoleResource = R.drawable.dangerousclownmole;
                playBackgroundMusic(R.raw.clownbgm);
                goodMoleSoundResource = R.raw.goodclownwhack;
                badMoleSoundResource = R.raw.badclownwhack;
                break;
            default:
                backgroundResource = R.drawable.clownbackground;
                holeResource = R.drawable.clownhole;
                normalMoleResource = R.drawable.chickmole;
                dangerousMoleResource = R.drawable.dangerouschickmole;
                playBackgroundMusic(R.raw.clownbgm);
                break;
        }
        // Set mole appearance
        setBackground(backgroundResource);
        setHoleAppearance(holeResource);
        normal_mole = normalMoleResource;
        dangerous_mole = dangerousMoleResource;

        // Initialize hit sound effects
        goodMoleSound = MediaPlayer.create(this, goodMoleSoundResource);
        badMoleSound = MediaPlayer.create(this, badMoleSoundResource);
    }

    // Method to play sound effect for good mole hit
    private void playGoodMoleHitSound() {
        if (goodMoleSound != null) {
            goodMoleSound.start();
        }
    }

    // Method to play sound effect for bad mole hit
    private void playBadMoleHitSound() {
        if (badMoleSound != null) {
            badMoleSound.start();
        }
    }

    // Method to play background music
    private void playBackgroundMusic(int bgMusicResource) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        // Start playing background music
        mediaPlayer = MediaPlayer.create(this, bgMusicResource);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();
    }

    // Method to stop background music
    private void stopBackgroundMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    // Set background image based on resource ID
    private void setBackground(int resourceId) {
        findViewById(android.R.id.content).setBackgroundResource(resourceId);
    }

    // Set hole appearance based on resource ID
    private void setHoleAppearance(int resourceId) {
        for (ImageView holeImageView : holeImageViews) {
            holeImageView.setImageResource(resourceId);
        }
    }

    // Set mole appearance based on resource ID
    private void setMoleAppearance(int resourceId) {
        if (resourceId == normal_mole || resourceId == dangerous_mole) {
            moleImageView.setImageResource(resourceId);
        }
    }

    // Update hearts UI based on the number of lives
    private void updateHeartsUI() {
        switch (lives) {
            case 3:
                heart3.setVisibility(View.VISIBLE);
                heart2.setVisibility(View.INVISIBLE);
                heart1.setVisibility(View.INVISIBLE);
                emptyHearts.setVisibility(View.INVISIBLE);
                break;
            case 2:
                heart3.setVisibility(View.INVISIBLE);
                heart2.setVisibility(View.VISIBLE);
                heart1.setVisibility(View.INVISIBLE);
                emptyHearts.setVisibility(View.INVISIBLE);
                break;
            case 1:
                heart3.setVisibility(View.INVISIBLE);
                heart2.setVisibility(View.INVISIBLE);
                heart1.setVisibility(View.VISIBLE);
                emptyHearts.setVisibility(View.INVISIBLE);
                break;
            case 0:
                heart3.setVisibility(View.INVISIBLE);
                heart2.setVisibility(View.INVISIBLE);
                heart1.setVisibility(View.INVISIBLE);
                emptyHearts.setVisibility(View.VISIBLE);
                break;
        }
    }

    // Start the game
    private void startGame() {
        initializeGame();
        startTimer();
        startMoleGeneration();
    }

    // Initialize game variables
    private void initializeGame() {
        score = 0;
        lives = 3;
        scoreTextView.setText("Score: " + score);
    }

    // Start game timer
    private void startTimer() {
        gameTimer = new CountDownTimer(gameDuration, 1000) {
            public void onTick(long millisUntilFinished) {
                long remainingSeconds = millisUntilFinished / 1000;
                timeTextView.setText("Time: " + remainingSeconds + " sec.");
            }

            public void onFinish() {

                endGame();
            }
        }.start();
    }

    // Start mole generation
    private void startMoleGeneration() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (isGameRunning && !Thread.currentThread().isInterrupted()) {
                    try {
                        Thread.sleep(moleGenerationSpeed);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (isGameRunning) {
                                if (!moleClicked) {
                                    handleMissedMole();
                                }
                                moleClicked = false; // Reset moleClicked flag
                                setMoleInHole();
                            }
                        }
                    });
                }
            }
        }).start();
    }


    // Set mole in a random hole
    private void setMoleInHole() {
        Random random = new Random();
        int holeIndex = random.nextInt(holeImageViews.length);
        ImageView selectedHole = holeImageViews[holeIndex];
        // Calculate the position of the mole relative to the GridLayout
        int moleX = selectedHole.getLeft() + (selectedHole.getWidth() - moleImageView.getWidth()) / 2;
        int moleY = selectedHole.getTop() + (selectedHole.getHeight() - moleImageView.getHeight()) / 2;
        // Set mole image to appear in the selected hole
        moleImageView.setX(gridLayout.getX() + moleX);
        moleImageView.setY(gridLayout.getY() + moleY);
        moleImageView.setElevation(10); // Adjust the elevation value as needed

        // Decide whether it's a regular mole or a dangerous mole
        boolean isDangerousMole = random.nextBoolean();
        int moleResource;
        if (isDangerousMole) {
            moleResource = dangerous_mole;
        } else {
            moleResource = normal_mole;
        }
        setMoleAppearance(moleResource);
        moleImageView.setVisibility(View.VISIBLE);
    }

    // Handle when a mole is missed
    private void handleMissedMole() {
        if (isDangerousMole()) {
            // Increase score if it's a dangerous mole and it's missed
            score++;
            scoreTextView.setText("Score: " + score);
        } else {
            // Reduce lives only if it's not a dangerous mole
            lives--;
            updateHeartsUI();
            if (lives == 0) {
                endGame();
            }
        }
    }

    // Handle when a dangerous mole is clicked
    private void handleDangerousMoleClick() {
        lives--;
        updateHeartsUI();
        if (lives == 0) {
            endGame();
        }
    }

    // Check if the clicked mole is a dangerous mole
    private boolean isDangerousMole() {
        // Check if the drawable resource of the moleImageView matches the resource ID
        // of the dangerous mole image associated with the current theme
        return moleImageView.getDrawable().getConstantState().equals(
                getResources().getDrawable(dangerous_mole).getConstantState());
    }


    //Handle mole click
// Handle mole click
    private void handleMoleClicked() {
        // Check if it's a dangerous mole
        if (isDangerousMole()) {
            handleDangerousMoleClick();
            // Play sound effect for bad mole
            playBadMoleHitSound();
        } else {
            score++;
            scoreTextView.setText("Score: " + score);
            // Play sound effect for good mole
            playGoodMoleHitSound();
        }
    }

    // End the game
    private void endGame() {
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        openGameOverDialog(score);
    }

    private void openGameOverDialog(int finalScore) {
        GameOverDialogBox gameOverDialogBox = GameOverDialogBox.newInstance(finalScore, selectedDifficulty);
        gameOverDialogBox.setCancelable(false);
        gameOverDialogBox.show(getSupportFragmentManager(), "example dialog");
    }

    // Handle mole click
    public void onMoleClick(View view) {
        if (isGameRunning) {
            handleMoleClicked();
            moleImageView.setVisibility(View.INVISIBLE);
            moleClicked = true;
        }
    }

    public void replayGame() {
        // Reset game state
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
        }

        // Reset score and lives
        score = 0;
        lives = 3;
        updateHeartsUI();
        scoreTextView.setText("Score: " + score);

        // Reset mole appearance
        moleImageView.setVisibility(View.INVISIBLE);

        // Call the click listener of the start button
        startButton.performClick();
    }

    //Popup GIF
    public void showPopup(final int gifResource) {
        // Show the popup
        final Popup dialog = new Popup(GamePage.this, gifResource);
        dialog.show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopBackgroundMusic();
        MusicManager.pauseMusic();
    }

    @Override
    protected void onResume() {
        super.onResume();

        switch (selectedCharacter) {
            case "chick":
                playBackgroundMusic(R.raw.chickbgm);
                break;
            case "bunny":
                playBackgroundMusic(R.raw.bunnybgm);
                break;
            case "clown":
                playBackgroundMusic(R.raw.clownbgm);
                break;
            default:
                MusicManager.startMusic(this);
                break;
        }
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (isGameRunning) {
            Toast.makeText(this, "Cannot go back while the game is running", Toast.LENGTH_SHORT).show();
            // If the game is running, do nothing on back press

 //       }
//            if else (openGameOverDialog) {
//                    Toast.makeText(this, "Cannot go back while the game is running", Toast.LENGTH_SHORT).show();
//
       } else {
            Intent intent = new Intent(this, CharacterSelectPage.class);

            // Predefined values for mole generation speed and game duration
            int moleGenerationSpeed = 0;
            int gameDuration = 0;

            // Set mole generation speed and game duration based on the selected difficulty
            switch (selectedDifficulty) {
                case "EASY":
                    moleGenerationSpeed = 2100;
                    gameDuration = 70000;
                    break;
                case "MEDIUM":
                    moleGenerationSpeed = 1000;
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
            intent.putExtra("DIFFICULTY", selectedDifficulty);
            intent.putExtra("MOLE GENERATION SPEED", moleGenerationSpeed);
            intent.putExtra("GAME_DURATION", gameDuration);

            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Release MediaPlayer resources
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        stopBackgroundMusic();
        MusicManager.startMusic(this);
    }

}
