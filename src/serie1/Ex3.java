package serie1;

import java.util.Scanner;

public class Ex3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduisez un chiffre (de 0 à 9) : ");
        int chiffre = sc.nextInt();

        switch (chiffre) {
        
            case 0: System.out.println("Zéro"); break;
            case 1: System.out.println("Un"); break;
            case 2: System.out.println("Deux"); break;
            case 3: System.out.println("Trois"); break;
            case 4: System.out.println("Quatre"); break;
            case 5: System.out.println("Cinq"); break;
            case 6: System.out.println("Six"); break;
            case 7: System.out.println("Sept"); break;
            case 8: System.out.println("Huit"); break;
            case 9: System.out.println("Neuf"); break;
            default: System.out.println("Ce n'est pas un chiffre entre 0 et 9 !");
        }
         
    }
}