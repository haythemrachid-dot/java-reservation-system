package serie4;

public class Rectangle implements Forme {
	private double longueur;
	private double largeur;

	public Rectangle(double longueur, double largeur) {
		this.longueur = longueur;
		this.largeur = largeur;
	}

	public double getLongueur() {
		return longueur;
	}

	public void setLongueur(double longueur) {
		this.longueur = longueur;
	}

	public double getLargeur() {
		return largeur;
	}

	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}

	public double perimetre() {
		return 2 * (longueur + largeur);
	}

	public double surface() {
		return longueur * largeur;
	}

	public void afficher() {
		System.out.println("Rectangle (" + longueur + " x " + largeur + ") -> Perimetre : " + perimetre() + " | Surface : " + surface());
	}
}