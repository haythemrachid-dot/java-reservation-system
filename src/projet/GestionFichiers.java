package projet;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class GestionFichiers {
    private static final String DOSSIER_DATA = "data";
    private static final String F_SALLES = DOSSIER_DATA + File.separator + "salles.txt";
    private static final String F_EQUIPEMENTS = DOSSIER_DATA + File.separator + "equipements.txt";
    private static final String F_UTILISATEURS = DOSSIER_DATA + File.separator + "utilisateurs.txt";
    private static final String F_RESERVATIONS = DOSSIER_DATA + File.separator + "reservations.txt";

    public static void initialiserFichiers() {
        File dossier = new File(DOSSIER_DATA);
        if (!dossier.exists()) {
            dossier.mkdirs();
        }
        creerSiAbsent(F_SALLES);
        creerSiAbsent(F_EQUIPEMENTS);
        creerSiAbsent(F_UTILISATEURS);
        creerSiAbsent(F_RESERVATIONS);
    }

    private static void creerSiAbsent(String chemin) {
        File f = new File(chemin);
        if (!f.exists()) {
            try {
                f.createNewFile();
            } catch (IOException e) {
                System.out.println("Erreur création fichier " + chemin + " : " + e.getMessage());
            }
        }
    }

    public static ArrayList<Salle> chargerSalles() {
        initialiserFichiers();
        ArrayList<Salle> liste = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(F_SALLES))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (ligne.trim().isEmpty()) continue;
                String[] p = ligne.split(";");
                if (p.length == 4) {
                    liste.add(new Salle(p[0].trim(), p[1].trim(), Integer.parseInt(p[2].trim()), p[3].trim()));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erreur lecture salles.txt : " + e.getMessage());
        }
        return liste;
    }

    public static ArrayList<Equipement> chargerEquipements() {
        initialiserFichiers();
        ArrayList<Equipement> liste = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(F_EQUIPEMENTS))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (ligne.trim().isEmpty()) continue;
                String[] p = ligne.split(";");
                if (p.length == 4) {
                    liste.add(new Equipement(p[0].trim(), p[1].trim(), p[2].trim(), Integer.parseInt(p[3].trim())));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erreur lecture equipements.txt : " + e.getMessage());
        }
        return liste;
    }

    public static ArrayList<Utilisateur> chargerUtilisateurs() {
        initialiserFichiers();
        ArrayList<Utilisateur> liste = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(F_UTILISATEURS))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (ligne.trim().isEmpty()) continue;
                String[] p = ligne.split(";");
                if (p.length == 4) {
                    liste.add(new Utilisateur(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur lecture utilisateurs.txt : " + e.getMessage());
        }
        return liste;
    }

    public static ArrayList<Reservation> chargerReservations() {
        initialiserFichiers();
        ArrayList<Reservation> liste = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(F_RESERVATIONS))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (ligne.trim().isEmpty()) continue;
                String[] p = ligne.split(";");
                if (p.length == 7) {
                    liste.add(new Reservation(
                            p[0].trim(),
                            p[1].trim(),
                            p[2].trim(),
                            p[3].trim(),
                            LocalDate.parse(p[4].trim()),
                            LocalTime.parse(p[5].trim()),
                            LocalTime.parse(p[6].trim())
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lecture reservations.txt : " + e.getMessage());
        }
        return liste;
    }

    public static void sauvegarderTout(List<Salle> salles, List<Equipement> equipements,
                                       List<Utilisateur> utilisateurs, List<Reservation> reservations) {
        initialiserFichiers();
        ecrireFichier(F_SALLES, salles.stream().map(Salle::toFileString).toList());
        ecrireFichier(F_EQUIPEMENTS, equipements.stream().map(Equipement::toFileString).toList());
        ecrireFichier(F_UTILISATEURS, utilisateurs.stream().map(Utilisateur::toFileString).toList());
        ecrireFichier(F_RESERVATIONS, reservations.stream().map(Reservation::toFileString).toList());
    }

    private static void ecrireFichier(String chemin, List<String> lignes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(chemin, false))) {
            for (String ligne : lignes) {
                bw.write(ligne);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erreur écriture " + chemin + " : " + e.getMessage());
        }
    }
}