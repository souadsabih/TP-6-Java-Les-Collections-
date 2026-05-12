package TP6;

import java.util.HashSet;
import java.util.TreeSet;

public class MainSet {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        // Ajouter des matières
        matieres.add("Java");
        matieres.add("Linux");
        matieres.add("Math");
        matieres.add("Java");

        // Affichage
        System.out.println("HashSet :");
        System.out.println(matieres);

        // TreeSet
        TreeSet<String> tri = new TreeSet<>(matieres);

        System.out.println("\nTreeSet trié :");
        System.out.println(tri);
    }
}