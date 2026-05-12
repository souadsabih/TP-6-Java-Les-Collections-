package TP6;

import java.util.HashMap;

public class MainHashMap {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        // Ajouter
        notes.put("Ahmed", 15.5);
        notes.put("Sara", 18.0);
        notes.put("Imane", 16.5);

        // Affichage
        System.out.println("Les notes :");
        System.out.println(notes);

        // Recherche
        System.out.println("\nNote de Sara :");
        System.out.println(notes.get("Sara"));

        // Modification
        notes.put("Ahmed", 17.0);

        // Suppression
        notes.remove("Imane");

        // Moyenne
        double somme = 0;

        for (double note : notes.values()) {
            somme += note;
        }

        double moyenne = somme / notes.size();

        System.out.println("\nMoyenne générale : " + moyenne);
    }
}