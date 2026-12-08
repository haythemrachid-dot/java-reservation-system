package serie5;

public class Temps {
	private int heures, minutes, secondes;

	public Temps(int h, int m, int s) throws TempsException {
		if ((h >= 0) && (h <= 23))
			heures = h;
		else
			throw new TempsException();

		if ((m >= 0) && (m <= 59))
			minutes = m;
		else
			throw new TempsException();

		if ((s >= 0) && (s <= 59))
			secondes = s;
		else
			throw new TempsException();
	}

	public void afficher() {
		System.out.println("Temps valide : " + heures + "h " + minutes + "m " + secondes + "s");
	}

	public static void main(String[] args) {
		try {
			Temps t1 = new Temps(14, 30, 45); // Valid time
			t1.afficher();

			Temps t2 = new Temps(15, 13, 00); // Invalid time -> jumps to catch
			t2.afficher();
		} catch (TempsException e) {
			System.out.println(e);
		}
	}
}