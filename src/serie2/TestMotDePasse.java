package serie2;

import java.util.Scanner;

public class TestMotDePasse {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		System.out.println("entrez votre mode passe :");
		String saisie = sc.next();
		MotDePasse mdp = new MotDePasse(saisie);
		System.out.println("Nombre de chiffres : " + mdp.nbr_chiffres());
        mdp.classer();
        System.out.println("Mot de passe fort : " + (mdp.est_fort() ? "Oui" : "Non"));
        System.out.println("Masque : " + mdp.masquer());
        System.out.println("Crypte : " + mdp.cryptage());
    
	 
	}

}
