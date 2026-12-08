package serie2;

import java.util.Scanner;

public class TestCarte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nom de la premiere carte : ");
        String nom1 = sc.nextLine();
        System.out.print("Entrez la valeur de la premiere carte : ");
        int val1 = sc.nextInt();
        sc.nextLine(); 
        Carte c1 = new Carte(nom1, val1);
        Carte c2 = new Carte();
        c2.modifier(c1.getNom(), c1.getValeur());
        System.out.println("\n--- Carte 1 ---");
        c1.afficher();
        System.out.println(c1.toString());
        System.out.println("\n--- Carte 2 ---");
        c2.afficher();
        System.out.println(c2.toString());
        System.out.println("\n--- Comparaison c1 et c2 ---");
        System.out.println("Avec == : " + (c1 == c2));
        System.out.println("Avec equals() : " + c1.equals(c2));
        System.out.print("\nEntrez le nom de la troisieme carte : ");
        String nom3 = sc.nextLine();
        System.out.print("Entrez la valeur de la troisieme carte : ");
        int val3 = sc.nextInt();
        Carte c3 = new Carte(nom3, val3);
        Carte plusForte = c1;
        if (c2.estPlusForteQue(plusForte)) {
            plusForte = c2;
        }
        if (c3.estPlusForteQue(plusForte)) {
            plusForte = c3;
        }
        System.out.println("\nCarte ayant la plus grande valeur :");
        plusForte.afficher();
    }
}