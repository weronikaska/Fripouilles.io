package lesControleurs;

import lesVues.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;



public class ControleurMenu implements ActionListener {

    private VueMenu laVue;

    public ControleurMenu(VueMenu uneVue) {

        this.laVue = uneVue;

        laVue.getBoutonMarques().addActionListener(this);
        laVue.getBoutonModeles().addActionListener(this);
        laVue.getBoutonVoitures().addActionListener(this);
        laVue.getBoutonAgences().addActionListener(this);

    }

    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();

        if (source == laVue.getBoutonMarques()) {
            new ControleurMarque(new VueMarque());
        }
        else if (source == laVue.getBoutonModeles()) {
            new ControleurModeleVoiture(new VueModeleVoiture());
        }
        else if (source == laVue.getBoutonVoitures()) {
            new ControleurVoiture(new VueVoiture());
        }
        else if (source == laVue.getBoutonAgences()) {
            new ControleurAgence(new VueAgence());
        }

    }


    // AGIT COMME LE MAIN POUR PERMETTRE L'AFFICHAGE DE LA VUE ET DU MODELE EN MEME TEMPS + VERIF CONNECTION BDD ET DRIVER
    public static void main(String[] args) {

        Modele.connectionDriver();
        Modele.connectionBDD();

        if (Modele.estConnecte()) {
            new ControleurMenu(new VueMenu());
        }
        else {
            JOptionPane.showMessageDialog(null, "Connexion à la base impossible");
        }

    }

}