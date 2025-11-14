package rpg.ui;

import rpg.game.Weapon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class PanneauDemarrage extends JPanel {

    private FenetreJeu fenetreJeu;

    private JTextField champNom;
    private JComboBox<String> listeCaste;
    private JButton boutonMagasin;
    private JButton boutonDemarrer;
    private List<Weapon> armesChoisies = new ArrayList<>();

    public PanneauDemarrage(FenetreJeu fenetreJeu) {
        this.fenetreJeu = fenetreJeu;
        initialiserComposants();
        disposerComposants();
        ajouterListeners();
    }

    private void initialiserComposants() {
        champNom = new JTextField("Héros", 15);

        listeCaste = new JComboBox<>(new String[]{
                "Guerrier",
                "Mage",
                "Voleur"
        });

        boutonMagasin = new JButton("Magasin d'armes");
        boutonDemarrer = new JButton("Démarrer la partie");
    }

    private void disposerComposants() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Nom du personnage :"), gbc);

        gbc.gridx = 1;
        add(champNom, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Caste / classe :"), gbc);

        gbc.gridx = 1;
        add(listeCaste, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(boutonMagasin, gbc);

        gbc.gridy = 3;
        add(boutonDemarrer, gbc);
    }

    private void ajouterListeners() {
        boutonMagasin.addActionListener(this::ouvrirMagasin);

        boutonDemarrer.addActionListener(this::demarrerPartie);
    }

    private void ouvrirMagasin(ActionEvent e) {
        Window fenetreParente = SwingUtilities.getWindowAncestor(this);
        BoiteMagasinArmes boite = new BoiteMagasinArmes(fenetreParente);
        boite.setVisible(true); // bloc jusqu'à fermeture

        List<Weapon> selection = boite.getArmesSelectionnees();
        if (selection != null && !selection.isEmpty()) {
            armesChoisies.addAll(selection);
            JOptionPane.showMessageDialog(this,
                    "Vous avez choisi " + selection.size() + " arme(s).",
                    "Magasin d'armes",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Aucune arme sélectionnée.",
                    "Magasin d'armes",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
    private void demarrerPartie(ActionEvent e) {
        String nom = champNom.getText().trim();
        String caste = (String) listeCaste.getSelectedItem();

        if (nom.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez entrer un nom.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        fenetreJeu.lancerPartie(nom, caste, armesChoisies);
    }
}
