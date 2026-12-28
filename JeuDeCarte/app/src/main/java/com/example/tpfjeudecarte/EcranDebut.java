package com.example.tpfjeudecarte;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class EcranDebut extends AppCompatActivity {

    Button commencer;
    TextView meilleurScore;
    Ecouteur ec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ecran_debut);

        commencer = findViewById(R.id.Demarrer);
        meilleurScore = findViewById(R.id.MeilleurScore);

        Ecouteur ec = new Ecouteur();
        commencer.setOnClickListener(ec);

        afficherMeilleurScore();
    }

    public class Ecouteur implements View.OnClickListener {

        @Override
        public void onClick(View source) {

            if (source == commencer) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        }
    }

    public void afficherMeilleurScore() {
        GestionBD db = GestionBD.getInstance(this);
        db.ouvrireConnexion();
        int score = db.retournerMeilleurScore();
        db.fermerConnexion();
        meilleurScore.setText(score + "");
    }
}