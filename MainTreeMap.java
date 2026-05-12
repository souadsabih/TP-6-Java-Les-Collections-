package TP6;

import java.util.TreeMap;

public class MainTreeMap {

    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(101, "Ahmed");
        etudiants.put(150, "Sara");
        etudiants.put(90, "Youssef");
        etudiants.put(200, "Imane");

        // Affichage trié
        System.out.println("Liste triée :");
        System.out.println(etudiants);

        // Premier et dernier
        System.out.println("\nPremier étudiant :");
        System.out.println(etudiants.firstEntry());

        System.out.println("\nDernier étudiant :");
        System.out.println(etudiants.lastEntry());

        // Numéro supérieur à 100
        System.out.println("\nÉtudiants > 100 :");
        System.out.println(etudiants.tailMap(101));
    }
}