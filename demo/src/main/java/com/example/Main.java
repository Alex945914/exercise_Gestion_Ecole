package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");


        Etudiant e1 = new Etudiant("alex", 15, 9);
        Etudiant e2 = new Etudiant("jessicka", 25, 20);
        Etudiant e3= new Etudiant("fredy", 24, 13);


        Classe c = new Classe();

        c.ajouterEtudiant(e1);
        c.ajouterEtudiant(e2);
        c.ajouterEtudiant(e3);

        c.afficherEtudiants();
        System.out.println( " la moyenne de la classe est de : " +c.moyenneClasse());











    }
}