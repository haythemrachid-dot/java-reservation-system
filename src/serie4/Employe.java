package serie4;

public class Employe extends Salarie {
	private double heuresTravaillees;
	private double tauxHoraire;

	public Employe(String matricule, String nom, double heuresTravaillees, double tauxHoraire) {
		super(matricule, nom);
		this.heuresTravaillees = heuresTravaillees;
		this.tauxHoraire = tauxHoraire;
	}

	public double calculSalaire() {
		return heuresTravaillees * tauxHoraire;
	}

	public void afficher() {
		super.afficher();
		System.out.println("Heures : " + heuresTravaillees + " | Taux horaire : " + tauxHoraire + " | Salaire : " + calculSalaire());
	}
}