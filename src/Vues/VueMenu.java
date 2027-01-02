package Vues;

import javax.swing.*;
import java.awt.*;

public class VueMenu extends JFrame {

	private JMenuBar barreMenu;
	private JMenuBar secondMenu;
	private JMenuBar troisMenu;
	
	private JMenu menuGestion;
	private JMenu deuxMenu;
	private JMenu unTrois;
	
	private JMenuItem utilse;
	private JMenuItem user;
	private JMenuItem oui;
	private JMenuItem non;
	private JMenuItem ah;
	private JMenuItem beh;
	
	
	private JPanel panelMain;
	
    public VueMenu() {

        this.setTitle("Site Fripouille");

        this.setSize(750, 500);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panelMain = new JPanel(new GridLayout(5, 1, 10, 10));
        panelMain.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        this.secondMenu = new JMenuBar();
        
        this.deuxMenu = new JMenu("Une Gestion");
        
        this.non = new JMenuItem("Un Menu");
        
        deuxMenu.add(non);
        
        secondMenu.add(deuxMenu);
        
        setJMenuBar(secondMenu);
        
         
        
        // FORMALISE ATTENDU POUR MENU
        
        this.barreMenu = new JMenuBar();
        
        this.menuGestion = new JMenu("Gestion des menus");
        
        this.utilse = new JMenuItem("Catalogue");
        this.user = new JMenuItem("Article et vente");
        this.oui = new JMenuItem("Benevole");
        
        menuGestion.add(utilse);
		
		menuGestion.add(user);
		
		menuGestion.add(oui);
		
		
		barreMenu.add(menuGestion);
        
        setJMenuBar(barreMenu);
        
        setVisible(true);

    }
    
    public JMenuItem getItemArticleVente() {
        return user;   
    }
    
    public JMenuItem getItemCatalogue() {
        return utilse;   
    }
    
    public JMenuItem getItemBenevole() {
        return oui;   
    }
    

}