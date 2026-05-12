package TP6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainArrayList {

    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        // Ajouter 5 étudiants
        liste.add(new Etudiant(1, "Ahmed", 15.5));
        liste.add(new Etudiant(2, "Sara", 18.0));
        liste.add(new Etudiant(3, "Youssef", 12.5));
        liste.add(new Etudiant(4, "Imane", 16.0));
        liste.add(new Etudiant(5, "Omar", 14.0));

        // Affichage
        System.out.println("Liste des étudiants :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        // Recherche par nom
        System.out.println("\nRecherche de Sara :");
        for (Etudiant e : liste) {
            if (e.getNom().equals("Sara")) {
                System.out.println(e);
            }
        }

        // Suppression par id
        liste.removeIf(e -> e.getId() == 3);

        System.out.println("\nAprès suppression :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        // Tri par moyenne
        Collections.sort(liste, Comparator.comparingDouble(Etudiant::getMoyenne));

        System.out.println("\nTri par moyenne :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        // Meilleure moyenne
        Etudiant meilleur = Collections.max(
                liste,
                Comparator.comparingDouble(Etudiant::getMoyenne)
        );

        System.out.println("\nMeilleur étudiant :");
        System.out.println(meilleur);
    }
}