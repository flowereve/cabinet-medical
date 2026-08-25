package rendezvous;

import java.util.ArrayList;
import java.util.Scanner;

// Classe Patient
class Patient {
    private String nom;
    private String prenom;

    public Patient(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }
}

// Classe RendezVous
class RendezVous {
    private String date;
    private String heure;
    private Patient patient;

    public RendezVous(String date, String heure, Patient patient) {
        this.date = date;
        this.heure = heure;
        this.patient = patient;
    }

    public String getDate() {
        return date;
    }

    public String getHeure() {
        return heure;
    }

    public Patient getPatient() {
        return patient;
    }

    @Override
    public String toString() {
        return "Rendez-vous pour " + patient.getPrenom() + " " + patient.getNom() +
               " le " + date + " à " + heure;
    }
    
}




