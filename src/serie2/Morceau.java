package serie2;

public class Morceau {
    
    String titre;
    int minutes;
    int secondes;

   
    void setTitre(String t) {
        titre = t;
    }

    void setMinutes(int m) {
        minutes = m;
    }

    void setSecondes(int s) {
        secondes = s;
    }

 
    int dureeEnSecondes() {
        return (minutes * 60) + secondes;
    }

    
    void afficherMorceau() {
        System.out.println(titre + " " + minutes + "min " + secondes + "s");
    }
}