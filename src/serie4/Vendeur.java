package serie4;

public class Vendeur extends Employe {
	private double vente;
	private double pourcentage;

	public Vendeur(String matricule, String nom, double heuresTravaillees, double tauxHoraire, double vente, double pourcentage) {
		super(matricule, nom, heuresTravaillees, tauxHoraire);
		this.vente = vente;
		this.pourcentage = pourcentage;
	}

	public double calculSalaire() {
		return super.calculSalaire() + (vente * pourcentage);
	}

	public void afficher() {
		super.afficher();
		System.out.println("Vente : " + vente + " | Pourcentage : " + pourcentage + " | Commission : " + (vente * pourcentage));
	}
}