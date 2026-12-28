package com.example.tpfjeudecarte;

import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Objects;
import java.util.Vector;

public class PileDeCarte {
    private int valeurPile;
    private Vector<Integer> pile;

    public PileDeCarte() {
        pile = new Vector<>();
    }

    //permet de verifier si on peut poser la carte ou non
    public boolean verification(TextView carte, String sense) {
        int valeurCarte = Integer.parseInt(carte.getText().toString());
        if (Objects.equals(sense, "Bas")){
            //mettre le parsInt dans une variable
            return valeurPile > valeurCarte || (valeurCarte-10) == valeurPile;
        }
        else if (Objects.equals(sense, "Haut")){
            return valeurPile < valeurCarte || (valeurCarte+10) == valeurPile;
        }
        return false;
    }

    public void ajouterCarte(int newCarte) {
        pile.add(newCarte);
    }

    public int getValeurPile() {
        return valeurPile;
    }

    public void setValeurPile(int valeurPile) {
        this.valeurPile = valeurPile;
    }

    public Vector<Integer> getPile() {
        return pile;
    }
}
