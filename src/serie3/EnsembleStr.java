package serie3;

public class EnsembleStr {
	private String[] elements;
	private int taille;

	public EnsembleStr() {
		elements = new String[100];
		vider();
	}

	public int getTaille() {
		return taille;
	}

	public void vider() {
		for (int i = 0; i < elements.length; i++) {
			elements[i] = null;
		}
		taille = 0;
	}

	public void afficher() {
		if (taille == 0) {
			System.out.println("Ensemble vide : { }");
			return;
		}
		System.out.print("Ensemble : { ");
		for (int i = 0; i < taille; i++) {
			System.out.print(elements[i]);
			if (i < taille - 1) {
				System.out.print(", ");
			}
		}
		System.out.println(" }");
	}

	public int appartient(String ch) {
		if (ch == null) {
			return -1;
		}
		for (int i = 0; i < taille; i++) {
			if (ch.equals(elements[i])) {
				return i;
			}
		}
		return -1;
	}

	public boolean ajouter(String ch) {
		if (ch == null) {
			return false;
		}
		if (appartient(ch) != -1) {
			System.out.println("\"" + ch + "\" existe deja dans l'ensemble.");
			return false;
		}
		if (taille >= elements.length) {
			System.out.println("Ensemble plein : impossible d'ajouter \"" + ch + "\".");
			return false;
		}
		elements[taille] = ch;
		taille++;
		return true;
	}

	public boolean retirer(String ch) {
		int pos = appartient(ch);
		if (pos == -1) {
			System.out.println("\"" + ch + "\" n'appartient pas a l'ensemble.");
			return false;
		}
		for (int i = pos; i < taille - 1; i++) {
			elements[i] = elements[i + 1];
		}
		elements[taille - 1] = null;
		taille--;
		return true;
	}

	public boolean egalite(EnsembleStr e) {
		if (e == null) {
			return false;
		}
		if (this.taille != e.taille) {
			return false;
		}
		for (int i = 0; i < this.taille; i++) {
			if (e.appartient(this.elements[i]) == -1) {
				return false;
			}
		}
		return true;
	}
}