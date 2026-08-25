package Cabinetmedical;

import java.util.ArrayList;
import java.util.Scanner;

// Classe Patient
class Patient {
    private String nom;
    private String prenom;
    private String telephone;
    private double poids;
    private double taille;
    private ArrayList<String> antecedentsMedicaux = new ArrayList<>();
    private ArrayList<String> antecedentsChirurgicaux = new ArrayList<>();
    private ArrayList<String> traitements = new ArrayList<>();

    public Patient(String nom, String prenom, String telephone, double poids, double taille) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.poids = poids;
        this.taille = taille;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public double getPoids() {
        return poids;
    }

    public double getTaille() {
        return taille;
    }

    public void ajouterAntecedentMedical(String antecedent) {
        antecedentsMedicaux.add(antecedent);
    }

    public void ajouterAntecedentChirurgical(String antecedent) {
        antecedentsChirurgicaux.add(antecedent);
    }

    public void ajouterTraitement(String traitement) {
        traitements.add(traitement);
    }

    @Override
    public String toString() {
        StringBuilder fiche = new StringBuilder();
        fiche.append("Fiche du Patient:\n")
             .append("Nom: ").append(prenom).append(" ").append(nom).append("\n")
             .append("Téléphone: ").append(telephone).append("\n")
             .append("Poids: ").append(poids).append(" kg\n")
             .append("Taille: ").append(taille).append(" m\n")
             .append("Antécédents Médicaux: ").append(antecedentsMedicaux.isEmpty() ? "Aucun" : antecedentsMedicaux).append("\n")
             .append("Antécédents Chirurgicaux: ").append(antecedentsChirurgicaux.isEmpty() ? "Aucun" : antecedentsChirurgicaux).append("\n")
             .append("Résumé des traitements: ").append(traitements.isEmpty() ? "Aucun" : traitements).append("\n");
        return fiche.toString();
    }
}

// Classe principale
class GestionFichesPatients {
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Ajouter un patient
    private static void ajouterPatient() {
        System.out.println("Entrez le nom du patient :");
        String nom = scanner.nextLine();
        System.out.println("Entrez le prénom du patient :");
        String prenom = scanner.nextLine();
        System.out.println("Entrez le numéro de téléphone du patient :");
        String telephone = scanner.nextLine();
        System.out.println("Entrez le poids du patient (en kg) :");
        double poids = Double.parseDouble(scanner.nextLine());
        System.out.println("Entrez la taille du patient (en mètres) :");
        double taille = Double.parseDouble(scanner.nextLine());

        Patient patient = new Patient(nom, prenom, telephone, poids, taille);
        patients.add(patient);
        System.out.println("Patient ajouté avec succès !");
    }

    // Ajouter des antécédents
    private static void ajouterAntecedents() {
        Patient patient = selectionnerPatient();
        if (patient == null) return;

        System.out.println("1. Ajouter un antécédent médical");
        System.out.println("2. Ajouter un antécédent chirurgical");
        System.out.print("Choisissez une option : ");
        int choix = Integer.parseInt(scanner.nextLine());

        System.out.println("Entrez l'antécédent :");
        String antecedent = scanner.nextLine();

        if (choix == 1) {
            patient.ajouterAntecedentMedical(antecedent);
            System.out.println("Antécédent médical ajouté avec succès.");
        } else if (choix == 2) {
            patient.ajouterAntecedentChirurgical(antecedent);
            System.out.println("Antécédent chirurgical ajouté avec succès.");
        } else {
            System.out.println("Option invalide.");
        }
    }

    // Ajouter un traitement
    private static void ajouterTraitement() {
        Patient patient = selectionnerPatient();
        if (patient == null) return;

        System.out.println("Entrez le résumé du traitement :");
        String traitement = scanner.nextLine();
        patient.ajouterTraitement(traitement);
        System.out.println("Traitement ajouté avec succès.");
    }

    // Afficher la fiche d'un patient
    private static void afficherFiche() {
        Patient patient = selectionnerPatient();
        if (patient != null) {
            System.out.println(patient);
        }
    }

    // Sélectionner un patient
    private static Patient selectionnerPatient() {
        if (patients.isEmpty()) {
            System.out.println("Aucun patient enregistré.");
            return null;
        }

        System.out.println("Liste des patients :");
        for (int i = 0; i < patients.size(); i++) {
            System.out.println((i + 1) + ". " + patients.get(i).getPrenom() + " " + patients.get(i).getNom());
        }
        System.out.print("Sélectionnez un patient par numéro : ");
        int choix = Integer.parseInt(scanner.nextLine());

        if (choix < 1 || choix > patients.size()) {
            System.out.println("Numéro invalide.");
            return null;
        }

        return patients.get(choix - 1);
    }

    public static void main(String[] args) {
        boolean quitter = false;

        while (!quitter) {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Ajouter un patient");
            System.out.println("2. Ajouter des antécédents");
            System.out.println("3. Ajouter un traitement");
            System.out.println("4. Afficher une fiche patient");
            System.out.println("5. Quitter");
            System.out.print("Choisissez une option : ");
            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1:
                    ajouterPatient();
                    break;
                case 2:
                    ajouterAntecedents();
                    break;
                case 3:
                    ajouterTraitement();
                    break;
                case 4:
                    afficherFiche();
                    break;
                case 5:
                    quitter = true;
                    break;
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
            }
        }
        scanner.close();
    }
}

