package com.example;

import java.util.ArrayList;

public class Classe {
    private ArrayList<Etudiant> listEtudiants;

    public Classe() {
        this.listEtudiants = new ArrayList<>();

    }

    public ArrayList<Etudiant> getListEtudiants() {
        return listEtudiants;
    }

    public void setListEtudiants(ArrayList<Etudiant> listEtudiants) {
        this.listEtudiants = listEtudiants;
    }

    public void ajouterEtudiant(Etudiant etd) {
        this.listEtudiants.add(etd);
    }

    public void afficherEtudiants() {
        for (int i = 0; i < this.listEtudiants.size(); i++) {

            System.out.println(this.listEtudiants.get(i).afficherEtudiant());
        }

    }

    public double moyenneClasse() {
        double somNote = 0;
        double moyenne = 0;
        for (int i = 0; i < this.listEtudiants.size(); i++) {
            somNote += this.listEtudiants.get(i).getNote();

        }
        moyenne = somNote / this.listEtudiants.size();

        return moyenne;

    }

}
