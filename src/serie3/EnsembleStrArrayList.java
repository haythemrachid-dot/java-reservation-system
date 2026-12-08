package serie3;

import java.util.ArrayList;

public class EnsembleStrArrayList {
	private ArrayList<String> elements;

	public EnsembleStrArrayList() {
		elements = new ArrayList<String>();
	}

	public int getTaille() {
		return elements.size();
	}

	public void vider() {
		elements.clear();
	}

	public void afficher() {
		if (elements.isEmpty()) {
			System.out.println("Ensemble (ArrayList) vide : { }");
			return;
		}
		System.out.print("Ensemble (ArrayList) : { ");
		for (int i = 0; i < elements.size(); i++) {
			System.out.print(elements.get(i));
			if (i < elements.size() - 1) {
				System.out.print(", ");
			}
		}
		System.out.println(" }");
	}

	public int appartient(String ch) {
		if (ch == null) {
			return -1;
		}
		return elements.indexOf(ch);
	}

	public boolean ajouter(String ch) {
		if (ch == null) {
			return false;
		}
		if (elements.contains(ch)) {
			System.out.println("\"" + ch + "\" existe deja dans l'ensemble.");
			return false;
		}
		elements.add(ch);
		return true;
	}

	public boolean retirer(String ch) {
		if (ch == null || !elements.contains(ch)) {
			System.out.println("\"" + ch + "\" n'appartient pas a l'ensemble.");
			return false;
		}
		elements.remove(ch);
		return true;
	}

	public boolean egalite(EnsembleStrArrayList autre) {
		if (autre == null) {
			return false;
		}
		if (this.elements.size() != autre.elements.size()) {
			return false;
		}
		for (int i = 0; i < this.elements.size(); i++) {
			if (!autre.elements.contains(this.elements.get(i))) {
				return false;
			}
		}
		return true;
	}
}