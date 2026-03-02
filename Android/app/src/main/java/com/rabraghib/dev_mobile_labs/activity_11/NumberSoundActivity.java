package com.rabraghib.dev_mobile_labs.activity_11;

import com.rabraghib.dev_mobile_labs.R;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NumberSoundActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_11_number_sound);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupNumberListeners();
    }

    private void setupNumberListeners() {
        int[] ids = {
                R.id.iv_1, R.id.iv_2, R.id.iv_3,
                R.id.iv_4, R.id.iv_5, R.id.iv_6,
                R.id.iv_7, R.id.iv_8, R.id.iv_9
        };

        int[] sounds = {
                R.raw.a1, R.raw.a2, R.raw.a3,
                R.raw.a4, R.raw.a5, R.raw.a6,
                R.raw.a7, R.raw.a8, R.raw.a9
        };

        for (int i = 0; i < ids.length; i++) {
            int soundResource = sounds[i];
            ImageView iv = findViewById(ids[i]);
            iv.setOnClickListener(v -> playSound(soundResource));
        }
    }

    private void playSound(int soundResId) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        mediaPlayer = MediaPlayer.create(this, soundResId);
        mediaPlayer.start();
        mediaPlayer.setOnCompletionListener(mp -> {
            mp.release();
            mediaPlayer = null;
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}