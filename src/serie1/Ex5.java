package serie1;
import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrez le premier nombre :");
        double num1 = sc.nextDouble();

        System.out.println("Entrez l'opérateur (+, -, *, /) :");
        char op = sc.next().charAt(0);

        System.out.println("Entrez le second nombre :");
        double num2 = sc.nextDouble();

        switch (op) {
            case '+':
                System.out.println("Résultat : " + (num1 + num2));
                break;
            case '-':
                System.out.println("Résultat : " + (num1 - num2));
                break;
            case '*':
                System.out.println("Résultat : " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Résultat : " + (num1 / num2));
                } else {
                    System.out.println("Erreur : Division par zéro !");
                }
                break;
            default:
                System.out.println("Opérateur invalide !");
        }
        
    }
}