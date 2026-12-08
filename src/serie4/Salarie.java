package serie4;

public abstract class Salarie {
	private String matricule;
	private String nom;

	public Salarie(String matricule, String nom) {
		this.matricule = matricule;
		this.nom = nom;
	}

	public String getMatricule() {
		return matricule;
	}

	public String getNom() {
		return nom;
	}

	public void afficher() {
		System.out.println("Matricule : " + matricule + " | Nom : " + nom);
	}

	public abstract double calculSalaire();
}