package serie4;

public class TestEx3 {
	public static void main(String[] args) {
		Employe e = new Employe("E01", "Ali", 160, 12.5);
		Vendeur v = new Vendeur("V01", "Sami", 160, 10.0, 5000, 0.05);
		Directeur d = new Directeur("D01", "Amine", 2500, 600);

		System.out.println("=== Employe ===");
		e.afficher();

		System.out.println("\n=== Vendeur ===");
		v.afficher();

		System.out.println("\n=== Directeur ===");
		d.afficher();
		
	}
}