package Vues;

import Controleurs.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class VueConnexion extends JFrame {
	

	private static final long serialVersionUID = 1L;
	private JTextField utilisateur;
	private JPasswordField motDePasse;


	public VueConnexion() {
		
		this.setTitle("Site Loca'SIO");

        this.setSize(400, 350);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10)); //organisation en forme de grille -> 4lignes , 2 colonnes, 10 pixels d'espaces horizontal et verticale
		
		panel.add(new JLabel("Utilisateur :")); 
		
		utilisateur = new JTextField();
		
		panel.add(utilisateur);
		
		
		panel.add(new JLabel("Mot de Passe :"));
		
		motDePasse = new JPasswordField();
		
		panel.add(motDePasse);
		
		
		JButton boutonConnexion = new JButton("Connexion");
		
		panel.add(new JLabel());
		
		panel.add(boutonConnexion);
		
		boutonConnexion.addActionListener(new ActionConnexion());
		
		this.add(panel);
		
		setVisible(true); 
		
	}
	
	class ActionConnexion implements ActionListener {
		
		public void actionPerformed(ActionEvent e) {
			
			// APPEL DU MODELE POUR RECUPERATION MDP ET NOM UTILISATEUR POUR COMPARAISON
			
			String texteUtilisateur = utilisateur.getText();
			String MDP = new String(motDePasse.getPassword()); 
			//le new string dans le string MDP permet de transformer le motdepasse en string sinon, 
			//il peut pas etre mis dans un strign car c'est un char
			
			
			// MODIFICATION ENTR2 DU IF AVEC INFO DU MODELE/ DE LA BDD
			if (texteUtilisateur.equals("admin") && MDP.equals("1234")) {
				System.out.println("Bien");
				//VueMenu.afficherPanel(new VueMenu(/* A COMPLETER */));
			}
			else {
				JOptionPane.showMessageDialog(null,"Identifiants incorrectes, veuillez réessayer");
			}
			
		}
		
	}
	
	
}