package serie2;

import java.util.Scanner;

public class TestForfait {
	public static void main (String []args) {
		Scanner sc = new Scanner (System.in);
		Forfait f = new Forfait();
		Forfait f2 = new Forfait();
		Forfait f3 = new Forfait();
	 
		if (f.estMeilleurQue(f2)) {
			System.out.println("Le forfait le plus avantageux est :");
			f.affiche();
			
		}else {
			System.out.println("Le forfait le plus avantageux est :");
			f2.affiche();
		}
		System.out.println("Le forfait apre modification :");
		f3.modifierForfait(45f, 100f);
	    f3.affiche();	
		
		
		
		
		 
		 
		 
	}

}
