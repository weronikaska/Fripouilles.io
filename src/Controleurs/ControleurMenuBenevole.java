package Controleurs;
import Vues.*;
import leModele.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControleurMenuBenevole implements ActionListener{

	 private VueMenuBenevole laVue;
	    
	    public ControleurMenuBenevole(VueMenuBenevole uneVue) {

	        this.laVue = uneVue;
	        laVue.getItemBene().addActionListener(this);
	    }	       
	    
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == laVue.getItemBene()) {
	        		VueAjoutBenevole vueBene = new VueAjoutBenevole(laVue);
	        		new ControleurBenevole(vueBene);
	        		laVue.afficherPanel(vueBene); 
	            
	        }
	    }
}