import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Historique {

    public void enregistrer(String mission, String resultat) {
        try {
            FileWriter stylo = new FileWriter("historique.txt", true);
            // la date et l'heure du lancement
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            String date = LocalDateTime.now().format(format);
            stylo.write("Date : " + date + "\n");
            stylo.write("Mission : " + mission + "\n");
            stylo.write("Resultat : " + resultat + "\n");
            stylo.write("---\n");
            stylo.close();
        } catch (IOException e) {
            System.out.println("Erreur historique : " + e.getMessage());
        }
    }
}