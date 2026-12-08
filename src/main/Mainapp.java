package main;

import java.util.Scanner;

import projet.Objectifs;
import projet.ProjetReservation;
import serie1.Ex1;
import serie1.Ex2;
import serie1.Ex3;
import serie1.Ex4;
import serie1.Ex5;
import serie1.Ex6;
import serie1.Ex7;
import serie2.TestCarte;
import serie2.TestForfait;
import serie2.TestMorceau;
import serie2.TestMotDePasse;
import serie3.TestEm;
import serie3.TestEnsembleStr;
import serie3.TestPileInt;
import serie4.TestEx3;
import serie4.TestEx4;
import serie4.TestPointNom;
import serie5.Temps;
import serie5.TestFact;

public class Mainapp {

	private static int verifchoix(Scanner sc) {
		while (true) {
			String saisie = sc.next();
			boolean estNombre = true;

			for (int i = 0; i < saisie.length(); i++) {
				if (!Character.isDigit(saisie.charAt(i))) {
					estNombre = false;
					break;
				}
			}

			if (estNombre) {
				return Integer.parseInt(saisie);
			} else {
				System.out.print("Erreur : veuillez entrer un nombre valide (pas de lettres ou symboles) : ");
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choix = -1;

		while (choix != 0) {
			System.out.println("\n===== SOUTENANCE JAVA =====");
			System.out.println("1. Serie 1");
			System.out.println("2. Serie 2");
			System.out.println("3. Serie 3");
			System.out.println("4. Serie 4");
			System.out.println("5. Serie 5");
			System.out.println("6. Projet");
			System.out.println("7. Afficher les objectifs des séries");
			System.out.println("0. Quitter");
			System.out.print("Votre choix : ");

			choix = verifchoix(sc);

			switch (choix) {
				case 1:
					runSerie1(sc, args);
					break;
				case 2:
					runSerie2(sc, args);
					break;
				case 3:
					runSerie3(sc, args);
					break;
				case 4:
					runSerie4(sc, args);
					break;
				case 5:
					runSerie5(sc, args);
					break;
				case 6:
					sc.nextLine();
					Objectifs.afficherObjectifMiniProjet();
					ProjetReservation.lancer(sc);
					break;
				case 7:
					Objectifs.afficherObjectifsSeries();
					break;
				case 0:
					System.out.println("Fermeture...");
					break;
				default:
					System.out.println("Choix invalide.");
			}
		}
		sc.close();
	}

	public static void runSerie1(Scanner sc, String[] args) {
		int choix = -1;
		Objectifs.afficherObjectifSerie(1);

		while (choix != 0) {
			System.out.println("\n--- Série 1 : Bases de Java ---");
			System.out.println("1. Exercice 1");
			System.out.println("2. Exercice 2");
			System.out.println("3. Exercice 3");
			System.out.println("4. Exercice 4");
			System.out.println("5. Exercice 5");
			System.out.println("6. Exercice 6");
			System.out.println("7. Exercice 7");
			System.out.println("0. Retour au menu principal");
			System.out.print("Votre choix : ");

			choix = verifchoix(sc);

			switch (choix) {
				case 1:
					Objectifs.afficherObjectifExercice(1, 1);
					System.out.println("[... exécution de l’exercice 1 ...]");
					Ex1.main(args);
					break;
				case 2:
					Objectifs.afficherObjectifExercice(1, 2);
					System.out.println("[... exécution de l’exercice 2 ...]");
					Ex2.main(args);
					break;
				case 3:
					Objectifs.afficherObjectifExercice(1, 3);
					System.out.println("[... exécution de l’exercice 3 ...]");
					Ex3.main(args);
					break;
				case 4:
					Objectifs.afficherObjectifExercice(1, 4);
					System.out.println("[... exécution de l’exercice 4 ...]");
					Ex4.main(args);
					break;
				case 5:
					Objectifs.afficherObjectifExercice(1, 5);
					System.out.println("[... exécution de l’exercice 5 ...]");
					Ex5.main(args);
					break;
				case 6:
					Objectifs.afficherObjectifExercice(1, 6);
					System.out.println("[... exécution de l’exercice 6 ...]");
					Ex6.main(args);
					break;
				case 7:
					Objectifs.afficherObjectifExercice(1, 7);
					System.out.println("[... exécution de l’exercice 7 ...]");
					Ex7.main(args);
					break;
				case 0:
					System.out.println("Retour au menu principal...");
					break;
				default:
					System.out.println("Choix invalide.");
					break;
			}
		}
	}

	public static void runSerie2(Scanner sc, String[] args) {
		int choix = -1;
		Objectifs.afficherObjectifSerie(2);

		while (choix != 0) {
			System.out.println("\n--- Série 2 : Classes et objets en POO ---");
			System.out.println("1. Exercice 1 (Morceau)");
			System.out.println("2. Exercice 2 (Carte)");
			System.out.println("3. Exercice 3 (Forfait)");
			System.out.println("4. Exercice 4 (MotDePasse)");
			System.out.println("0. Retour au menu principal");
			System.out.print("Votre choix : ");

			choix = verifchoix(sc);

			switch (choix) {
				case 1:
					Objectifs.afficherObjectifExercice(2, 1);
					System.out.println("[... exécution de l’exercice 1 ...]");
					TestMorceau.main(args);
					break;
				case 2:
					Objectifs.afficherObjectifExercice(2, 2);
					System.out.println("[... exécution de l’exercice 2 ...]");
					TestCarte.main(args);
					break;
				case 3:
					Objectifs.afficherObjectifExercice(2, 3);
					System.out.println("[... exécution de l’exercice 3 ...]");
					TestForfait.main(args);
					break;
				case 4:
					Objectifs.afficherObjectifExercice(2, 4);
					System.out.println("[... exécution de l’exercice 4 ...]");
					TestMotDePasse.main(args);
					break;
				case 0:
					System.out.println("Retour au menu principal...");
					break;
				default:
					System.out.println("Choix invalide.");
					break;
			}
		}
	}

	public static void runSerie3(Scanner sc, String[] args) {
		int choix = -1;
		Objectifs.afficherObjectifSerie(3);

		while (choix != 0) {
			System.out.println("\n--- Série 3 : Structures de données en POO ---");
			System.out.println("1. Exercice 1 (PileInt)");
			System.out.println("2. Exercice 2 (Employe / Service)");
			System.out.println("3. Exercice 3 (EnsembleStr)");
			System.out.println("0. Retour au menu principal");
			System.out.print("Votre choix : ");

			choix = verifchoix(sc);

			switch (choix) {
				case 1:
					Objectifs.afficherObjectifExercice(3, 1);
					System.out.println("[... exécution de l’exercice 1 ...]");
					TestPileInt.main(args);
					break;
				case 2:
					Objectifs.afficherObjectifExercice(3, 2);
					System.out.println("[... exécution de l’exercice 2 ...]");
					TestEm.main(args);
					break;
				case 3:
					Objectifs.afficherObjectifExercice(3, 3);
					System.out.println("[... exécution de l’exercice 3 ...]");
					TestEnsembleStr.main(args);
					break;
				case 0:
					System.out.println("Retour au menu principal...");
					break;
				default:
					System.out.println("Choix invalide.");
					break;
			}
		}
	}

	public static void runSerie4(Scanner sc, String[] args) {
		int choix = -1;
		Objectifs.afficherObjectifSerie(4);

		while (choix != 0) {
			System.out.println("\n--- Série 4 : Héritage, polymorphisme et abstraction ---");
			System.out.println("1. Exercice 1 (PointNom)");
			System.out.println("2. Exercice 2");
			System.out.println("3. Exercice 3");
			System.out.println("4. Exercice 4");
			System.out.println("0. Retour au menu principal");
			System.out.print("Votre choix : ");

			choix = verifchoix(sc);

			switch (choix) {
				case 1:
					Objectifs.afficherObjectifExercice(4, 1);
					System.out.println("[... exécution de l’exercice 1 ...]");
					TestPointNom.main(args);
					break;
				case 2:
					Objectifs.afficherObjectifExercice(4, 2);
					System.out.println("Exercice 2 : pas de classe de test exécutable définie dans Mainapp.");
					break;
				case 3:
					Objectifs.afficherObjectifExercice(4, 3);
					System.out.println("[... exécution de l’exercice 3 ...]");
					TestEx3.main(args);
					System.out.println("\n");
					break;
				case 4:
					Objectifs.afficherObjectifExercice(4, 4);
					System.out.println("[... exécution de l’exercice 4 ...]");
					TestEx4.main(args);
					System.out.println("\n");
					break;
				case 0:
					System.out.println("Retour au menu principal...");
					break;
				default:
					System.out.println("Choix invalide.");
					break;
			}
		}
	}

	public static void runSerie5(Scanner sc, String[] args) {
		int choix = -1;
		Objectifs.afficherObjectifSerie(5);

		while (choix != 0) {
			System.out.println("\n--- Série 5 : Gestion des exceptions ---");
			System.out.println("1. Exercice 1 (Temps)");
			System.out.println("2. Exercice 2 (Factorielle)");
			System.out.println("0. Retour au menu principal");
			System.out.print("Votre choix : ");

			choix = verifchoix(sc);

			switch (choix) {
				case 1:
					Objectifs.afficherObjectifExercice(5, 1);
					System.out.println("[... exécution de l’exercice 1 ...]");
					Temps.main(args);
					break;
				case 2:
					Objectifs.afficherObjectifExercice(5, 2);
					System.out.println("[... exécution de l’exercice 2 ...]");
					TestFact.main(args);
					break;
				case 0:
					System.out.println("Retour au menu principal...");
					break;
				default:
					System.out.println("Choix invalide.");
					break;
			}
		}
	}
}