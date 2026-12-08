package projet;

public class Equipement extends Ressource  {
	private String  type ;
	private int quantite;
	
	public Equipement(String id, String nom,String  type,int quantite) {
		super(id, nom);
		this.quantite=quantite;
		this.type=type;
		
	}
	public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
	@Override
	public String toFileString() {
		// TODO Auto-generated method stub
		return getId() + ";" + getNom() + ";" + type + ";" + quantite;
	}
	@Override
    public String toString() {
        return "[" + getId() + "] " + getNom() + " | Type: " + type + " | Quantité: " + quantite;
    }
	
	

}
