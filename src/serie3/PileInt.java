package serie3;

public class PileInt {
	private int[] elements;
	private int sommet;

	public PileInt(int capacite) {
		elements = new int[capacite];
		initialiser();
	}

	public void initialiser() {
		sommet = -1;
	}

	public boolean estVide() {
		return sommet == -1;
	}

	public boolean estPleine() {
		return sommet == elements.length - 1;
	}

	public void empiler(int val) {
		if (estPleine()) {
			System.out.println("Pile pleine : impossible d'empiler " + val);
			return;
		}
		sommet++;
		elements[sommet] = val;
	}

	public int depiler() {
		if (estVide()) {
			System.out.println("Pile vide : impossible de depiler.");
			return -1;
		}
		int val = elements[sommet];
		sommet--;
		return val;
	}

	public int getSommet() {
		if (estVide()) {
			System.out.println("Pile vide : aucun sommet.");
			return -1;
		}
		return elements[sommet];
	}

	public void afficher() {
		if (estVide()) {
			System.out.println("Pile vide.");
			return;
		}
		System.out.print("Pile (sommet -> base) : ");
		for (int i = sommet; i >= 0; i--) {
			System.out.print(elements[i] + " ");
		}
		System.out.println();
	}
}