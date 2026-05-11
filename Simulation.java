public class Simulation{

    //probabilité echec
    static final double PROBABILITE_ECHEC = 0.05;

//piece choisies par l'utilisateur 
    Lanceur lanceur;
    Capsule capsule;
    Booster booster;
    int nbBoosters;
    Mission mission;

//constructeur
     public Simulation(Lanceur l, Capsule c, Booster b, int nb, Mission m) {
        this.lanceur   = l;
        this.capsule   = c;
        this.booster   = b;
        this.nbBoosters = nb;
        this.mission   = m;
}

public String lancer() { //calcule de la masse capsule + les boosters additionnées
    double masseTotale = capsule.masse + (nbBoosters *booster.masse);

    //calcule du carburant néssesaire 
    double carburantNecessaire = masseTotale * mission.distance * mission.coeffCarburant;

    // retour si échec les conditions:
    if (carburantNecessaire > lanceur.carburantMax) {
        return "échec -Carburant insuffissant\n"
        +"Nécessaire : " + (int)carburantNecessaire
        +"/ Capacité : " + lanceur.carburantMax;
    }
    if (masseTotale > lanceur.chargeUtile) {
        return "échec — Surcharge dépassée\n"
             + "Masse : " + masseTotale
             + " kg / Max : " + lanceur.chargeUtile + " kg";
    }
    if (nbBoosters > lanceur.boostersMax) {
        return "Échec — Trop de boosters\n"
             + nbBoosters + " demandés / "
             + lanceur.boostersMax + " maximum";
    }
     if (mission.habitee && capsule.occupantsMax == 0) {
        return "Échec — Capsule incompatible avec une mission habitée\n"
             + capsule.getNom() + " ne peut pas transporter d'astronautes";
    }
    double chance = Math.random();
    if (chance < PROBABILITE_ECHEC) {
        return "Échec — Anomalie technique imprévue\n"
             + "Malchance du jour : " + String.format("%.3f", chance);        
    }
     return "Lancement vers " + mission.nom + " réussi\n"
         + "Carburant utilisé : " + (int)carburantNecessaire
         + " / Masse totale : " + (int)masseTotale + " kg";
    }

}

   