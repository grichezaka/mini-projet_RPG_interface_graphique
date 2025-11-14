package rpg.ui;

import rpg.game.Weapon;
import rpg.game.WeaponStore;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class BoiteMagasinArmes extends JDialog {

    private JList<String> listeArmes;
    private DefaultListModel<String> modeleListe;
    private JButton boutonValider;
    private JButton boutonAnnuler;

    private WeaponStore magasin;
    private List<Weapon> armesSelectionnees = new ArrayList<>();

    public BoiteMagasinArmes(Window parent) {
        super(parent, "Magasin d'armes", ModalityType.APPLICATION_MODAL);

        magasin = new WeaponStore();

        initialiserComposants();
        disposerComposants();
        ajouterListeners();

        pack();
        setLocationRelativeTo(parent);
    }

    private void initialiserComposants() {
        modeleListe = new DefaultListModel<>();

        java.util.List<Weapon> inventaire = magasin.getInventaire();
        java.util.List<Integer> prix = magasin.getPrix();

        for (int i = 0; i < inventaire.size(); i++) {
            Weapon w = inventaire.get(i);
            int p = prix.get(i);
            String ligne = i + " - " + w.toString() + " | Prix : " + p + " or";
            modeleListe.addElement(ligne);
        }

        listeArmes = new JList<>(modeleListe);
        listeArmes.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        boutonValider = new JButton("Valider l'achat");
        boutonAnnuler = new JButton("Annuler");
    }

    private void disposerComposants() {
        setLayout(new BorderLayout(10, 10));

        add(new JScrollPane(listeArmes), BorderLayout.CENTER);

        JPanel panneauBoutons = new JPanel();
        panneauBoutons.add(boutonAnnuler);
        panneauBoutons.add(boutonValider);

        add(panneauBoutons, BorderLayout.SOUTH);
    }

    private void ajouterListeners() {
        boutonAnnuler.addActionListener((ActionEvent e) -> {
            armesSelectionnees.clear();
            setVisible(false);
        });

        boutonValider.addActionListener((ActionEvent e) -> {
            int[] indices = listeArmes.getSelectedIndices();
            armesSelectionnees.clear();

            java.util.List<Weapon> inventaire = magasin.getInventaire();
            for (int idx : indices) {
                if (idx >= 0 && idx < inventaire.size()) {
                    armesSelectionnees.add(inventaire.get(idx));
                }
            }

            setVisible(false);
        });
    }

    public List<Weapon> getArmesSelectionnees() {
        return armesSelectionnees;
    }
}
