package com.rabraghib.dev_mobile_labs.activity_08;

import com.rabraghib.dev_mobile_labs.R;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity08 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_08_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnToastShort).setOnClickListener(v -> {
            Toast.makeText(this, "Toast leger (courte durée)", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnToastLong).setOnClickListener(v -> {
            Toast.makeText(this, "Toast dure (longue durée)", Toast.LENGTH_LONG).show();
        });

        findViewById(R.id.btnDialog1).setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Boite de dialogue 1")
                .setIcon(R.mipmap.ic_launcher)
                .setMessage("Boite de dialogue avec un seul bouton")
                .setPositiveButton("OK", (d, w) -> {
                    Toast.makeText(this, "Vous avez cliqué OK", Toast.LENGTH_SHORT).show();
                })
                .show());

        findViewById(R.id.btnDialog2).setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Boite de dialogue 2")
                .setIcon(R.mipmap.ic_launcher)
                .setMessage("Boite de dialogue avec deux boutons")
                .setPositiveButton("Oui", (d, w) -> {
                    Toast.makeText(this, "Vous avez cliqué Oui", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Non", (d, w) -> {
                    Toast.makeText(this, "Vous avez cliqué Non", Toast.LENGTH_SHORT).show();
                })
                .show());

        findViewById(R.id.btnDialog3).setOnClickListener(v -> {
            EditText input = new EditText(this);
            input.setHint("Saisir du texte ici");
            new AlertDialog.Builder(this)
                    .setTitle("Boite de dialogue 3")
                    .setIcon(R.mipmap.ic_launcher)
                    .setMessage("Boite de dialogue avec trois boutons et une zone de saisie")
                    .setView(input)
                    .setPositiveButton("Valider", (d, w) -> {
                        Toast.makeText(this, "Texte saisi : " + input.getText(), Toast.LENGTH_SHORT)
                                .show();
                    })
                    .setNegativeButton("Annuler", (d, w) -> d.cancel())
                    .setNeutralButton("Aide", (d, w) -> {
                        Toast.makeText(this, "Ceci est une aide", Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });
    }
}