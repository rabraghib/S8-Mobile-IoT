package com.rabraghib.dev_mobile_labs.activity_05;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rabraghib.dev_mobile_labs.R;

import java.util.ArrayList;
import java.util.Arrays;

public class GridActivity extends AppCompatActivity {
    String[] paysArray = {
        "Maroc", "France", "Espagne", "Allemagne", "Italie",
        "Portugal", "Royaume-Uni", "États-Unis", "Canada", "Brésil",
        "Argentine", "Japon", "Chine", "Inde", "Australie",
        "Égypte", "Afrique du Sud", "Turquie", "Russie", "Mexique",
        "Corée du Sud", "Arabie Saoudite", "Tunisie", "Algérie", "Sénégal",
        "Colombie", "Pérou", "Chili", "Suisse", "Belgique",
        "Pays-Bas", "Suède", "Norvège", "Danemark", "Finlande",
        "Pologne", "Grèce", "Irlande", "Autriche", "Nigeria",
        "Ghana", "Kenya", "Éthiopie", "Thaïlande", "Vietnam"
    };
    ArrayAdapter<String> adapter;
    ArrayList<String> pays = new ArrayList<>(Arrays.asList(paysArray));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_05_grid);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, pays);
        GridView grid = (GridView) findViewById(R.id.grid);
        grid.setAdapter(adapter);
        grid.setOnItemClickListener((parent, view, position, id) -> {
            String selected = pays.get(position);
            new AlertDialog.Builder(this)
                .setTitle(selected)
                .setItems(new String[] { "Modifier", "Supprimer" }, (d, which) -> {
                    if (which == 0) {
                        showEditDialog(position);
                    } else {
                        pays.remove(position);
                        adapter.notifyDataSetChanged();
                    }
                }).show();
        });

        findViewById(R.id.fab_add).setOnClickListener(v -> showAddDialog());
    }

    void showAddDialog() {
        EditText input = new EditText(this);
        input.setHint("Nom du pays");
        new AlertDialog.Builder(this)
            .setTitle("Ajouter un pays")
            .setView(input)
            .setPositiveButton("Ajouter", (d, w) -> {
                String name = input.getText().toString().trim();
                if (name.isEmpty()) return;
                pays.add(name);
                adapter.notifyDataSetChanged();
            })
            .setNegativeButton("Annuler", null).show();
    }

    void showEditDialog(int position) {
        EditText input = new EditText(this);
        input.setText(pays.get(position));
        new AlertDialog.Builder(this)
            .setTitle("Modifier le pays")
            .setView(input)
            .setPositiveButton("Modifier", (d, w) -> {
                String name = input.getText().toString().trim();
                if (name.isEmpty()) return;
                pays.set(position, name);
                adapter.notifyDataSetChanged();
            })
            .setNegativeButton("Annuler", null).show();
    }
}