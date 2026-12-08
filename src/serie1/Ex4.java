package serie1;

public class Ex4 {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Veuillez entrer deux entiers en paramètres.");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        System.out.println("Somme : " + (a + b));
        System.out.println("Différence : " + (a - b));
        System.out.println("Produit : " + (a * b));

        if (b != 0) {
            System.out.println("Quotient :vt " + ((double) a / b));
        } else {
            System.out.println("Erreur : Division par zéro impossible.");
        }
    }
}