package projet;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class ProjetReservation {

    public static void lancer(Scanner sc) {
        GestionReservations gestion = new GestionReservations();
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== RESERVATION DE SALLES ET D'EQUIPEMENTS ===");
            System.out.println("1. Gérer les salles");
            System.out.println("2. Gérer les équipements");
            System.out.println("3. Gérer les utilisateurs");
            System.out.println("4. Réserver une ressource");
            System.out.println("5. Annuler / modifier une réservation");
            System.out.println("6. Consulter le planning");
            System.out.println("7. Rechercher une ressource disponible");
            System.out.println("0. Quitter");

            choix = Saisie.lireEntier(sc, "Votre choix : ", 0);

            switch (choix) {
                case 1 -> sousMenuSalles(sc, gestion);
                case 2 -> sousMenuEquipements(sc, gestion);
                case 3 -> sousMenuUtilisateurs(sc, gestion);
                case 4 -> actionReserver(sc, gestion);
                case 5 -> actionAnnulerOuModifier(sc, gestion);
                case 6 -> actionPlanning(sc, gestion);
                case 7 -> actionRechercheDispo(sc, gestion);
                case 0 -> {
                    gestion.sauvegarder();
                    System.out.println("Données sauvegardées. Retour au menu principal...");
                }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private static void sousMenuSalles(Scanner sc, GestionReservations gestion) {
        int ch = -1;
        while (ch != 0) {
            System.out.println("\n--- Gestion des salles ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Lister");
            System.out.println("0. Retour");
            ch = Saisie.lireEntier(sc, "Choix : ", 0);

            try {
                switch (ch) {
                    case 1 -> {
                        String nom = Saisie.lireTexte(sc, "Nom : ");
                        int cap = Saisie.lireEntier(sc, "Capacité : ", 1);
                        String bat = Saisie.lireTexte(sc, "Bâtiment : ");
                        Salle s = gestion.ajouterSalle(nom, cap, bat);
                        System.out.println("Ajoutée : " + s);
                    }
                    case 2 -> {
                        String id = Saisie.lireTexte(sc, "ID salle (ex: S1) : ");
                        String nom = Saisie.lireTexte(sc, "Nouveau nom : ");
                        int cap = Saisie.lireEntier(sc, "Nouvelle capacité : ", 1);
                        String bat = Saisie.lireTexte(sc, "Nouveau bâtiment : ");
                        gestion.modifierSalle(id, nom, cap, bat);
                        System.out.println("Salle modifiée.");
                    }
                    case 3 -> {
                        String id = Saisie.lireTexte(sc, "ID salle à supprimer : ");
                        gestion.supprimerSalle(id);
                        System.out.println("Salle supprimée.");
                    }
                    case 4 -> afficherListe(gestion.getSalles(), "Aucune salle enregistrée.");
                    case 0 -> {}
                    default -> System.out.println("Choix invalide.");
                }
            } catch (RessourceIntrouvableException | ConflitReservationException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void sousMenuEquipements(Scanner sc, GestionReservations gestion) {
        int ch = -1;
        while (ch != 0) {
            System.out.println("\n--- Gestion des équipements ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Lister");
            System.out.println("0. Retour");
            ch = Saisie.lireEntier(sc, "Choix : ", 0);

            try {
                switch (ch) {
                    case 1 -> {
                        String nom = Saisie.lireTexte(sc, "Nom : ");
                        String type = Saisie.lireTexte(sc, "Type : ").toUpperCase();
                        int qte = Saisie.lireEntier(sc, "Quantité : ", 1);
                        Equipement e = gestion.ajouterEquipement(nom, type, qte);
                        System.out.println("Ajouté : " + e);
                    }
                    case 2 -> {
                        String id = Saisie.lireTexte(sc, "ID équipement (ex: E1) : ");
                        String nom = Saisie.lireTexte(sc, "Nouveau nom : ");
                        String type = Saisie.lireTexte(sc, "Nouveau type : ").toUpperCase();
                        int qte = Saisie.lireEntier(sc, "Nouvelle quantité : ", 1);
                        gestion.modifierEquipement(id, nom, type, qte);
                        System.out.println("Équipement modifié.");
                    }
                    case 3 -> {
                        String id = Saisie.lireTexte(sc, "ID équipement à supprimer : ");
                        gestion.supprimerEquipement(id);
                        System.out.println("Équipement supprimé.");
                    }
                    case 4 -> afficherListe(gestion.getEquipements(), "Aucun équipement enregistré.");
                    case 0 -> {}
                    default -> System.out.println("Choix invalide.");
                }
            } catch (RessourceIntrouvableException | ConflitReservationException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void sousMenuUtilisateurs(Scanner sc, GestionReservations gestion) {
        int ch = -1;
        while (ch != 0) {
            System.out.println("\n--- Gestion des utilisateurs ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Lister");
            System.out.println("0. Retour");
            ch = Saisie.lireEntier(sc, "Choix : ", 0);

            try {
                switch (ch) {
                    case 1 -> {
                        String nom = Saisie.lireTexte(sc, "Nom : ");
                        String prenom = Saisie.lireTexte(sc, "Prénom : ");
                        String role = Saisie.lireTexte(sc, "Rôle : ").toUpperCase();
                        Utilisateur u = gestion.ajouterUtilisateur(nom, prenom, role);
                        System.out.println("Ajouté : " + u);
                    }
                    case 2 -> {
                        String id = Saisie.lireTexte(sc, "ID utilisateur (ex: U1) : ");
                        String nom = Saisie.lireTexte(sc, "Nouveau nom : ");
                        String prenom = Saisie.lireTexte(sc, "Nouveau prénom : ");
                        String role = Saisie.lireTexte(sc, "Nouveau rôle : ").toUpperCase();
                        gestion.modifierUtilisateur(id, nom, prenom, role);
                        System.out.println("Utilisateur modifié.");
                    }
                    case 3 -> {
                        String id = Saisie.lireTexte(sc, "ID utilisateur à supprimer : ");
                        gestion.supprimerUtilisateur(id);
                        System.out.println("Utilisateur supprimé.");
                    }
                    case 4 -> afficherListe(gestion.getUtilisateurs(), "Aucun utilisateur enregistré.");
                    case 0 -> {}
                    default -> System.out.println("Choix invalide.");
                }
            } catch (RessourceIntrouvableException | ConflitReservationException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void actionReserver(Scanner sc, GestionReservations gestion) {
        try {
            String idRes = Saisie.lireTexte(sc, "ID ressource (ex: S1 ou E1) : ");
            String idUser = Saisie.lireTexte(sc, "ID utilisateur (ex: U1) : ");
            LocalDate date = Saisie.lireDate(sc, "Date");
            LocalTime debut = Saisie.lireHeure(sc, "Heure début");
            LocalTime fin = Saisie.lireHeure(sc, "Heure fin");

            Reservation r = gestion.reserver(idRes, idUser, date, debut, fin);
            System.out.println("Réservation créée : " + r);
        } catch (RessourceIntrouvableException | ConflitReservationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void actionAnnulerOuModifier(Scanner sc, GestionReservations gestion) {
        System.out.println("1. Annuler une réservation");
        System.out.println("2. Modifier une réservation");
        int ch = Saisie.lireEntier(sc, "Choix : ", 0);

        try {
            if (ch == 1) {
                String id = Saisie.lireTexte(sc, "ID réservation (ex: R1) : ");
                gestion.annulerReservation(id);
                System.out.println("Réservation annulée.");
            } else if (ch == 2) {
                String id = Saisie.lireTexte(sc, "ID réservation (ex: R1) : ");
                LocalDate date = Saisie.lireDate(sc, "Nouvelle date");
                LocalTime debut = Saisie.lireHeure(sc, "Nouvelle heure début");
                LocalTime fin = Saisie.lireHeure(sc, "Nouvelle heure fin");
                gestion.modifierReservation(id, date, debut, fin);
                System.out.println("Réservation modifiée.");
            }
        } catch (RessourceIntrouvableException | ConflitReservationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void actionPlanning(Scanner sc, GestionReservations gestion) {
        System.out.println("Planning par : 1. Salle | 2. Équipement | 3. Date | 4. Utilisateur");
        int ch = Saisie.lireEntier(sc, "Choix : ", 0);

        ArrayList<Reservation> res = switch (ch) {
            case 1, 2 -> gestion.planningParRessource(Saisie.lireTexte(sc, "ID ressource : "));
            case 3 -> gestion.planningParDate(Saisie.lireDate(sc, "Date"));
            case 4 -> gestion.planningParUtilisateur(Saisie.lireTexte(sc, "ID utilisateur : "));
            default -> new ArrayList<>();
        };

        afficherListe(res, "Aucune réservation trouvée.");
    }

    private static void actionRechercheDispo(Scanner sc, GestionReservations gestion) {
        LocalDate date = Saisie.lireDate(sc, "Date");
        LocalTime debut = Saisie.lireHeure(sc, "Heure début");
        LocalTime fin = Saisie.lireHeure(sc, "Heure fin");

        if (!debut.isBefore(fin)) {
            System.out.println("Erreur : l'heure de début doit être avant l'heure de fin.");
            return;
        }
        afficherListe(gestion.ressourcesDisponibles(date, debut, fin), "Aucune ressource disponible.");
    }

    private static <T> void afficherListe(ArrayList<T> liste, String videMsg) {
        if (liste.isEmpty()) {
            System.out.println(videMsg);
        } else {
            for (T item : liste) {
                System.out.println(" - " + item);
            }
        }
    }
}