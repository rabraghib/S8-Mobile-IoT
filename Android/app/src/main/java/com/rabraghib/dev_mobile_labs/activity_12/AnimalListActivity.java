package com.rabraghib.dev_mobile_labs.activity_12;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.rabraghib.dev_mobile_labs.R;

public class AnimalListActivity extends AppCompatActivity {

    private GridView gridView;
    private List<Animal> animalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_12_animal_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        gridView = findViewById(R.id.grid_view);
        initializeAnimals();
        setupGridAdapter();
    }

    private void initializeAnimals() {
        animalList = new ArrayList<>();
        animalList.add(new Animal("Chat", R.drawable.chat, R.raw.chat, "Le chat est un animal domestique."));
        animalList.add(new Animal("Chien", R.drawable.chien, R.raw.chien, "Le chien est le meilleur ami de l'homme."));
        animalList.add(new Animal("Animal 1", R.drawable.i1, R.raw.a1, "Description de l'animal 1."));
        animalList.add(new Animal("Animal 2", R.drawable.i2, R.raw.a2, "Description de l'animal 2."));
        animalList.add(new Animal("Animal 3", R.drawable.i3, R.raw.a3, "Description de l'animal 3."));
        animalList.add(new Animal("Animal 4", R.drawable.i4, R.raw.a4, "Description de l'animal 4."));
        animalList.add(new Animal("Animal 5", R.drawable.i5, R.raw.a5, "Description de l'animal 5."));
        animalList.add(new Animal("Animal 6", R.drawable.i6, R.raw.a6, "Description de l'animal 6."));
        animalList.add(new Animal("Animal 7", R.drawable.i7, R.raw.a7, "Description de l'animal 7."));
    }

    private void setupGridAdapter() {
        List<Map<String, Object>> data = new ArrayList<>();
        for (Animal animal : animalList) {
            Map<String, Object> map = new HashMap<>();
            map.put("image", animal.getImageResId());
            data.add(map);
        }

        String[] from = { "image" };
        int[] to = { R.id.iv_animal_item };

        SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.activity_12_grid_item, from, to);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Animal selectedAnimal = animalList.get(position);
            Intent intent = new Intent(AnimalListActivity.this, AnimalDetailActivity.class);
            intent.putExtra("animal_data", selectedAnimal);
            startActivity(intent);
        });
    }
}