package serie3;

public class TestEm {
	public static void main(String[] args) {
		// 1. Creation de deux services S1 et S2 et quatre employes E1, E2, E3 et E4
		Service s1 = new Service("Informatique", 71123456);
		Service s2 = new Service("Ressources Humaines", 71654321);

		Employe e1 = new Employe("Karim", "Ingenieur", 1900.0f);
		Employe e2 = new Employe("Leila", "Developpeuse", 1550.0f);
		Employe e3 = new Employe("Mehdi", "Charge RH", 1800.0f);
		Employe e4 = new Employe("Sonia", "Assistante RH", 1450.0f);

		// 2. Affectation de E1 et E2 a S1, et E3 et E4 a S2 (E1 chef de S1, E3 chef de S2)
		s1.affecterEmploye(e1);
		s1.affecterEmploye(e2);
		s1.setChef(e1);

		s2.affecterEmploye(e3);
		s2.affecterEmploye(e4);
		s2.setChef(e3);

		// 3. Echange de E2 et E4 entre S1 et S2, augmentation du salaire de E2, et E2 devient chef de S2
		s1.eliminerEmploye(e2);
		s2.eliminerEmploye(e4);

		s2.affecterEmploye(e2);
		s1.affecterEmploye(e4);

		e2.setSalaire(e2.getSalaire() + 250.0f);
		s2.setChef(e2);

		// 4. Affichage des informations des deux chefs de service puis des deux services
		System.out.println("--- Chefs de service ---");
		System.out.println("Chef S1 : " + s1.getChef());
		System.out.println("Chef S2 : " + s2.getChef());

		System.out.println("\n--- Services ---");
		System.out.println(s1);
		System.out.println(s2);
	}
}