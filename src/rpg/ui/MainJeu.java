package rpg.ui;

public class MainJeu {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            FenetreJeu fenetre = new FenetreJeu();
            fenetre.demarrer();
        });
    }
}
