package com.rabraghib.dev_mobile_labs.activity_12;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.rabraghib.dev_mobile_labs.R;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AnimalDetailActivity extends AppCompatActivity {

  private ImageView imageView;
  private TextView textView;
  private Button btnPlaySound;
  private MediaPlayer mediaPlayer;
  private int soundResId;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_12_animal_detail);
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
      Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
      v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
      return insets;
    });

    imageView = findViewById(R.id.iv_animal_detail);
    textView = findViewById(R.id.tv_animal_description);
    btnPlaySound = findViewById(R.id.btn_play_sound);

    Animal animal = (Animal) getIntent().getSerializableExtra("animal_data");

    if (animal != null) {
      imageView.setImageResource(animal.getImageResId());
      textView.setText(animal.getDescription());
      soundResId = animal.getSoundResId();
      setTitle(animal.getName());
    } else {
      Toast.makeText(this, "Error loading animal data", Toast.LENGTH_SHORT).show();
      finish();
    }

    btnPlaySound.setOnClickListener(v -> playSound());
  }

  private void playSound() {
    if (soundResId != 0) {
      if (mediaPlayer != null) {
        mediaPlayer.release();
      }
      mediaPlayer = MediaPlayer.create(this, soundResId);
      mediaPlayer.start();
      mediaPlayer.setOnCompletionListener(mp -> {
        mp.release();
        mediaPlayer = null;
      });
    } else {
      Toast.makeText(this, "No sound available", Toast.LENGTH_SHORT).show();
    }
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
