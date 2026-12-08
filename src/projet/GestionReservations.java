package projet;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionReservations {
    private ArrayList<Salle> salles;
    private ArrayList<Equipement> equipements;
    private ArrayList<Utilisateur> utilisateurs;
    private ArrayList<Reservation> reservations;

    public GestionReservations() {
        this.salles = GestionFichiers.chargerSalles();
        this.equipements = GestionFichiers.chargerEquipements();
        this.utilisateurs = GestionFichiers.chargerUtilisateurs();
        this.reservations = GestionFichiers.chargerReservations();
    }

    public void sauvegarder() {
        GestionFichiers.sauvegarderTout(salles, equipements, utilisateurs, reservations);
    }

    private String prochainId(String prefixe, List<String> ids) {
        int max = 0;
        for (String id : ids) {
            if (id != null && id.toUpperCase().startsWith(prefixe)) {
                try {
                    int n = Integer.parseInt(id.substring(prefixe.length()).trim());
                    if (n > max) max = n;
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return prefixe + (max + 1);
    }

    // --- TÂCHE 2 : SALLES, EQUIPEMENTS, UTILISATEURS ---
    public Salle ajouterSalle(String nom, int capacite, String batiment) {
        List<String> ids = new ArrayList<>();
        for (Salle s : salles) ids.add(s.getId());
        Salle s = new Salle(prochainId("S", ids), nom, capacite, batiment);
        salles.add(s);
        sauvegarder();
        return s;
    }

    public Salle trouverSalle(String id) throws RessourceIntrouvableException {
        for (Salle s : salles) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        throw new RessourceIntrouvableException("Salle introuvable : " + id);
    }

    public void modifierSalle(String id, String nom, int capacite, String batiment)
            throws RessourceIntrouvableException {
        Salle s = trouverSalle(id);
        s.setNom(nom);
        s.setCapacite(capacite);
        s.setBatiment(batiment);
        sauvegarder();
    }

    public void supprimerSalle(String id) throws RessourceIntrouvableException, ConflitReservationException {
        Salle s = trouverSalle(id);
        if (aDesReservations(s.getId())) {
            throw new ConflitReservationException("Suppression impossible : la salle " + id + " a des réservations.");
        }
        salles.remove(s);
        sauvegarder();
    }

    public ArrayList<Salle> getSalles() {
        return salles;
    }

    public Equipement ajouterEquipement(String nom, String type, int quantite) {
        List<String> ids = new ArrayList<>();
        for (Equipement e : equipements) ids.add(e.getId());
        Equipement e = new Equipement(prochainId("E", ids), nom, type, quantite);
        equipements.add(e);
        sauvegarder();
        return e;
    }

    public Equipement trouverEquipement(String id) throws RessourceIntrouvableException {
        for (Equipement e : equipements) {
            if (e.getId().equalsIgnoreCase(id)) return e;
        }
        throw new RessourceIntrouvableException("Équipement introuvable : " + id);
    }

    public void modifierEquipement(String id, String nom, String type, int quantite)
            throws RessourceIntrouvableException, ConflitReservationException {
        Equipement e = trouverEquipement(id);
        int maxSim = maxReservationsSimultanement(e.getId(), null);
        if (quantite < maxSim) {
            throw new ConflitReservationException("Quantité trop petite : " + maxSim + " unité(s) déjà réservée(s) sur un même créneau.");
        }
        e.setNom(nom);
        e.setType(type);
        e.setQuantite(quantite);
        sauvegarder();
    }

    public void supprimerEquipement(String id) throws RessourceIntrouvableException, ConflitReservationException {
        Equipement e = trouverEquipement(id);
        if (aDesReservations(e.getId())) {
            throw new ConflitReservationException("Suppression impossible : l'équipement " + id + " a des réservations.");
        }
        equipements.remove(e);
        sauvegarder();
    }

    public ArrayList<Equipement> getEquipements() {
        return equipements;
    }

    public Utilisateur ajouterUtilisateur(String nom, String prenom, String role) {
        List<String> ids = new ArrayList<>();
        for (Utilisateur u : utilisateurs) ids.add(u.getId());
        Utilisateur u = new Utilisateur(prochainId("U", ids), nom, prenom, role);
        utilisateurs.add(u);
        sauvegarder();
        return u;
    }

    public Utilisateur trouverUtilisateur(String id) throws RessourceIntrouvableException {
        for (Utilisateur u : utilisateurs) {
            if (u.getId().equalsIgnoreCase(id)) return u;
        }
        throw new RessourceIntrouvableException("Utilisateur introuvable : " + id);
    }

    public void modifierUtilisateur(String id, String nom, String prenom, String role)
            throws RessourceIntrouvableException {
        Utilisateur u = trouverUtilisateur(id);
        u.setNom(nom);
        u.setPrenom(prenom);
        u.setRole(role);
        sauvegarder();
    }

    public void supprimerUtilisateur(String id) throws RessourceIntrouvableException, ConflitReservationException {
        Utilisateur u = trouverUtilisateur(id);
        for (Reservation r : reservations) {
            if (r.getIdUtilisateur().equalsIgnoreCase(u.getId())) {
                throw new ConflitReservationException("Suppression impossible : l'utilisateur " + id + " a des réservations.");
            }
        }
        utilisateurs.remove(u);
        sauvegarder();
    }

    public ArrayList<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    // --- TÂCHE 3 : RÉSERVER & CONFLITS ---
    private boolean aDesReservations(String idRessource) {
        for (Reservation r : reservations) {
            if (r.getIdRessource().equalsIgnoreCase(idRessource)) return true;
        }
        return false;
    }

    private boolean chevauche(LocalDate d1, LocalTime deb1, LocalTime fin1,
                              LocalDate d2, LocalTime deb2, LocalTime fin2) {
        if (!d1.equals(d2)) return false;
        return deb1.isBefore(fin2) && deb2.isBefore(fin1);
    }

    private int compterChevauchements(String idRessource, LocalDate date, LocalTime debut, LocalTime fin, String idIgnorer) {
        int nb = 0;
        for (Reservation r : reservations) {
            if (idIgnorer != null && r.getId().equalsIgnoreCase(idIgnorer)) continue;
            if (r.getIdRessource().equalsIgnoreCase(idRessource)
                    && chevauche(date, debut, fin, r.getDate(), r.getHeureDebut(), r.getHeureFin())) {
                nb++;
            }
        }
        return nb;
    }

    private int maxReservationsSimultanement(String idEquipement, String idIgnorer) {
        int max = 0;
        for (Reservation r : reservations) {
            if (idIgnorer != null && r.getId().equalsIgnoreCase(idIgnorer)) continue;
            if (!r.getIdRessource().equalsIgnoreCase(idEquipement)) continue;
            int sim = 1;
            for (Reservation autre : reservations) {
                if (autre == r) continue;
                if (idIgnorer != null && autre.getId().equalsIgnoreCase(idIgnorer)) continue;
                if (autre.getIdRessource().equalsIgnoreCase(idEquipement)
                        && chevauche(r.getDate(), r.getHeureDebut(), r.getHeureFin(),
                        autre.getDate(), autre.getHeureDebut(), autre.getHeureFin())) {
                    sim++;
                }
            }
            if (sim > max) max = sim;
        }
        return max;
    }

    private void verifierCreneau(LocalDate date, LocalTime debut, LocalTime fin) throws ConflitReservationException {
        if (date.isBefore(LocalDate.now())) {
            throw new ConflitReservationException("La date ne peut pas être dans le passé.");
        }
        if (!debut.isBefore(fin)) {
            throw new ConflitReservationException("L'heure de début doit être antérieure à l'heure de fin.");
        }
    }

    private void verifierDispo(String idRessource, LocalDate date, LocalTime debut, LocalTime fin, String idIgnorer)
            throws RessourceIntrouvableException, ConflitReservationException {
        String idClean = idRessource.trim().toUpperCase();
        if (idClean.startsWith("S")) {
            Salle s = trouverSalle(idClean);
            if (compterChevauchements(s.getId(), date, debut, fin, idIgnorer) > 0) {
                throw new ConflitReservationException("Conflit : la salle " + s.getId() + " est déjà réservée sur ce créneau.");
            }
        } else if (idClean.startsWith("E")) {
            Equipement e = trouverEquipement(idClean);
            int reserves = compterChevauchements(e.getId(), date, debut, fin, idIgnorer);
            if (reserves >= e.getQuantite()) {
                throw new ConflitReservationException("Conflit : aucune unité disponible pour " + e.getId()
                        + " (" + reserves + "/" + e.getQuantite() + ").");
            }
        } else {
            throw new RessourceIntrouvableException("Ressource inconnue : " + idRessource);
        }
    }

    public Reservation reserver(String idRessource, String idUtilisateur, LocalDate date, LocalTime debut, LocalTime fin)
            throws RessourceIntrouvableException, ConflitReservationException {
        verifierCreneau(date, debut, fin);
        Utilisateur u = trouverUtilisateur(idUtilisateur);
        String idResClean = idRessource.trim().toUpperCase();
        String categorie = idResClean.startsWith("S") ? "SALLE" : "EQUIPEMENT";
        verifierDispo(idResClean, date, debut, fin, null);

        List<String> ids = new ArrayList<>();
        for (Reservation r : reservations) ids.add(r.getId());

        Reservation r = new Reservation(
                prochainId("R", ids),
                idResClean,
                categorie,
                u.getId(),
                date,
                debut,
                fin
        );
        reservations.add(r);
        sauvegarder();
        return r;
    }

 
    public Reservation trouverReservation(String id) throws RessourceIntrouvableException {
        for (Reservation r : reservations) {
            if (r.getId().equalsIgnoreCase(id)) return r;
        }
        throw new RessourceIntrouvableException("Réservation introuvable : " + id);
    }

    public void annulerReservation(String id) throws RessourceIntrouvableException {
        Reservation r = trouverReservation(id);
        reservations.remove(r);
        sauvegarder();
    }

    public void modifierReservation(String id, LocalDate nouvelleDate, LocalTime nouveauDebut, LocalTime nouvelleFin)
            throws RessourceIntrouvableException, ConflitReservationException {
        Reservation r = trouverReservation(id);
        verifierCreneau(nouvelleDate, nouveauDebut, nouvelleFin);
        verifierDispo(r.getIdRessource(), nouvelleDate, nouveauDebut, nouvelleFin, r.getId());
        r.setDate(nouvelleDate);
        r.setHeureDebut(nouveauDebut);
        r.setHeureFin(nouvelleFin);
        sauvegarder();
    }

    // --- TÂCHE 5 : PLANNING (PARCOURS & TRI) ---
    private ArrayList<Reservation> trier(ArrayList<Reservation> liste) {
        liste.sort(Comparator.comparing(Reservation::getDate)
                .thenComparing(Reservation::getHeureDebut)
                .thenComparing(Reservation::getHeureFin));
        return liste;
    }

    public ArrayList<Reservation> planningParRessource(String idRessource) {
        ArrayList<Reservation> res = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getIdRessource().equalsIgnoreCase(idRessource)) res.add(r);
        }
        return trier(res);
    }

    public ArrayList<Reservation> planningParDate(LocalDate date) {
        ArrayList<Reservation> res = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getDate().equals(date)) res.add(r);
        }
        return trier(res);
    }

    public ArrayList<Reservation> planningParUtilisateur(String idUtilisateur) {
        ArrayList<Reservation> res = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getIdUtilisateur().equalsIgnoreCase(idUtilisateur)) res.add(r);
        }
        return trier(res);
    }

 
    public ArrayList<Ressource> ressourcesDisponibles(LocalDate date, LocalTime debut, LocalTime fin) {
        ArrayList<Ressource> dispo = new ArrayList<>();
        if (!debut.isBefore(fin)) return dispo;

        for (Salle s : salles) {
            if (compterChevauchements(s.getId(), date, debut, fin, null) == 0) {
                dispo.add(s);
            }
        }
        for (Equipement e : equipements) {
            if (compterChevauchements(e.getId(), date, debut, fin, null) < e.getQuantite()) {
                dispo.add(e);
            }
        }
        return dispo;
    }
}