package com.example;

public class Etudiant {
    private String nom;
    private int age ;
    private double note;
    
    public Etudiant(String nom, int age, double note) {
        this.nom = nom;
        this.age = age;
        this.note = note;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getNote() {
        return note;
    }

    public void setNote(double note) {
        this.note = note;
    }

    public String afficherEtudiant(){
        return " l' etudiant : "+ this.nom+ " est agé de  "+ this.age +"  ans . Il a une  note de : "+ this.note +" , mention: "+resultat();
    }
    
    public String resultat(){
        if (this.note < 10 ) {
            return " Ajourné" ;
            
        }else if (this.note <= 13) {
            return " Assze Bien" ;
            
        } else{

            return " bien" ;
        }
    }
    
}
