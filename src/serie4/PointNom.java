package serie4;

public class PointNom extends Point {
	private char nom;

	public PointNom(int x, int y, char nom) {
		super(x, y);
		this.nom = nom;
	}

	public void afficher() {
		super.affiche();
		System.out.println("Nom : " + nom);
	}
}