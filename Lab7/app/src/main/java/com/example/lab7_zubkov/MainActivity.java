package com.example.lab7_zubkov;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mpCar;
    private MediaPlayer mpTrain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton btnCar = findViewById(R.id.car_image);
        ImageButton btnTrain = findViewById(R.id.train_image);

        mpCar = MediaPlayer.create(this, R.raw.car_sound);
        mpTrain = MediaPlayer.create(this, R.raw.train_sound);

        btnCar.setOnClickListener(v -> playExclusive(mpCar, mpTrain));
        btnTrain.setOnClickListener(v -> playExclusive(mpTrain, mpCar));
    }

    private void playExclusive(MediaPlayer targetPlayer, MediaPlayer otherPlayer) {
        if (otherPlayer != null && otherPlayer.isPlaying()) {
            otherPlayer.pause();
            otherPlayer.seekTo(0);
        }

        if (targetPlayer != null) {
            if (targetPlayer.isPlaying()) {
                targetPlayer.seekTo(0);
            }
            targetPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mpCar != null) {
            mpCar.release();
            mpCar = null;
        }
        if (mpTrain != null) {
            mpTrain.release();
            mpTrain = null;
        }
    }
}