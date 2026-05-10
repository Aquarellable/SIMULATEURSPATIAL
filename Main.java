import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // SwingUtilities.invokeLater assure que l'interface 
        // s'affiche sans bug graphique
        SwingUtilities.invokeLater(() -> {
            // On crée une instance de ton menu
            Menu monMenu = new Menu();
            
            // On le rend visible
            monMenu.setVisible(true);
            
            // On le centre sur l'écran
            monMenu.setLocationRelativeTo(null);
        });
    }
}