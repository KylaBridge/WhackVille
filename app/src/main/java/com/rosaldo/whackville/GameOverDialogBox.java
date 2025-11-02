package com.rosaldo.whackville;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Objects;

public class GameOverDialogBox extends AppCompatDialogFragment {
    private static final String ARG_FINAL_SCORE = "finalScore";
    private static final String ARG_DIFFICULTY = "difficulty";
    private EditText enterUsername;

    public static GameOverDialogBox newInstance(int finalScore, String difficulty) {
        GameOverDialogBox fragment = new GameOverDialogBox();
        Bundle args = new Bundle();
        args.putInt(ARG_FINAL_SCORE, finalScore);
        args.putString(ARG_DIFFICULTY, difficulty);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        // Inflate the dialog layout
        LayoutInflater inflater = getActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.gameover_db, null);

        // Get references to components inside layoutdialog
        TextView finalScoreTextView = view.findViewById(R.id.finalScoreTextView);
        enterUsername = view.findViewById(R.id.usernameET);
        Button replayButton = view.findViewById(R.id.replay_button);
        Button enterButton = view.findViewById(R.id.enter_button);

        // Retrieve final score and display it
        Bundle args = getArguments();
        if (args != null) {
            int finalScore = args.getInt(ARG_FINAL_SCORE);
            finalScoreTextView.setText("Final Score: " + finalScore);
        }

        // Set click listeners for buttons
        replayButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Call the replayGame method of GamePage activity
                ((GamePage) requireActivity()).replayGame();
                dismiss(); // Dismiss the dialog after clicking replay
            }
        });

        enterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = enterUsername.getText().toString().trim();
                if (username.isEmpty()) {
                    // Username is empty, show toast message
                    Toast.makeText(getActivity(), "Username cannot be empty", Toast.LENGTH_SHORT).show();
                } else {
                    // Valid username provided, dismiss the dialog
                    dismiss();

                    int finalScore = getArguments().getInt(ARG_FINAL_SCORE);
                    String difficulty = getArguments().getString(ARG_DIFFICULTY);

                    // Insert score and username into the respective leaderboard based on the difficulty
                    Database dbHelper = new Database(requireActivity());
                    switch (Objects.requireNonNull(difficulty)) {
                        case "EASY":
                            dbHelper.insertScoreEasy(username, finalScore);
                            break;
                        case "MEDIUM":
                            dbHelper.insertScoreNormal(username, finalScore);
                            break;
                        case "HARD":
                            dbHelper.insertScoreHard(username, finalScore);
                            break;
                    }

                    // Show the leaderboard after saving the score
                    Intent leaderboardIntent = new Intent(requireActivity(), LeaderboardView.class);
                    leaderboardIntent.putExtra("difficulty", difficulty);
                    startActivity(leaderboardIntent);
                }
            }
        });

        // Create AlertDialog
        builder.setView(view);
        AlertDialog dialog = builder.create();

        // Make the background of the dialog window transparent
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        return dialog;
    }


}



