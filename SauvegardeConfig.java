import java.io.*;

public class SauvegardeConfig {

    public void sauvegarder(int lanceur, int capsule, int booster, int mission) {
        try {
            FileWriter stylo = new FileWriter("config.txt");
            stylo.write(lanceur + "\n");
            stylo.write(capsule + "\n");
            stylo.write(booster + "\n");
            stylo.write(mission + "\n");
            stylo.close();
        } catch (IOException e) {
            System.out.println("Erreur sauvegarde : " + e.getMessage());
        }
    } // fin sauvegarder

    public int[] charger() {
        int[] index = new int[]{0, 0, 0, 0};

        File fichier = new File("config.txt");
        if (!fichier.exists()) {
            return index;
        }

        try {
            BufferedReader lecteur = new BufferedReader(new FileReader("config.txt"));
            index[0] = Integer.parseInt(lecteur.readLine());
            index[1] = Integer.parseInt(lecteur.readLine());
            index[2] = Integer.parseInt(lecteur.readLine());
            index[3] = Integer.parseInt(lecteur.readLine());
            lecteur.close();
        } catch (IOException e) {
            System.out.println("Erreur lecture : " + e.getMessage());
        }

        return index;
    } // fin charger

} // fin de la classe