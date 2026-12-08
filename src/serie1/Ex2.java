package serie1;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("**********methode 1 while *************");
 // while
        int i = 0, som = 0;
        while (i < 4) {
            System.out.println("donnez un entier : ");
            int n = sc.nextInt();
            som += n;
            i++;
        }
        System.out.println("Somme : " + som);

        System.out.println("**********methode 2 do..while *************");
 // do..while
        i = 0;
        som = 0;
        do {
            System.out.println("donnez un entier (do..while) : ");
            int n = sc.nextInt();
            som += n;
            i++;
        } while (i < 4);

        System.out.println("Somme (do..while): " + som);

    }
}