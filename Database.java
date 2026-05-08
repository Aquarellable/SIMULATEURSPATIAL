import java.util.ArrayList;
import java.util.List;

public class Database {
    
    public List<Lanceur> listeLanceurs = new ArrayList<>();
    public List<Capsule> listeCapsules = new ArrayList<>();
    public List<Booster> listeBoosters = new ArrayList<>(); // permet de les afficher dans le menu 
    public List<Mission> listeMissions = new ArrayList<>();

public Database() {
listeLanceurs.add (new Lanceur("Saturne V", 1500, 0, 2700, 140));
listeLanceurs.add (new Lanceur("Ariane 5", 180, 2, 700, 20));
listeLanceurs.add (new Lanceur("Falcon 9", 60, 0, 500, 22));
listeLanceurs.add (new Lanceur("SLS", 2000, 2, 72600, 130));

listeCapsules.add(new Capsule("Orion", 300, 4, 10.4));
listeCapsules.add(new Capsule("Crew Dragon", 150, 7, 12.0));
listeCapsules.add(new Capsule("Apollo", 200, 3, 5.6));
listeCapsules.add(new Capsule("Cargo Dragon", 100, 0, 9.5));

listeBoosters.add(new Booster("EAP (Ariane)", 30, 6470, 270));
listeBoosters.add(new Booster("SRB (Shuttle)", 55, 12500, 590));
listeBoosters.add(new Booster("BE-3", 12, 490, 25));

listeMissions.add(new Mission("Orbite terrestre", false, 400, "Quelques heures", 1.0));
listeMissions.add(new Mission("ISS", true, 400, "12h - quelques jours", 1.2));
listeMissions.add(new Mission("Lune", true, 400000, "8-10 jours", 0.005));
listeMissions.add(new Mission("Mars", true, 225000000L, "12-18 mois", 0.000015));
    }
}
