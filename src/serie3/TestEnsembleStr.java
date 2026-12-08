package serie3;

public class TestEnsembleStr {
	public static void main(String[] args) {
		EnsembleStr e1 = new EnsembleStr();
		e1.ajouter("Java");
		e1.ajouter("Python");
		e1.ajouter("C");
		e1.ajouter("Java"); // doublon ignore
		e1.afficher();

		System.out.println("Position de \"Python\" : " + e1.appartient("Python"));
		System.out.println("Position de \"SQL\" : " + e1.appartient("SQL"));

		e1.retirer("Python");
		e1.afficher();

		EnsembleStr e2 = new EnsembleStr();
		e2.ajouter("C");
		e2.ajouter("Java");
		e2.afficher();

		System.out.println("e1 egal a e2 ? " + e1.egalite(e2));

		e1.vider();
		e1.afficher();
		System.out.println("e1 egal a e2 apres vider() ? " + e1.egalite(e2));
	}
}