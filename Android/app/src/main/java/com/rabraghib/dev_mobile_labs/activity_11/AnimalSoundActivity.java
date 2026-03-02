package com.rabraghib.dev_mobile_labs.activity_11;

import com.rabraghib.dev_mobile_labs.R;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AnimalSoundActivity extends AppCompatActivity {

    private ImageView ivChat;
    private ImageView ivChien;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_11_animal_sound);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ivChat = findViewById(R.id.iv_chat);
        ivChien = findViewById(R.id.iv_chien);

        ivChat.setOnClickListener(v -> {
            Toast.makeText(AnimalSoundActivity.this, "coucou chat", Toast.LENGTH_SHORT).show();
            playSound(R.raw.chat);
        });

        ivChien.setOnClickListener(v -> {
            Toast.makeText(AnimalSoundActivity.this, "coucou chien", Toast.LENGTH_SHORT).show();
            playSound(R.raw.chien);
        });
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