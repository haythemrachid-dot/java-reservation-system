package serie3;

import java.util.Scanner;

public class TestPileInt {

	private static int lireEntier(Scanner sc) {
		while (true) {
			String saisie = sc.next();
			boolean estNombre = true;

			for (int i = 0; i < saisie.length(); i++) {
				if (!Character.isDigit(saisie.charAt(i))) {
					estNombre = false;
					break;
				}
			}

			if (estNombre) {
				return Integer.parseInt(saisie);
			} else {
				System.out.print("Erreur : veuillez entrer un nombre valide : ");
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 1. Creation et remplissage par N entiers
		System.out.print("Entrez la taille / nombre d'elements N : ");
		int n = lireEntier(sc);

		PileInt pile = new PileInt(n);

		for (int i = 0; i < n; i++) {
			System.out.print("Entrez l'entier " + (i + 1) + " : ");
			int val = lireEntier(sc);
			pile.empiler(val);
		}

		// 2. Affichage de la pile
		pile.afficher();

		// 3. Sortie de X entiers
		System.out.print("Combien d'elements X voulez-vous depiler ? ");
		int x = lireEntier(sc);

		for (int i = 0; i < x; i++) {
			if (pile.estVide()) {
				System.out.println("La pile est maintenant vide (arret au bout de " + i + " element(s)).");
				break;
			}
			int sorti = pile.depiler();
			System.out.println("Element sorti : " + sorti);
		}

		// 4. Reaffichage de la pile
		pile.afficher();
	}
}