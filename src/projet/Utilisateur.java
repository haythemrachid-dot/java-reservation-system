package projet;

public class Utilisateur {
    private String id;
    private String nom;
    private String prenom;
    private String role;
    public Utilisateur(String id, String nom, String prenom, String role) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String toFileString() {
        return id + ";" + nom + ";" + prenom + ";" + role;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nom + " " + prenom + " (" + role + ")";
    }
}