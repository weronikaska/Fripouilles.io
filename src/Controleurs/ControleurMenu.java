package Controleurs;

import Vues.*;
import leModele.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;


public class ControleurMenu implements ActionListener {

    private VueMenu laVue;
    
    public ControleurMenu(VueMenu uneVue) {

    		this.laVue = uneVue;
		laVue.getItemArticleVente().addActionListener(this);
		laVue.getItemCatalogue().addActionListener(this);
		laVue.getItemBenevole().addActionListener(this);

    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == laVue.getItemArticleVente()) {
        		VueMenuArticleVente vueArticle = new VueMenuArticleVente();
            new ControleurMenuArticle(vueArticle); 
            laVue.setContentPane(vueArticle); 
            laVue.revalidate();
            laVue.repaint();
        }else {
        		if(e.getSource() == laVue.getItemCatalogue()) {
				VueMenuCatalogue vueCat = new VueMenuCatalogue();
				new ControleurMenuCatalogue(vueCat); 
				laVue.setContentPane(vueCat); 
				laVue.revalidate();
				laVue.repaint();
        		}else {
        			if(e.getSource() == laVue.getItemBenevole()) {
					VueMenuBenevole vueMenuBen = new VueMenuBenevole();
					new ControleurMenuBenevole(vueMenuBen);
					laVue.setContentPane(vueMenuBen);
					laVue.revalidate();
					laVue.repaint();
        			}
        			
        		}
        }
    }
} 
