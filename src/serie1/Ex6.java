package serie1;

import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un nombre decimal  : ");
        String strDouble = sc.next();
        double valDouble = Double.parseDouble(strDouble);
        System.out.println("Double converti : " + valDouble);
        System.out.print("Entrez un entier  : ");
        String strInt = sc.next();
        int valInt = Integer.parseInt(strInt);
        System.out.println("Int converti : " + valInt);
        System.out.print("Entrez un float : ");
        String strFloat = sc.next();
        float valFloat = Float.parseFloat(strFloat);
        System.out.println("Float converti : " + valFloat);
        double aleaDouble = Math.random();
        int aleaEntier = (int) (Math.random() * 100) + 1;
        System.out.println("Aleatoire [0.0, 1.0[ : " + aleaDouble);
        System.out.println("Aleatoire entier [1..100] : " + aleaEntier);
    }
}