package Controleurs;

import Vues.*;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionListener;

public class ControleurConnexion implements JFrame{

    private VueConnexion laVue;

    public ControleurConnexion(VueConnexion uneVue) {

        this.laVue = uneVue;

    }

}