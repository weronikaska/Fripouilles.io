package Vues;

import Controleurs.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;


public class VueConnexion extends JPanel {
	
	private JTextField utilisateur;
	private JPasswordField motDePasse;


	
	
	public VueConnexion () {
		
		this.setLayout(new GridLayout(4, 2, 10, 10)); //organisation en forme de grille -> 4lignes , 2 colonnes, 10 pixels d'espaces horizontal et verticale
		
		add(new JLabel("Utilisateur :")); 
		
		utilisateur = new JTextField();
		
		add(utilisateur);
		
		
		add(new JLabel("Mot de Passe :"));
		
		motDePasse = new JPasswordField();
		
		add(motDePasse);
		
		
		JButton boutonConnexion = new JButton("Connexion");
		
		add(new JLabel());
		
		add(boutonConnexion);
		
		boutonConnexion.addActionListener(new ActionConnexion());
		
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
				JOptionPane.showMessageDialog(null,"identifiants incorrectes");
			}
			
		}
		
	}
	
}