package rendezvous;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<RendezVous> rendezVousList = new ArrayList<>();
    private static ArrayList<String[]> creneauxParJour = new ArrayList<>();
 
 // Afficher l'historique des rendez-vous
    public static void afficherHistoriqueRendezVous() {
        if (rendezVousList.isEmpty()) {
            System.out.println("Aucun rendez-vous n'a été enregistré.");
        } else {
            System.out.println("Historique des rendez-vous :");
            for (RendezVous rdv : rendezVousList) {
                System.out.println(rdv);
            }
        }
    }

    // Méthode pour générer automatiquement des créneaux pour une date donnée
    public static void genererCreneaux(String date) {
        String[] nouveauxCreneaux = {date, "09:00", "10:00", "11:00", "14:00", "15:00", "16:00"};
        creneauxParJour.add(nouveauxCreneaux);
    }

    // Liste des créneaux disponibles pour un jour donné
    public static ArrayList<String> obtenirCreneauxDisponibles(String date) {
        // Chercher les créneaux pour la date donnée
        String[] creneaux = null;
        for (String[] jour : creneauxParJour) {
            if (jour[0].equals(date)) {
                creneaux = jour;
                break;
            }
        }

        // Si aucun créneau trouvé, en générer
        if (creneaux == null) {
            genererCreneaux(date);
            for (String[] jour : creneauxParJour) {
                if (jour[0].equals(date)) {
                    creneaux = jour;
                    break;
                }
            }
        }

        // Construire la liste des créneaux disponibles
        ArrayList<String> disponibles = new ArrayList<>();
        if (creneaux != null) {
            for (int i = 1; i < creneaux.length; i++) {
                boolean occupe = false;
                for (RendezVous rdv : rendezVousList) {
                    if (rdv.getDate().equals(date) && rdv.getHeure().equals(creneaux[i])) {
                        occupe = true;
                        break;
                    }
                }
                if (!occupe) {
                    disponibles.add(creneaux[i]);
                }
            }
        }

        return disponibles;
    }

    // Enregistrement d'un rendez-vous
    public static void donnerRendezVous(Patient patient, String date, String heure) {
        ArrayList<String> disponibles = obtenirCreneauxDisponibles(date);
        if (disponibles.contains(heure)) {
            RendezVous rdv = new RendezVous(date, heure, patient);
            rendezVousList.add(rdv);
            System.out.println("Rendez-vous confirmé : " + rdv);
        } else {
            System.out.println("Ce créneau est indisponible ou inexistant. Veuillez choisir un autre créneau.");
        }
    }
 // Méthode pour annuler un rendez-vous
    public static void annulerRendezVous(String date, String heure) {
        RendezVous rendezVousASupprimer = null;
        for (RendezVous rdv : rendezVousList) {
            if (rdv.getDate().equals(date) && rdv.getHeure().equals(heure)) {
                rendezVousASupprimer = rdv;
                break;
            }
        }
        if (rendezVousASupprimer != null) {
            rendezVousList.remove(rendezVousASupprimer);
            System.out.println("Rendez-vous annulé : " + rendezVousASupprimer);
        } else {
            System.out.println("Aucun rendez-vous trouvé pour cette date et heure.");
        }
    }

    // Méthode principale
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;
        while (continuer) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Prendre un rendez-vous");
            System.out.println("2. Afficher l'historique des rendez-vous");
            System.out.println("3. Annuler un rendez-vous");
            System.out.println("4. Quitter");
            System.out.print("Choisissez une option : ");
            int choix = scanner.nextInt();
            scanner.nextLine();
            switch (choix) {
            case 1: 
        System.out.println("Entrez le nom du patient : ");
        String nom = scanner.nextLine();

        System.out.println("Entrez le prénom du patient : ");
        String prenom = scanner.nextLine();

        Patient patient = new Patient(nom, prenom);

        boolean rendezVousPris = false;
        while (!rendezVousPris) {
            System.out.println("Entrez la date souhaitée (ex : 2024-12-01) : ");
            String date = scanner.nextLine();

            ArrayList<String> creneauxDisponibles = obtenirCreneauxDisponibles(date);

            if (creneauxDisponibles.isEmpty()) {
                System.out.println("Aucun créneau disponible pour cette date.");
                continue;
            }

            System.out.println("Créneaux disponibles pour le " + date + " :");
            for (String creneau : creneauxDisponibles) {
                System.out.println("- " + creneau);
            }

            System.out.println("Entrez l'heure souhaitée (ex : 09:00) : ");
            String heure = scanner.nextLine();

            donnerRendezVous(patient, date, heure);
            rendezVousPris = true;
        }
        break;
            case 2:
                afficherHistoriqueRendezVous();
                break;
            case 3:
            	 System.out.println("Entrez la date du rendez-vous à annuler (ex : 2024-12-01) : ");
                 String dateAnnulation = scanner.nextLine();
                 System.out.println("Entrez l'heure du rendez-vous à annuler (ex : 09:00) : ");
                 String heureAnnulation = scanner.nextLine();
                 annulerRendezVous(dateAnnulation, heureAnnulation);
                 break;
            case 4:
                System.out.println("Au revoir !");
                continuer = false;
                break;

            default:
                System.out.println("Option invalide. Veuillez réessayer.");
        }
    }
    
        scanner.close();
    }
}
