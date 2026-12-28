package com.example.tpfjeudecarte;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Vector;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    LinearLayout parentEnTete, parentSuite, parentMains, suiteHaute, suiteBasse, mainsHaute, mainsBasse;
    Ecouteur ec = new Ecouteur();
    Chronometer chronometer;
    TextView timer, carteRestant, nbrPoint;
    Carte carte;
    Point point;
    PileDeCarte pileDeCarte;
    ArrayList<Carte> carteTotal;
    EcranDeFin ecranDeFin;
    Partie partie;
    private int nbrCarteMains;
    private int nbrCarteTotal = 97;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        parentEnTete = findViewById(R.id.EnTete);
        suiteHaute = findViewById(R.id.SuiteHaute);
        suiteBasse = findViewById(R.id.SuiteBasse);
        parentMains = findViewById(R.id.ParentMains);
        mainsHaute = findViewById(R.id.MainsHaute);
        mainsBasse = findViewById(R.id.MainsBasse);
        chronometer = findViewById(R.id.simpleChronometer);
        nbrPoint = findViewById(R.id.Score);
        carteRestant = findViewById(R.id.NbrCarte);

        carteRestant.setText(nbrCarteTotal + "");

        carteTotal = new ArrayList<Carte>();

        pileDeCarte = new PileDeCarte();
        partie = new Partie(this,suiteHaute,suiteBasse,mainsHaute,mainsBasse,pileDeCarte);
        point = new Point();

        nbrCarteMains = 8;

        for (int i = 1; i <= nbrCarteTotal; i++){
            carte = new Carte(i);
            carteTotal.add(carte);
        }

        melanger();

        doStart();

        ecranDeFin = new EcranDeFin();

        creationEcouteur();
    }

    public class Ecouteur implements View.OnTouchListener, View.OnDragListener {

        TextView carteActuelle = null;
        TextView carteArriver = null;
        @Override
        public boolean onDrag(View source, DragEvent event) {

            //if (source.getParent() == parentMains) {
                switch (event.getAction()) {

                    case DragEvent.ACTION_DRAG_ENTERED:
                        //le jeton rester sur le colonne de depart
                        carteActuelle = (TextView) event.getLocalState();
                        //source.setBackground(getDrawable(R.drawable.background_contenant_carte));

                        break;

                    case DragEvent.ACTION_DRAG_EXITED:
                        //.setBackground(getDrawable(R.drawable.background_carte));
                        break;

                    case DragEvent.ACTION_DROP:
                        if (source.getParent() == suiteHaute || source.getParent() == suiteBasse) {

                            //conlone ou je suis rendu
                            LinearLayout conteneur = (LinearLayout)source;
                                for (int i = 0; i < conteneur.getChildCount(); i++){
                                    if (conteneur.getChildAt(i) instanceof TextView)
                                        carteArriver = (TextView) conteneur.getChildAt(i);
                                }

                            pileDeCarte.setValeurPile(Integer.parseInt(carteArriver.getText().toString()));
                            if (pileDeCarte.verification(carteActuelle, conteneur.getTag().toString())){
                                //source.setBackground(getDrawable(R.drawable.background_carte));

                                //aller chercher le conteneur d'origine
                                LinearLayout parent = (LinearLayout) carteActuelle.getParent();
                                //enlever le jeton de conteneur
                                parent.removeView(carteActuelle);

                                pileDeCarte.ajouterCarte(Integer.parseInt(carteArriver.getText().toString()));

                                conteneur.removeView(carteArriver);

                                //ajoute le jeton
                                conteneur.addView(carteActuelle);
                                //remet le jeton visible
                                carteActuelle.setVisibility(View.VISIBLE);
                                nbrCarteMains--;
                                nbrCarteTotal--;

                                carteRestant.setText(nbrCarteTotal + "");

                                if (nbrCarteMains == 6) {
                                    pioche();
                                    nbrCarteMains = 8;
                                }
                                point.setNbrPoint(1000);
                                break;
                            }
                        }

                    case DragEvent.ACTION_DRAG_ENDED:
                        carteActuelle.setVisibility(View.VISIBLE);
                        partie.verifierFinDePartie();
                        nbrPoint.setText(point.getNbrPoint() + "");

                }
            return true;
        }

        @Override
        public boolean onTouch(View source, MotionEvent event) {
            if (source.getParent().getParent().getParent() == parentMains) {
                View.DragShadowBuilder shadowBuilder = new View.DragShadowBuilder(source);
                source.startDragAndDrop(null, shadowBuilder,source,0);
                source.setVisibility(View.INVISIBLE);
                return true;
            }
            return false;
        }
    }

    //permet de cree les ecouteurs
    public void creationEcouteur() {

        for (int i = 0; i < mainsHaute.getChildCount(); i++) {
            if (mainsHaute.getChildAt(i) instanceof LinearLayout) {
                LinearLayout temp = (LinearLayout) mainsHaute.getChildAt(i);
                carte.creactionCarte(temp, carteTotal, this);
                for (int j = 0; j < temp.getChildCount(); j++) {
                    temp.setOnDragListener(ec);
                    temp.getChildAt(j).setOnTouchListener(ec);
                }
            }
        }

        for (int i = 0; i < mainsBasse.getChildCount(); i++) {
            if (mainsBasse.getChildAt(i) instanceof LinearLayout) {
                LinearLayout temp = (LinearLayout) mainsBasse.getChildAt(i);
                carte.creactionCarte(temp, carteTotal, this);
                for (int j = 0; j < temp.getChildCount(); j++) {
                    temp.setOnDragListener(ec);
                    temp.getChildAt(j).setOnTouchListener(ec);
                }
            }
        }

        for (int i = 0; i < suiteHaute.getChildCount(); i++) {
            if (suiteHaute.getChildAt(i) instanceof LinearLayout) {
                LinearLayout temp = (LinearLayout) suiteHaute.getChildAt(i);
                for (int j = 0; j < temp.getChildCount(); j++) {
                    temp.setOnDragListener(ec);
                }
            }
        }

        for (int i = 0; i < suiteBasse.getChildCount(); i++) {
            if (suiteBasse.getChildAt(i) instanceof LinearLayout) {
                LinearLayout temp = (LinearLayout) suiteBasse.getChildAt(i);
                for (int j = 0; j < temp.getChildCount(); j++) {
                    temp.setOnDragListener(ec);
                }
            }
        }

    }

    //permet de melanger la pioche
    public void melanger() {
        Collections.shuffle(carteTotal);
    }

    //methode pour piocher des cartes
    private void pioche() {
        for (int i = 0; i < mainsHaute.getChildCount(); i++) {
            LinearLayout temp = (LinearLayout) mainsHaute.getChildAt(i);
            if (temp.getChildCount() == 0) {
                carte.creactionCarte(temp, carteTotal, this);
                temp.setOnDragListener(ec);
                temp.getChildAt(0).setOnTouchListener(ec);
            }
        }

        for (int i = 0; i < mainsBasse.getChildCount(); i++) {
            LinearLayout temp = (LinearLayout) mainsBasse.getChildAt(i);
            if (temp.getChildCount() == 0) {
                carte.creactionCarte(temp, carteTotal, this);
                temp.setOnDragListener(ec);
                temp.getChildAt(0).setOnTouchListener(ec);
            }
        }
    }

    private void timer(long totalMilliseconds) {
        long totalSecs = totalMilliseconds / 1000;
        // Show Info
        long hours = totalSecs / 3600;
        long minutes = (totalSecs % 3600) / 60;
        long seconds = totalSecs % 60;
    }

    //methode pour lancer le chrono
    private void doStart()  {
        // Returns milliseconds since system boot, including time spent in sleep.
        long elapsedRealtime = SystemClock.elapsedRealtime();
        // Set the time that the count-up timer is in reference to.
        this.chronometer.setBase(elapsedRealtime);
        this.chronometer.start();
        this.timer(elapsedRealtime);
    }

    //Methode pour enregistrer le score a la fin du jeu
    public void endGame() {
        int points = point.getNbrPoint();
        GestionBD db = GestionBD.getInstance(this);
        db.ouvrireConnexion();
        db.ajouterScore(points);
        db.fermerConnexion();

        Intent intent = new Intent(MainActivity.this, EcranDeFin.class);
        intent.putExtra("Point", points);
        startActivity(intent);
        finish();
    }

}