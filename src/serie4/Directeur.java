package serie4;

public class Directeur extends Salarie {
	private double salaireFixe;
	private double primeMensuelle;

	public Directeur(String matricule, String nom, double salaireFixe, double primeMensuelle) {
		super(matricule, nom);
		this.salaireFixe = salaireFixe;
		this.primeMensuelle = primeMensuelle;
	}

	public double calculSalaire() {
		return salaireFixe + primeMensuelle;
	}

	public void afficher() {
		super.afficher();
		System.out.println("Salaire fixe : " + salaireFixe + " | Prime mensuelle : " + primeMensuelle + " | Salaire : " + calculSalaire());
	}
}