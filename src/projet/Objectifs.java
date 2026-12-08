package projet;

public class Objectifs {

    public static void afficherObjectifsSeries() {
        System.out.println("\n================ OBJECTIFS DES SERIES ================");
        System.out.println("Série 1 : Bases de Java — types primitifs, conversions, boucles, switch, args, API JDK et compilation.");
        System.out.println("Série 2 : Classes et objets en POO — constructeurs, surcharge, accesseurs, toString/equals, chaînes et Scanner.");
        System.out.println("Série 3 : Structures de données en POO — pile (PileInt), composition/association (Employe/Service) et ensemble (EnsembleStr).");
        System.out.println("Série 4 : Héritage, polymorphisme et classes abstraites (Point/PointNom, hiérarchie A..F, Salarie).");
        System.out.println("Série 5 : Gestion des exceptions (exceptions personnalisées, try/catch, NumberFormatException, ArrayIndexOutOfBoundsException).");
        System.out.println("Option 6 (Mini-Projet) : Réservation de salles et d'équipements (POO, exceptions, fichiers .txt, conflits, planning).");
        System.out.println("=======================================================");
    }

    public static void afficherObjectifSerie(int numSerie) {
        System.out.println("\n--- Objectif de la Série " + numSerie + " ---");
        String obj = switch (numSerie) {
            case 1 -> "Maîtriser les bases du langage Java : conversions de types, structures de contrôle (boucles, switch), arguments en ligne de commande, classes de l'API JDK et compilation.";
            case 2 -> "Définir une classe (attributs, méthodes), créer et manipuler des objets, constructeurs (par défaut, sans paramètres, paramétrés), surcharge de méthodes, accesseurs, toString() et equals(), méthodes sur les chaînes et lecture au clavier.";
            case 3 -> "Concevoir et manipuler des classes structurantes en POO (pile, association/composition entre objets, ensemble sans doublons et ArrayList).";
            case 4 -> "Appliquer l'héritage (extends, super), la redéfinition/polymorphisme et les classes abstraites.";
            case 5 -> "Sécuriser l'exécution d'un programme Java grâce aux exceptions personnalisées et à la gestion des erreurs (try/catch).";
            default -> "Aucun objectif défini pour cette série.";
        };
        System.out.println(obj);
    }

    public static void afficherObjectifExercice(int numSerie, int numEx) {
        System.out.println("\n>> Objectif [Série " + numSerie + " - Exercice " + numEx + "] :");
        String obj = switch (numSerie) {
            case 1 -> switch (numEx) {
                case 1 -> "Identifier les affectations valides/invalides entre types primitifs et citer les conversions implicites ou explicites (cast).";
                case 2 -> "Réécrire une boucle for avec les structures while et do..while pour calculer une somme.";
                case 3 -> "Afficher en toutes lettres un chiffre de 0 à 9 saisi par l'utilisateur à l'aide de switch.";
                case 4 -> "Lire deux entiers depuis la ligne de commande (args) et afficher somme, différence, produit et quotient en évitant la division par zéro.";
                case 5 -> "Lire deux entiers et un opérateur (+, -, *, /) en paramètre, puis calculer le résultat en gérant la division par zéro.";
                case 6 -> "Consulter la documentation du JDK pour convertir des chaînes en double/int/float et générer des nombres aléatoires avec Math.";
                case 7 -> "Compiler et exécuter un programme Java, puis observer l'impact du nom du fichier source et de la casse sur l'exécution.";
                default -> "Exercice " + numEx + " de la Série 1.";
            };
            case 2 -> switch (numEx) {
                case 1 -> "Créer la classe Morceau (titre, minutes, secondes), calculer la durée en secondes, l'afficher et tester la saisie utilisateur ainsi que les valeurs par défaut.";
                case 2 -> "Modéliser la classe Carte (nom, valeur), prévenir la triche avec private et validation, ajouter constructeurs/accesseurs/estPlusForteQue/toString/equals et comparer les cartes.";
                case 3 -> "Créer la classe Forfait (prixMensuel, dataGo), calculer coût annuel et prix par Go, tester surcharge de constructeurs et comparer la rentabilité des forfaits.";
                case 4 -> "Créer MotDePasse (attribut privé valeur) avec nbr_chiffres, classer (MAJ, MIN, AUTRES), est_fort, masquer, cryptage (César) et changer en évitant l'exposition directe de la valeur.";
                default -> "Exercice " + numEx + " de la Série 2.";
            };
            case 3 -> switch (numEx) {
                case 1 -> "Implémenter la classe PileInt (initialiser, afficher, empiler, dépiler, sommet) et tester l'empilement/dépilement de N/X éléments.";
                case 2 -> "Modéliser Employe et Service (relations, chef de service sans doublon d'affichage, affectation/élimination et mise à jour).";
                case 3 -> "Créer EnsembleStr (éléments uniques, vider, afficher, appartient, ajouter, retirer, égalité) avec tableau fixe puis avec ArrayList.";
                default -> "Exercice " + numEx + " de la Série 3.";
            };
            case 4 -> switch (numEx) {
                case 1 -> "Créer PointNom héritant de Point avec constructeur et redéfinition de l'affichage incluant le nom du point.";
                case 2 -> "Analyser l'héritage et la redéfinition de méthodes à travers une hiérarchie de classes (A, B, C, D, E, F).";
                case 3 -> "Concevoir la hiérarchie des salariés (Salarie abstrait, employés, vendeurs, directeurs) et le calcul des salaires.";
                default -> "Exercice " + numEx + " de la Série 4.";
            };
            case 5 -> switch (numEx) {
                case 1 -> "Lancer une exception personnalisée TempsException si l'heure, la minute ou la seconde est invalide, et la traiter dans main.";
                case 2 -> "Calculer la factorielle depuis args[0] en traitant l'absence de paramètre, la non-numericité et les nombres négatifs.";
                default -> "Exercice " + numEx + " de la Série 5.";
            };
            default -> "Exercice " + numEx + " de la Série " + numSerie + ".";
        };
        System.out.println(obj);
    }

    public static void afficherObjectifMiniProjet() {
        System.out.println("\n>> Objectif [Mini-Projet - Réservation] :");
        System.out.println("Réunir héritage, exceptions personnalisées, fichiers .txt, détection de conflits, planning trié et recherche de disponibilités.");
    }
} 