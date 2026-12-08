package projet;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Reservation {
	private static final DateTimeFormatter FMT_CONSOLE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private String id;
    private String idRessource;
    private String categorie;
    private String idUtilisateur;
    private LocalDate date;
    private LocalTime heureDebut;
    private LocalTime heureFin;
	
    public Reservation(String id, String idRessource, String categorie, String idUtilisateur,
            LocalDate date, LocalTime heureDebut, LocalTime heureFin) {
		this.id = id;
		this.idRessource = idRessource;
		this.categorie = categorie;
		this.idUtilisateur = idUtilisateur;
		this.date = date;
		this.heureDebut = heureDebut;
		this.heureFin = heureFin;
}
	public String getId() {
        return id;
    }
	public String getIdRessource() {
        return idRessource;
    }
	public String getCategorie() {
        return categorie;
    }
	public String getIdUtilisateur() {
        return idUtilisateur;
    }
	public LocalDate getDate() {
        return date;
    }
	public void setDate(LocalDate date) {
        this.date = date;
    }
	public LocalTime getHeureDebut() {
        return heureDebut;
    }
	public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }
	public LocalTime getHeureFin() {
        return heureFin;
    }
	public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }
	public String toFileString() {
        return id + ";" + idRessource + ";" + categorie + ";" + idUtilisateur
                + ";" + date + ";" + heureDebut + ";" + heureFin;
    }
	@Override
	public String toString() {
		String dateAffichage = (date != null) ? date.format(FMT_CONSOLE) : "N/A";
		return "[" + id + "] " + idRessource + " (" + categorie + ") | User: " + idUtilisateur
				+ " | " + dateAffichage + " | " + heureDebut + "-" + heureFin;
	}
	
}
