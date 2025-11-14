package rpg.ui;

import rpg.game.GameMap;
import rpg.game.Monster;
import rpg.game.Obstacle;
import rpg.game.Player;

import javax.swing.*;
import java.awt.*;

public class PanneauCarte extends JPanel {

    private GameMap carte;
    private Player joueur;
    private int tailleCase = 80; // pixels

    public PanneauCarte(GameMap carte, Player joueur) {
        this.carte = carte;
        this.joueur = joueur;
        setPreferredSize(new Dimension(5 * tailleCase, 5 * tailleCase));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 5; x++) {

                Object cell = carte.getCell(x, y);

                // couleur de base
                Color c = Color.LIGHT_GRAY;

                if (cell instanceof Monster) {
                    c = Color.RED;          // monstre
                } else if (cell instanceof Obstacle) {
                    c = Color.DARK_GRAY;    // mur
                } else if (x == 4 && y == 4) {
                    c = Color.GREEN;        // case arrivée
                }

                int px = x * tailleCase;
                int py = y * tailleCase;

                g.setColor(c);
                g.fillRect(px, py, tailleCase, tailleCase);

                g.setColor(Color.BLACK);
                g.drawRect(px, py, tailleCase, tailleCase);
            }
        }
        g.setColor(Color.BLUE);
        int jx = joueur.getX() * tailleCase + tailleCase / 4;
        int jy = joueur.getY() * tailleCase + tailleCase / 4;
        int size = tailleCase / 2;
        g.fillOval(jx, jy, size, size);
    }
}
