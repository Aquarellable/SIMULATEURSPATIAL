import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Menu extends JFrame {

    // On appelle notre "magasin de pièces"
    Database db = new Database();

    // Éléments de l'interface
    JComboBox<String> comboMissions;
    JComboBox<String> comboLanceurs;
    JComboBox<String> comboCapsules;
    JComboBox<String> comboBoosters;
    JLabel labelBudget;
    int budgetTotal = 0;

    public Menu() {
        setTitle("Rocket Simulator - Configuration");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 1, 10, 10));

        // CHOIX MISSION 
        JPanel panelMission = new JPanel();
        panelMission.add(new JLabel("Destination :"));
        comboMissions = new JComboBox<>();
        for (Mission m : db.listeMissions) {
            comboMissions.addItem(m.nom);
        }
        panelMission.add(comboMissions);
        add(panelMission);

        //  LANCEUR 
        JPanel panelLanceur = new JPanel();
        panelLanceur.add(new JLabel("Lanceur :"));
        comboLanceurs = new JComboBox<>();
        for (Lanceur l : db.listeLanceurs) {
            comboLanceurs.addItem(l.getNom() + " — " + l.getPrix() + " M€");
        }
        panelLanceur.add(comboLanceurs);
        add(panelLanceur);

        // --- 3. CAPSULE ---
        JPanel panelCapsule = new JPanel();
        panelCapsule.add(new JLabel("Capsule :"));
        comboCapsules = new JComboBox<>();
        for (Capsule c : db.listeCapsules) {
            comboCapsules.addItem(c.getNom() + " — " + c.getPrix() + " M€");
        }
        panelCapsule.add(comboCapsules);
        add(panelCapsule);

        //  BOOSTER
        JPanel panelBooster = new JPanel();
        panelBooster.add(new JLabel("Booster :"));
        comboBoosters = new JComboBox<>();
        comboBoosters.addItem("Aucun");
        for (Booster b : db.listeBoosters) {
            comboBoosters.addItem(b.getNom() + " — " + b.getPrix() + " M€");
        }
        panelBooster.add(comboBoosters);
        add(panelBooster);

        // AFFICHAGE DU COUT TOTAL
        labelBudget = new JLabel("Cout total : 0 M€", SwingConstants.CENTER);
        labelBudget.setFont(new Font("Arial", Font.BOLD, 18));
        add(labelBudget);

        // BOUTON SAUVEGARDE
        JButton btnSave = new JButton("Sauvegarder la configuration");
        btnSave.addActionListener(e -> sauvegarder());
        add(btnSave);

        //  BOUTON LANCEZ
        JButton btnLancer = new JButton("LANCEZ LA SIMULATION");
        btnLancer.setBackground(Color.ORANGE);
        btnLancer.addActionListener(e -> demarrerSimulation());
        add(btnLancer);

        // LISTENERS se declenchent quand l'utilisateur change une selection 
        comboLanceurs.addActionListener(e -> mettreAJourBudget());
        comboCapsules.addActionListener(e -> mettreAJourBudget());
        comboBoosters.addActionListener(e -> mettreAJourBudget());
        comboMissions.addActionListener(e -> mettreAJourBudget());

        SauvegardeConfig sauvegarde = new SauvegardeConfig();
        int[] index = sauvegarde.charger();
        comboLanceurs.setSelectedIndex(index[0]);
        comboCapsules.setSelectedIndex(index[1]);
        comboBoosters.setSelectedIndex(index[2]);
        comboMissions.setSelectedIndex(index[3]);

        // afficher le budget des le debut sans attendre un changement
        mettreAJourBudget();

    } // fin du constructeur Menu()

    private void mettreAJourBudget() {
        int total = 0;

        // prix du lanceur
        int indexLanceur = comboLanceurs.getSelectedIndex();
        total += db.listeLanceurs.get(indexLanceur).getPrix();

        // prix de la capsule
        int indexCapsule = comboCapsules.getSelectedIndex();
        total += db.listeCapsules.get(indexCapsule).getPrix();

        // prix du booster si "Aucun" n'est pas selectionne
        int indexBooster = comboBoosters.getSelectedIndex();
        if (indexBooster > 0) {
            total += db.listeBoosters.get(indexBooster - 1).getPrix();
        }

        // mettre a jour l'affichage
        labelBudget.setText("Cout total : " + total + " M€");
    }

    private void sauvegarder() {
     SauvegardeConfig sauvegarde = new SauvegardeConfig();
    sauvegarde.sauvegarder(
        comboLanceurs.getSelectedIndex(),
        comboCapsules.getSelectedIndex(),
        comboBoosters.getSelectedIndex(),
        comboMissions.getSelectedIndex()
    );
        JOptionPane.showMessageDialog(this, "Configuration sauvegardee ! (Fichier simulation.txt)");
    }

    private void demarrerSimulation() {
        // selection des compositions de la simulation
        int indexLanceur = comboLanceurs.getSelectedIndex();
        Lanceur lanceurChoisi = db.listeLanceurs.get(indexLanceur);

        int indexCapsule = comboCapsules.getSelectedIndex();
        Capsule capsuleChoisie = db.listeCapsules.get(indexCapsule);

        int indexMission = comboMissions.getSelectedIndex();
        Mission missionChoisie = db.listeMissions.get(indexMission);

        // Boosters cas ou il y a rien selectionner
        int indexBooster = comboBoosters.getSelectedIndex();
        Booster boosterChoisi = null;
        int nbBoosters = 0;
        if (indexBooster > 0) {
            boosterChoisi = db.listeBoosters.get(indexBooster - 1);
            nbBoosters = 1;
        }

        // Creer la simulation et lancer
        Simulation sim = new Simulation(lanceurChoisi, capsuleChoisie, boosterChoisi, nbBoosters, missionChoisie);
        String resultat = sim.lancer();

        // enregistrer dans l'historique
        Historique historique = new Historique();
        historique.enregistrer(missionChoisie.nom, resultat);

        // Afficher le resultat dans une popup
        JOptionPane.showMessageDialog(this, resultat);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Menu().setVisible(true));
    }

} 