package TP6;

import java.util.LinkedList;

public class MainLinkedList {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        // Ajouter des clients
        file.add(new Client(1, "Ali"));
        file.add(new Client(2, "Nadia"));
        file.add(new Client(3, "Karim"));

        // Affichage
        System.out.println("File des clients :");
        for (Client c : file) {
            System.out.println(c);
        }

        // Servir premier client
        System.out.println("\nClient servi :");
        System.out.println(file.poll());

        // Ajouter un client
        file.addLast(new Client(4, "Salma"));

        // Tête de file
        System.out.println("\nPremier client :");
        System.out.println(file.peek());

        // Affichage final
        System.out.println("\nNouvelle file :");
        for (Client c : file) {
            System.out.println(c);
        }
    }
}