package Vues;

import javax.swing.*;
import java.awt.*;

public class VueMenu extends JFrame {

	private JMenuBar barreMenu;
	private JPanel panelMain;
	
    public VueMenu() {

        this.setTitle("Site Fripouille");

        this.setSize(750, 500);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panelMain = new JPanel(new GridLayout(5, 1, 10, 10));
        panelMain.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        this.barreMenu = new JMenuBar();
        
        setVisible(true);

    }

}