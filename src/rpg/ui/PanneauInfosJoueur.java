package rpg.ui;

import rpg.game.Player;
import rpg.game.Weapon;

import javax.swing.*;
import java.awt.*;

public class PanneauInfosJoueur extends JPanel {

    private JLabel labelNom;
    private JLabel labelCaste;
    private JLabel labelXP;
    private JLabel labelMana;
    private JLabel labelOr;
    private JLabel labelPotions;
    private JLabel labelPosition;
    private JTextArea zoneInventaire;

    public PanneauInfosJoueur() {
        initialiserComposants();
        disposerComposants();
    }

    private void initialiserComposants() {
        labelNom = new JLabel("Nom : ");
        labelCaste = new JLabel("Caste : ");
        labelXP = new JLabel("XP : ");
        labelMana = new JLabel("Mana : ");
        labelOr = new JLabel("Or : ");
        labelPotions = new JLabel("Potions : ");
        labelPosition = new JLabel("Position : ");

        zoneInventaire = new JTextArea(8, 18);
        zoneInventaire.setEditable(false);
        zoneInventaire.setBorder(BorderFactory.createTitledBorder("Inventaire"));
    }

    private void disposerComposants() {
        setLayout(new BorderLayout());
        JPanel panelTexte = new JPanel(new GridLayout(7, 1));

        panelTexte.add(labelNom);
        panelTexte.add(labelCaste);
        panelTexte.add(labelXP);
        panelTexte.add(labelMana);
        panelTexte.add(labelOr);
        panelTexte.add(labelPotions);
        panelTexte.add(labelPosition);

        add(panelTexte, BorderLayout.NORTH);
        add(new JScrollPane(zoneInventaire), BorderLayout.CENTER);
    }

    public void mettreAJour(Player p) {
        labelNom.setText("Nom : " + p.getName());
        labelCaste.setText("Caste : " + p.getCaste());
        labelXP.setText("XP : " + p.getXp());
        labelMana = new JLabel("Points de vie : ");
        labelOr.setText("Or : " + p.getGold());
        labelPotions.setText("Potions : " + p.getPotions());
        labelPosition.setText("Position : (" + p.getX() + ", " + p.getY() + ")");

        StringBuilder sb = new StringBuilder();
        for (Weapon w : p.getInventory()) {
            sb.append("- ").append(w.toString()).append("\n");
        }
        zoneInventaire.setText(sb.toString());
    }
}
