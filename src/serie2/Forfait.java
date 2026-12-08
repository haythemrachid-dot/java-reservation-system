package serie2;

public class Forfait {
	float prixMensuel;
	float dataGo;
	 
	

    public void modifierForfait(float p , float d) {
		 this.prixMensuel=p;
		 this.dataGo=d;
	}
	public Forfait() {
		 this.prixMensuel=10f;
		 this.dataGo=5f;
	}
	
	public float coutAnnuel() {
		return this.prixMensuel*12;
	}
	
	public float prixParGo() {
		return this.prixMensuel/this.dataGo;
	
	}
	
	public boolean estMeilleurQue(Forfait f) {
		return this.prixParGo()<f.prixParGo() ;
		
	}
	
	void affiche () {
		System.out.println("prix Mensuel :  " + this.prixMensuel+" Dt "+ " | "+"volume :"+this.dataGo+" Go | "+"cout annuel :"+coutAnnuel()+" Dt "+" | "+"prix par data :"+ prixParGo()+" dinar");
	}

}
