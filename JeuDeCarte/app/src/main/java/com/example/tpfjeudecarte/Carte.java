package com.example.tpfjeudecarte;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class Carte {
    private int nbr;

    public Carte(int nbr) {
        this.nbr = nbr;
    }

    public int getNbr() {
        return nbr;
    }

    //permet de cree une carte
    public void creactionCarte(LinearLayout parent, ArrayList<Carte> cartes, Context context) {

        TextView textView = new TextView(context);
        textView.setText( String.valueOf(cartes.get(0).getNbr()));
        cartes.remove(0);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -1, 1);
        params.setMargins(10,10,10,10);
        textView.setPadding(0,5,10,0);
        textView.setTextAlignment(View.TEXT_ALIGNMENT_TEXT_END);
        textView.setTextColor(Color.BLACK);
        textView.setTextSize(24);
        textView.setBackground(ContextCompat.getDrawable(context, R.drawable.background_carte));
        textView.setLayoutParams(params);
        parent.addView(textView);

    }


}
