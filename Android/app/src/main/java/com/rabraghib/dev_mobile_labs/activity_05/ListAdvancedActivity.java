package com.rabraghib.dev_mobile_labs.activity_05;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rabraghib.dev_mobile_labs.R;

import java.util.ArrayList;
import java.util.List;

public class ListAdvancedActivity extends AppCompatActivity {
    private List<City> cityList;
    private CityAdapter adapter;

    String[] villes = {
            "Tanger", "Asila", "Larache", "Chefchaouen", "Fès",
            "Marrakech", "Safi", "Sidi Bennour", "El Jadida", "Casablanca",
            "El Hajeb", "Agadir", "Essaouira"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_05_list_advanced);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cityList = new ArrayList<>();
        for (String ville : villes) {
            cityList.add(new City(ville, R.drawable.chat));
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CityAdapter(cityList, new CityAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(int position) {
                showEditCityDialog(position);
            }

            @Override
            public void onDeleteClick(int position) {
                City removed = cityList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(ListAdvancedActivity.this, "Deleted: " + removed.getName(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onItemClick(int position) {
                Toast.makeText(getApplicationContext(), cityList.get(position).getName(), Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);

        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        fabAdd.setOnClickListener(v -> showAddCityDialog());
    }

    private void showAddCityDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add new city");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        builder.setView(input);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String cityName = input.getText().toString();
            if (!cityName.isEmpty()) {
                cityList.add(new City(cityName, R.drawable.chat));
                adapter.notifyItemInserted(cityList.size() - 1);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showEditCityDialog(int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit city");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setText(cityList.get(position).getName());
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newName = input.getText().toString();
            if (!newName.isEmpty()) {
                cityList.get(position).setName(newName);
                adapter.notifyItemChanged(position);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}