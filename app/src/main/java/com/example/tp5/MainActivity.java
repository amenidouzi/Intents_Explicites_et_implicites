package com.example.tp5;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPrenom, etPoids, etTaille;
    private Button btnCalculer;
    private RadioButton rbHomme, rbFemme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Récupération des composants XML
        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);

        btnCalculer = findViewById(R.id.btnCalculer);

        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);

        // Action du bouton CALCULER
        btnCalculer.setOnClickListener(v -> {

            String prenom = etPrenom.getText().toString().trim();
            String p = etPoids.getText().toString().trim().replace(",", ".");
            String t = etTaille.getText().toString().trim().replace(",", ".");

            // Vérification des champs
            if (prenom.isEmpty() || p.isEmpty() || t.isEmpty()) {
                Toast.makeText(this,
                        "Remplir tous les champs",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {

                float poids = Float.parseFloat(p);
                float taille = Float.parseFloat(t);

                if (poids <= 0 || taille <= 0) {
                    Toast.makeText(this,
                            "Valeurs invalides",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Calcul de l'IMC
                float imc = poids / (taille * taille);

                // Récupération du sexe
                String sexe = rbHomme.isChecked() ? "Homme" : "Femme";

                // Passage vers la deuxième Activity
                Intent i = new Intent(MainActivity.this, resultat.class);

                i.putExtra("prenom", prenom);
                i.putExtra("imc", (double) imc);
                i.putExtra("sexe", sexe);

                startActivity(i);

            } catch (NumberFormatException e) {

                Toast.makeText(this,
                        "Entrer des nombres valides",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
