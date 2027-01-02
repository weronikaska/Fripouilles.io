package Controleurs;
import Vues.*;
import leModele.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControleurMenuArticle  implements ActionListener{

	 private VueMenuArticleVente laVue;
	    
	    public ControleurMenuArticle(VueMenuArticleVente uneVue) {

	        this.laVue = uneVue;
	        laVue.getItemAjoutArticle().addActionListener(this);
	        laVue.getItemNouvVenteV().addActionListener(this);
	        laVue.getItemStatVente().addActionListener(this); 
	       
	    }
	    
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == laVue.getItemAjoutArticle()) {
	        		VueAjoutArticle vueAjout = new VueAjoutArticle(laVue);
	        		new ControleurAjoutArticle(vueAjout);
	        		laVue.afficherPanel(vueAjout); 
	            
	        }else {
	        		if(e.getSource() == laVue.getItemNouvVenteV()) {
	        			VueAjoutVente nouvVente = new VueAjoutVente(laVue);
		        		laVue.afficherPanel(nouvVente); 
	        		}else {
	        			if(e.getSource() == laVue.getItemStatVente()) {
	        				laVue.afficherPanel(new VueStatVente(laVue));
	        				VueStatVente statVente = new VueStatVente(laVue);
			        		laVue.afficherPanel(statVente);
		                
	        			}
	        			
	        		}
	        }
	    }
}
