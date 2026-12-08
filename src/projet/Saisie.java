package projet;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Saisie {
    private static final DateTimeFormatter FMT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FMT_HEURE = DateTimeFormatter.ofPattern("HH:mm");

    public static String lireTexte(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (!s.isEmpty() && !s.contains(";")) {
                return s;
            }
            System.out.println("Erreur : texte obligatoire et sans point-virgule (;).");
        }
    }

    public static int lireEntier(Scanner sc, String msg, int min) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            try {
                int val = Integer.parseInt(s);
                if (val >= min) {
                    return val;
                }
                System.out.println("Erreur : la valeur doit être >= " + min + ".");
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez entrer un nombre entier valide.");
            }
        }
    }

    public static LocalDate lireDate(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg + " (jj/mm/aaaa) : ");
            String s = sc.nextLine().trim();
            try {
                return LocalDate.parse(s, FMT_DATE);
            } catch (DateTimeParseException e) {
                System.out.println("Erreur : date invalide (ex: 15/12/2026).");
            }
        }
    }

    public static LocalTime lireHeure(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg + " (HH:mm) : ");
            String s = sc.nextLine().trim();
            if (s.matches("\\d:\\d{2}")) {
                s = "0" + s;
            }
            try {
                return LocalTime.parse(s, FMT_HEURE);
            } catch (DateTimeParseException e) {
                System.out.println("Erreur : heure invalide (ex: 09:00 ou 14:30).");
            }
        }
    }
}