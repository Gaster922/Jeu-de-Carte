package com.example.tpfjeudecarte;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.Vector;


public class GestionBD extends SQLiteOpenHelper {

    //instance unique de la classe Singleton GestionBD
    private static GestionBD instance;
    private SQLiteDatabase database;


    // méthode de base pour un Singleton
    public static GestionBD getInstance(Context contexte) {
        if (instance == null)
            instance = new GestionBD(contexte);
        return instance;
    }


    private GestionBD(Context context) {
        super(context, "app", null, 1);
    }

    /// appele seulement une fois losrqu'on installe l'app une fois seulement
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE score (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "point INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    public void ouvrireConnexion() {
        database = this.getWritableDatabase();
    }

    public void fermerConnexion() {
        database.close();
    }

    public void ajouterScore(int point) {
        ContentValues cv = new ContentValues();
        cv.put("point", point);

        database.insert("score", null, cv);
    }

    //retourne le meilleur score
    public int retournerMeilleurScore() {
        //Cursor requete = database.query( "evaluation" , new String[]{"nom"}, null,null,null, null, "etoile DESC", "3");
        Cursor requete = database.rawQuery("SELECT MAX(point) FROM score", null);
        int meilleurScore = 0;

        if(requete.moveToFirst()) {
            meilleurScore = requete.getInt(0);
        }
        requete.close();
        return meilleurScore;
    }

}
