package serie2;

public class MotDePasse {
	private String valeur;

	public MotDePasse(String v) {
		this.valeur = v;
	}

	public int nbr_chiffres() {
		int nb = 0;
		for (int i = 0; i < valeur.length(); i++) {
			if (Character.isDigit(valeur.charAt(i))) {
				nb++;
			}
		}
		return nb;
	}

	public void classer() {
		char[] MAJ = new char[valeur.length()];
		char[] MIN = new char[valeur.length()];
		char[] AUTRES = new char[valeur.length()];
		int iMaj = 0, iMin = 0, iAutres = 0;

		for (int i = 0; i < valeur.length(); i++) {
			char c = valeur.charAt(i);
			if (Character.isUpperCase(c)) {
				MAJ[iMaj++] = c;
			} else if (Character.isLowerCase(c)) {
				MIN[iMin++] = c;
			} else {
				AUTRES[iAutres++] = c;
			}
		}

		System.out.print("MAJ : ");
		for (int i = 0; i < iMaj; i++) {
			System.out.print(MAJ[i] + " ");
		}
		System.out.println();

		System.out.print("MIN : ");
		for (int i = 0; i < iMin; i++) {
			System.out.print(MIN[i] + " ");
		}
		System.out.println();

		System.out.print("AUTRES : ");
		for (int i = 0; i < iAutres; i++) {
			System.out.print(AUTRES[i] + " ");
		}
		System.out.println();
	}

	public boolean est_fort() {
		if (valeur.length() < 8) {
			return false;
		}

		boolean hasMaj = false;
		boolean hasMin = false;
		boolean hasChiffre = false;

		for (int i = 0; i < valeur.length(); i++) {
			char c = valeur.charAt(i);
			if (Character.isUpperCase(c)) {
				hasMaj = true;
			} else if (Character.isLowerCase(c)) {
				hasMin = true;
			} else if (Character.isDigit(c)) {
				hasChiffre = true;
			}
		}

		return hasMaj && hasMin && hasChiffre;
	}

	public String masquer() {
		if (valeur.length() <= 2) {
			return valeur;
		}

		String res = valeur.substring(0, 2);
		for (int i = 2; i < valeur.length(); i++) {
			res += '*';
		}
		return res;
	}

	public String cryptage() {
		String res = "";
		for (int i = 0; i < valeur.length(); i++) {
			char c = valeur.charAt(i);
			if (c >= 'a' && c <= 'z') {
				c = (char) (c + 3);
				if (c > 'z') {
					c = (char) (c - 26);
				}
			} else if (c >= 'A' && c <= 'Z') {
				c = (char) (c + 3);
				if (c > 'Z') {
					c = (char) (c - 26);
				}
			}
			res += c;
		}
		return res;
	}
}