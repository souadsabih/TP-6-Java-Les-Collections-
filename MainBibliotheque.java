package TP6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class MainBibliotheque {

    public static void main(String[] args) {

        // ArrayList
        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("111", "Java", "Dupont", 2020));
        livres.add(new Livre("222", "Linux", "Ali", 2019));
        livres.add(new Livre("333", "Python", "Sara", 2021));

        // HashSet catégories
        HashSet<String> categories = new HashSet<>();

        categories.add("Programmation");
        categories.add("Réseau");
        categories.add("Système");

        // HashMap emprunts
        HashMap<String, String> emprunts = new HashMap<>();

        emprunts.put("Ahmed", "Java");
        emprunts.put("Imane", "Linux");

        // Recherche
        System.out.println("Recherche du livre Java :");

        for (Livre l : livres) {
            if (l.getTitre().equals("Java")) {
                System.out.println(l);
            }
        }

        // Suppression
        livres.removeIf(l -> l.getTitre().equals("Python"));

        // Affichage
        System.out.println("\nLivres disponibles :");

        for (Livre l : livres) {
            System.out.println(l);
        }

        // Rapport final
        System.out.println("\nCatégories :");
        System.out.println(categories);

        System.out.println("\nLivres empruntés :");
        System.out.println(emprunts);
    }
}