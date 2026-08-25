package suivimedical;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

// Classe Patient
class Patient {
    private String nom;
    private String prenom;
    private String telephone;
    private ArrayList<String> consultations = new ArrayList<>();
    
    public Patient(String nom, String prenom, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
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
    public void ajouterConsultation(String detailConsultation) {
        String consultation = "Date: " + LocalDate.now() + " - Détail: " + detailConsultation;
        consultations.add(consultation);
    }

    public void afficherHistorique() {
        if (consultations.isEmpty()) {
            System.out.println("Aucune consultation enregistrée pour ce patient.");
        } else {
            System.out.println("Historique des consultations :");
            for (int i = 0; i < consultations.size(); i++) {
                System.out.println((i + 1) + ". " + consultations.get(i));
            }
        }
    }
    @Override
    public String toString() {
        return "Patient: " + prenom + " " + nom + ", Téléphone: " + telephone;
    }
}

// Classe Ordonnance
class Ordonnance {
    private ArrayList<String> medicaments = new ArrayList<>();
    private ArrayList<Integer> doses = new ArrayList<>();
    private ArrayList<Integer> durees = new ArrayList<>();

    public void ajouterMedicament(String nom, int dose, int duree) {
        medicaments.add(nom);
        doses.add(dose);
        durees.add(duree);
    }

    @Override
    public String toString() {
        StringBuilder ordonnance = new StringBuilder("Ordonnance:\n");
        for (int i = 0; i < medicaments.size(); i++) {
            ordonnance.append("- ")
                      .append(medicaments.get(i))
                      .append(": ")
                      .append(doses.get(i))
                      .append(" mg, pendant ")
                      .append(durees.get(i))
                      .append(" jours.\n");
        }
        return ordonnance.toString();
    }
}

public class Consultation {
	 private static ArrayList<Patient> patients = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        boolean quitter = false;

        while (!quitter) {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Ajouter un patient");
            System.out.println("2. Créer une ordonnance");
            System.out.println("3. Ajouter une consultation");
            System.out.println("4. Afficher l'historique des consultations");
            System.out.println("5. Générer un certificat médical");
            System.out.println("6. Quitter");

            System.out.print("Choisissez une option : ");
            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1:
                    ajouterPatient();
                    break;
                case 2:
                    creerOrdonnance();
                    break;
                case 3:
                    ajouterConsultation();
                    break;
                case 4:
                    afficherHistoriqueConsultations();
                    break;
                case 5:
                    genererCertificatMedical();
                    break;
                case 6:
                    quitter = true;
                    break;
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
            }
        }
    }
    private static void ajouterPatient() {
        System.out.println("Entrez le nom du patient :");
        String nom = scanner.nextLine();
        System.out.println("Entrez le prénom du patient :");
        String prenom = scanner.nextLine();
        System.out.println("Entrez le numéro de téléphone du patient :");
        String telephone = scanner.nextLine();
        Patient patient = new Patient(nom, prenom, telephone);
        patients.add(patient);
        System.out.println("Patient enregistré : " + patient);
    }
    
    // Créer une ordonnance
    private static void creerOrdonnance() {
        Ordonnance ordonnance = new Ordonnance();
        System.out.println("Ajout de médicaments dans l'ordonnance (tapez 'stop' pour terminer):");
        		 while (true) {
        	            System.out.println("Nom du médicament :");
        	            String medicament = scanner.nextLine();
        	            if (medicament.equalsIgnoreCase("stop")) break;

        	            System.out.println("Dose (en mg) :");
        	            int dose = Integer.parseInt(scanner.nextLine());
        	            System.out.println("Durée (en jours) :");
        	            int duree = Integer.parseInt(scanner.nextLine());

        	            ordonnance.ajouterMedicament(medicament, dose, duree);
        	        }
        	        System.out.println(ordonnance);
        	    }
    private static void ajouterConsultation() {
        Patient patient = selectionnerPatient();
        if (patient == null) return;

        System.out.println("Entrez les détails de la consultation :");
        String detailConsultation = scanner.nextLine();

        patient.ajouterConsultation(detailConsultation);
        System.out.println("Consultation ajoutée avec succès !");
    }
    private static void afficherHistoriqueConsultations() {
        Patient patient = selectionnerPatient();
        if (patient != null) {
            System.out.println(patient);
            patient.afficherHistorique();
        }
    }
        	    // Générer un certificat médical
        	    private static void genererCertificatMedical() {
        	        System.out.println("Entrez le nom du patient pour le certificat médical :");
        	        String nom = scanner.nextLine();
        	        System.out.println("Entrez le prénom du patient pour le certificat médical :");
        	        String prenom = scanner.nextLine();

        	        System.out.println("Entrez la description de l'état du patient :");
        	        String description = scanner.nextLine();

        	        System.out.println("\nCERTIFICAT MÉDICAL\n");
        	        System.out.println("Certifie que le patient " + prenom + " " + nom);
        	        System.out.println("présente l'état suivant : " + description);
        	        System.out.println("Fait à ce jour.");
        	    }
        	  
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
        	    }
        	       
