package com.rosaldo.whackville;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

public class Popup extends Dialog {
    private ImageView gifImageView;
    private int gifResource;

    public Popup(Context context, int gifResource) {
        super(context);
        this.gifResource = gifResource;

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.popup_gif);
        getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);

        gifImageView = findViewById(R.id.popupGif);

        // Load the GIF into the ImageView using Glide
        Glide.with(getContext())
                .load(gifResource)
                .into(gifImageView);

        // Set the background of the dialog to be transparent
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        // Set the click listener to dismiss the dialog when clicked anywhere outside the ImageView
        findViewById(android.R.id.content).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }
}