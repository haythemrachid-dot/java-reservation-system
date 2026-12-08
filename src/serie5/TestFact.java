package serie5;

public class TestFact {
	public static void main(String[] args) {
		try {
			int n = Integer.parseInt(args[0]);
			if (n < 0)
				throw new NombreNegatifException();
			if (n == 0)
				System.out.println(" La factorielle de " + n + " est : 1");
			else {
				int f = 1;
				for (int i = 2; i <= n; i++)
					f = f * i;
				System.out.println(" La factorielle de " + n + " est : " + f);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(" Il n'y a pas de paramètre sur la ligne de commande ");
		} catch (NumberFormatException e) {
			System.out.println(" le paramètre n'est pas un entier");
		} catch (NombreNegatifException e) {
			System.out.println(" le paramètre est négatif");
		}
	}
}