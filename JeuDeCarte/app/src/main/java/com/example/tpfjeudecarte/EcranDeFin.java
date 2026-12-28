package com.example.tpfjeudecarte;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class EcranDeFin extends AppCompatActivity {

    Button recommencer;
    TextView pointTotal;
    MainActivity mainActivity;
    int point;

    Ecouteur ec;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ecran_de_fin);

        recommencer =findViewById(R.id.Recommencer);
        pointTotal = findViewById(R.id.ScoreFinal);

        Intent intent = getIntent();
        point = intent.getIntExtra("Point", 0);

        pointTotal.setText(point + "");

        Ecouteur ec = new Ecouteur();

        recommencer.setOnClickListener(ec);
    }

    public class Ecouteur implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            Intent i = new Intent(getBaseContext(), MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
        }
    }

}