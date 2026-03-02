package com.rabraghib.dev_mobile_labs;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rabraghib.dev_mobile_labs.activity_02.Activity02;
import com.rabraghib.dev_mobile_labs.activity_03.Activity03;
import com.rabraghib.dev_mobile_labs.activity_04.Activity04;
import com.rabraghib.dev_mobile_labs.activity_05.Activity05;
import com.rabraghib.dev_mobile_labs.activity_06.Activity06;
import com.rabraghib.dev_mobile_labs.activity_08.Activity08;
import com.rabraghib.dev_mobile_labs.activity_09.CardViews;
import com.rabraghib.dev_mobile_labs.activity_11.AnimalSoundActivity;
import com.rabraghib.dev_mobile_labs.activity_11.NumberSoundActivity;
import com.rabraghib.dev_mobile_labs.activity_12.AnimalListActivity;
import com.rabraghib.dev_mobile_labs.activity_12_menu.AboutActivity;
import com.rabraghib.dev_mobile_labs.activity_12_menu.ContactActivity;
import com.rabraghib.dev_mobile_labs.maps.MapsActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Basic Activities
        findViewById(R.id.btn_activity_02).setOnClickListener(v -> startActivity(new Intent(this, Activity02.class)));
        findViewById(R.id.btn_activity_03).setOnClickListener(v -> startActivity(new Intent(this, Activity03.class)));
        findViewById(R.id.btn_activity_04).setOnClickListener(v -> startActivity(new Intent(this, Activity04.class)));
        findViewById(R.id.btn_activity_05).setOnClickListener(v -> startActivity(new Intent(this, Activity05.class)));
        findViewById(R.id.btn_activity_06).setOnClickListener(v -> startActivity(new Intent(this, Activity06.class)));
        findViewById(R.id.btn_activity_08).setOnClickListener(v -> startActivity(new Intent(this, Activity08.class)));
        findViewById(R.id.btn_activity_09).setOnClickListener(v -> startActivity(new Intent(this, CardViews.class)));

        // Complex Activities
        findViewById(R.id.btn_activity_11_animal)
                .setOnClickListener(v -> startActivity(new Intent(this, AnimalSoundActivity.class)));
        findViewById(R.id.btn_activity_11_number)
                .setOnClickListener(v -> startActivity(new Intent(this, NumberSoundActivity.class)));
        findViewById(R.id.btn_activity_12)
                .setOnClickListener(v -> startActivity(new Intent(this, AnimalListActivity.class)));

        findViewById(R.id.btn_fingerprint)
                .setOnClickListener(v -> startActivity(
                        new Intent(this, com.rabraghib.dev_mobile_labs.fingerprint.MainActivity.class)));

        findViewById(R.id.btn_maps)
                .setOnClickListener(v -> startActivity(new Intent(this, MapsActivity.class)));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.test, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.a1) {
            startActivity(new Intent(this, ContactActivity.class));
        }
        if (id == R.id.a2) {
            startActivity(new Intent(this, AboutActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}