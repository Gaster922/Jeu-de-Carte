package com.example.tpfjeudecarte;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Partie {

    private LinearLayout suiteHaute,suiteBasse,mainsHaute,mainsBasse;
    private PileDeCarte pileDeCarte;
    Context context;

    public Partie(Context context, LinearLayout suiteHaute, LinearLayout suiteBasse, LinearLayout mainsHaute, LinearLayout mainsBasse, PileDeCarte pileDeCarte) {
        this.suiteHaute = suiteHaute;
        this.suiteBasse = suiteBasse;
        this.mainsHaute = mainsHaute;
        this.mainsBasse = mainsBasse;
        this.pileDeCarte = pileDeCarte;
        this.context = context;
    }

    public void verifierFinDePartie() {
        boolean peutJouer = false;

        for (int i = 0; i < mainsHaute.getChildCount(); i++) {
            LinearLayout temp = (LinearLayout) mainsHaute.getChildAt(i);
            for (int j = 0; j < temp.getChildCount(); j++) {
                TextView carteTextView = (TextView) temp.getChildAt(j);

                if (peutPoserCarte(carteTextView)) {
                    peutJouer = true;
                    break;
                }
            }
            if (peutJouer) break;
        }

        if (!peutJouer) {
            for (int i = 0; i < mainsBasse.getChildCount(); i++) {
                LinearLayout temp = (LinearLayout) mainsBasse.getChildAt(i);
                for (int j = 0; j < temp.getChildCount(); j++) {
                    TextView carteTextView = (TextView) temp.getChildAt(j);
                    if (peutPoserCarte(carteTextView)) {
                        peutJouer = true;
                        break;
                    }
                }
                if (peutJouer) break;
            }
        }

        System.out.println(peutJouer);

        if (!peutJouer) {
            ((MainActivity) context).endGame();
        }
    }

    private boolean peutPoserCarte(TextView valeurCarte) {

        for (int i = 0; i < suiteHaute.getChildCount(); i++) {
            LinearLayout temp = (LinearLayout) suiteHaute.getChildAt(i);
            for (int j = 0; j < temp.getChildCount(); j++) {
                View view = temp.getChildAt(j);
                if (view instanceof TextView) {
                    TextView suiteTextView = (TextView) temp.getChildAt(j);
                    int valeurPile = Integer.parseInt(suiteTextView.getText().toString());
                    pileDeCarte.setValeurPile(valeurPile);

                    if (pileDeCarte.verification(valeurCarte, "Bas")) {
                        return true;
                    }
                }
            }
        }

        for (int i = 0; i < suiteBasse.getChildCount(); i++) {
            LinearLayout temp = (LinearLayout) suiteBasse.getChildAt(i);
            for (int j = 0; j < temp.getChildCount(); j++) {
                View view = temp.getChildAt(j);
                if (view instanceof TextView) {
                    TextView suiteTextView = (TextView) temp.getChildAt(j);
                    int valeurPile = Integer.parseInt(suiteTextView.getText().toString());

                    pileDeCarte.setValeurPile(valeurPile);
                    if (pileDeCarte.verification(valeurCarte, "Haut")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
