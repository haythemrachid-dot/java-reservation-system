package serie2;

public class Carte {
    private String nom;
    private int valeur;

    
    public Carte() {
        this.nom = "Inconnue";
        this.valeur = 10;
    }

    
    public Carte(String nom, int valeur) {
        this.nom = nom;
        this.valeur = (valeur < 0) ? 0 : valeur;
    }

    public void modifier(String nom, int valeur) {
        this.nom = nom;
        this.valeur = (valeur < 0) ? 0 : valeur;
    }

    public void afficher() {
        System.out.println("[" + nom + " — " + valeur + " pts]");
    }

    public String getNom() {
        return nom;
    }

    public int getValeur() {
        return valeur;
    }

    public boolean estPlusForteQue(Carte c) {
        if (c == null) {
            return true;
        }
        return this.valeur > c.valeur;
    }

    public String toString() {
        return "[" + nom + " — " + valeur + " pts]";
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Carte)) {
            return false;
        }
        Carte autre = (Carte) o;
        if (this.valeur != autre.valeur) {
            return false;
        }
        if (this.nom == null) {
            return autre.nom == null;
        }
        return this.nom.equals(autre.nom);
    }
}