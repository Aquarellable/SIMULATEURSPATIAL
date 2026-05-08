abstract class Composant{
    protected  String nom;
    protected int prix;

    public Composant( String nom, int prix) {
        this.nom = nom; 
        this.prix = prix;
    }

    public int getPrix() {return prix;}
    public String getNom(){return nom; }


}
class Lanceur extends Composant { 
    int boostersMax; 
    int carburantMax;
    int chargeUtile; 

    public Lanceur( String nom,int prix, int bMax, int cMax, int charge){
        super(nom, prix);
        this.boostersMax = bMax;
        this.carburantMax = cMax;
        this.chargeUtile = charge;
    }
}

class Capsule extends Composant {
    int occupantsMax;
    double masse;

    public Capsule(String nom, int prix, int occupantsMax, double masse) {
        super(nom, prix);
        this.occupantsMax = occupantsMax;
        this.masse = masse;
    }
}

class Booster extends Composant {
    int poussee;
    int masse;

    public Booster(String nom, int prix, int p, int m) {
        super(nom, prix);
        this.poussee = p;
        this.masse = m;
    }
}


class Mission {
    String nom;
    boolean habitee;
    long distance;
    String duree;
    double coeffCarburant;

    public Mission(String nom, boolean habitee, long dist, String dur, double coeff) {
        this.nom = nom;
        this.habitee = habitee;
        this.distance = dist;
        this.duree = dur;
        this.coeffCarburant = coeff;
    }
}