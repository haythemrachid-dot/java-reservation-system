package serie4;

public class Cercle implements Forme {
	private double rayon;

	public Cercle(double rayon) {
		this.rayon = rayon;
	}

	public double getRayon() {
		return rayon;
	}

	public void setRayon(double rayon) {
		this.rayon = rayon;
	}

	public double perimetre() {
		return 2 * Math.PI * rayon;
	}

	public double surface() {
		return Math.PI * rayon * rayon;
	}

	public void afficher() {
		System.out.println("Cercle (rayon = " + rayon + ") -> Perimetre : " + perimetre() + " | Surface : " + surface());
	}
}