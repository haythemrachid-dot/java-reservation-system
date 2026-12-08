package serie4;

public class Carre extends Rectangle {
	public Carre(double cote) {
		super(cote, cote);
	}

	public double getCote() {
		return getLongueur();
	}

	public void setCote(double cote) {
		setLongueur(cote);
		setLargeur(cote);
	}

	public void afficher() {
		System.out.println("Carre (cote = " + getCote() + ") -> Perimetre : " + perimetre() + " | Surface : " + surface());
	}
}