package projet;

public abstract class Ressource  {
	private String  id ; 
	private String  nom ;
	public Ressource(String id, String nom) {
        this.id = id;
        this.nom = nom;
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
	public abstract String toFileString();
}
