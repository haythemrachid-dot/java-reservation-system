package serie4;

public class TestEx4 {
	public static void main(String[] args) {
		Cercle c = new Cercle(5.0);
		Rectangle r = new Rectangle(6.0, 4.0);
		Carre sq = new Carre(5.0);

		c.afficher();
		r.afficher();
		sq.afficher();

		
		System.out.println("\n=== Test polymorphisme Forme ===");
		Forme[] formes = { c, r, sq };
		for (int i = 0; i < formes.length; i++) {
			System.out.println("Forme " + (i + 1) + " -> Perimetre : " + formes[i].perimetre() + " | Surface : " + formes[i].surface());
		}
	}
}