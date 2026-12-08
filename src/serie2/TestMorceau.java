package serie2;

import java.util.Scanner;

public class TestMorceau {
    public static void main(String[] args) {  
        Morceau M = new Morceau();    
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez le titre du morceau : ");
        String t = sc.nextLine();
        M.setTitre(t);
        System.out.println("Entrez les minutes : ");
        int m = sc.nextInt();
        M.setMinutes(m);

        System.out.println("Entrez les secondes : ");
        int s = sc.nextInt();
        M.setSecondes(s);
        System.out.println("\n--- Informations du morceau ---");
        M.afficherMorceau();
        System.out.println("Durée totale : " + M.dureeEnSecondes() + " secondes \n");
    }
}