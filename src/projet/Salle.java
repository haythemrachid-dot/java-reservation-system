package projet;

public class Salle extends Ressource {
	private int capacite;
	private String  batiment;
	
	public Salle(String id, String nom, int capacite, String batiment) {
        super(id, nom);
        this.capacite = capacite;
        this.batiment = batiment;
    }
	
	public int getCapacite() {
        return capacite;
    }
	public void setCapacite(int capacite) {
		this.capacite = capacite;
		} 
	public String getBatiment() {
        return batiment;
    }
	public void setBatiment(String batiment) {
        this.batiment = batiment;
    }
	
	
	public String toFileString() {
		
		return getId() + ";" + getNom() + ";" + capacite + ";" + batiment;
	}
	@Override
    public String toString() {
        return "[" + getId() + "] Salle " + getNom() + " | Capacité: " + capacite + " | Bâtiment: " + batiment;
    }

}
