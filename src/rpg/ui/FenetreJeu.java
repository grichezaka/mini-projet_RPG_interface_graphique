package rpg.ui;

import javax.swing.*;
import java.awt.*;
import rpg.game.Player;
import rpg.game.GameMap;
import rpg.game.Weapon;
import rpg.game.Monster;
import rpg.game.Obstacle;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


public class FenetreJeu {

    private JFrame fenetre;
    private JPanel panneauPrincipal;
    private CardLayout gestionnaireCartes;

    private Player joueur;
    private GameMap carte;
    private PanneauInfosJoueur panneauInfos;
    private PanneauCarte panneauCarte;

    public void demarrer() {

        fenetre = new JFrame("Mini RPG");
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setSize(800, 600);

        gestionnaireCartes = new CardLayout();
        panneauPrincipal = new JPanel(gestionnaireCartes);

        PanneauDemarrage panneauDemarrage = new PanneauDemarrage(this);
        panneauPrincipal.add(panneauDemarrage, "DEMARRAGE");

        fenetre.setContentPane(panneauPrincipal);
        fenetre.setLocationRelativeTo(null); // centre la fenêtre
        fenetre.setVisible(true);

        gestionnaireCartes.show(panneauPrincipal, "DEMARRAGE");
    }
    public void lancerPartie(String nomJoueur, String caste, java.util.List<Weapon> armesChoisies) {
        joueur = new Player(nomJoueur, caste);
        carte = new GameMap();

        if (armesChoisies != null) {
            for (Weapon w : armesChoisies) {
                joueur.addWeapon(w);
            }
        }

        panneauInfos = new PanneauInfosJoueur();
        panneauInfos.mettreAJour(joueur);

        panneauCarte = new PanneauCarte(carte, joueur);

        JPanel panneauJeu = new JPanel(new BorderLayout());
        panneauJeu.add(panneauCarte, BorderLayout.CENTER);
        panneauJeu.add(panneauInfos, BorderLayout.EAST);

        panneauPrincipal.add(panneauJeu, "JEU");
        gestionnaireCartes.show(panneauPrincipal, "JEU");

        fenetre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_Z:
                    case KeyEvent.VK_UP:
                        deplacerJoueur(0, -1);
                        break;
                    case KeyEvent.VK_S:
                    case KeyEvent.VK_DOWN:
                        deplacerJoueur(0, 1);
                        break;
                    case KeyEvent.VK_Q:
                    case KeyEvent.VK_LEFT:
                        deplacerJoueur(-1, 0);
                        break;
                    case KeyEvent.VK_D:
                    case KeyEvent.VK_RIGHT:
                        deplacerJoueur(1, 0);
                        break;
                }
            }
        });

        fenetre.requestFocus();
    }

    private void deplacerJoueur(int dx, int dy) {
        if (joueur == null || carte == null) return;

        int nouveauX = joueur.getX() + dx;
        int nouveauY = joueur.getY() + dy;

        if (nouveauX < 0 || nouveauX >= 5 || nouveauY < 0 || nouveauY >= 5) {
            return;
        }

        Object cell = carte.getCell(nouveauX, nouveauY);

        if (cell instanceof Obstacle) {
            JOptionPane.showMessageDialog(fenetre,
                    "Un mur bloque le passage !",
                    "Obstacle",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String direction = null;
        if (dx == 0 && dy == -1) direction = "haut";
        else if (dx == 0 && dy == 1) direction = "bas";
        else if (dx == -1 && dy == 0) direction = "gauche";
        else if (dx == 1 && dy == 0) direction = "droite";

        if (direction != null) {
            joueur.move(direction);
        }

        if (cell instanceof Monster) {
            JOptionPane.showMessageDialog(fenetre,
                    "Un monstre apparaît ! (combat en bonus à implémenter)",
                    "Combat",
                    JOptionPane.WARNING_MESSAGE);
        }

        panneauCarte.repaint();
        panneauInfos.mettreAJour(joueur);
        if (joueur.getX() == 4 && joueur.getY() == 4) {
            JOptionPane.showMessageDialog(fenetre,
                    "Bravo " + joueur.getName() + " ! Tu as réussi à sortir du donjon.",
                    "Victoire",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

}
